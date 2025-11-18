import servise from '@/router/axios'

export const fetchTimeList = (params) => {
    return servise({
      url: '/report/time/list',
      method: 'get',
      params
    })
  }