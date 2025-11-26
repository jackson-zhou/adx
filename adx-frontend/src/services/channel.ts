import { apiClient } from '@/api/client';
import { commonService } from './common';
import type { Channel, ChannelListParams } from '@/types/channel';

export const channelService = {
  async getList(params: ChannelListParams) {
    return commonService.getTableList<Channel>('/account/channel/list', params);
  },

  async getInfo(channelId: number): Promise<Channel> {
    const response = await apiClient.get<Channel>('/account/channel/info', {
      params: { channelId }
    });
    return response || ({} as Channel);
  },

  async add(data: Partial<Channel>) {
    await apiClient.post('/account/channel/add', data);
  },

  async update(data: Partial<Channel>) {
    await apiClient.put('/account/channel/update', data);
  },

  async getSubjectInfo() {
    const response = await apiClient.get<Array<{ subjectId: number; subjectName: string }>>(
      '/subjectInfo/get/subject'
    );
    return response ?? [];
  },

  async getChannelSubjectList() {
    const response = await apiClient.get<Array<{ subjectId: number; subjectName: string }>>(
      '/subjectInfo/get/slot/channel/name'
    );
    return response ?? [];
  },

  async downloadCsv(params: ChannelListParams) {
    await commonService.downloadExcel('/account/channel/list/csv', params, '渠道管理报表.csv');
  }
};

