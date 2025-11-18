import service from '@/router/axios'

const MODEL_PATH = '/slot'

// 获取渠道列表
export const getChannelSlotName = (data, callback) => {
  service.get(MODEL_PATH + '/channel/name', data, callback)
}
