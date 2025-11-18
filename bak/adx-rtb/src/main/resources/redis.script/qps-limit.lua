-- 获取调用脚本时传入的第一个参数值（限流大小）
local limit = tonumber(ARGV[1])
-- 获取计数器的限速区间 TTL
local ttl = tonumber(ARGV[2])

-- 获取当前流量大小
local curentLimit = tonumber(redis.call('get', KEYS[1]) or "0")

-- 是否超出限流
if curentLimit + 1 > limit then
    -- 返回 (拒绝)
    return false
else
    -- 没有超出 value + 1
    local current_permits = tonumber(redis.call('INCRBY', KEYS[1], 1))
    -- 如果 KEYS[1] 中保存的并发计数为 1，说明当前是一个新的时间窗口，它的过期时间设置为窗口的过期时间
    if (current_permits == 1) then
            redis.call('EXPIRE', KEYS[1], ttl)
	  end
    -- 返回 (放行)
    return true
end
