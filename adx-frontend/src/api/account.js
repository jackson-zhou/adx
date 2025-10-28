import service from '@/router/axios'

// 获取渠道列表
export const getChannelName = (params) => {
  return service({
    url: '/account/channel/name',
    method: 'get',
    params
  })
}

// 获取DSP列表名称
export const getDspName = (params) => {
  return service({
    url: '/account/dsp/name',
    method: 'get',
    params
  })
}
