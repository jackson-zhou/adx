package com.adx.rtb.domain.slot.index;

/**
 * 索引接口
 * @param <K> 键类型
 * @param <V> 值类型
 */
public interface IndexAware<K, V> {
    V get(K key);
    void add(K key, V value);
    void clear();
}

