import service from '@/router/axios'
import qs from 'qs'

const MODEL_PATH = '/report'

// 查询渠道表
export const getChannelReportList = (data, callback) => {
  service.get(MODEL_PATH + '/channel/list', data, callback)
}

// 查询渠道表明细
export const getChannelDetailReportList = (data, callback) => {
  service.get(MODEL_PATH + '/channel/detail/list', data, callback)
}

// 下载渠道表
export const downChannelReportList = (data) => {
  return process.env.VUE_APP_BASE_API + MODEL_PATH + '/channel/list/csv?' + qs.stringify(data)
}
