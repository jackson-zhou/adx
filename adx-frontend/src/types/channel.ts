export type ChannelType = 1 | 2 | 3; // 1: CPM, 2: CPD, 3: 通用

export const CHANNEL_TYPE_MAP: Record<ChannelType, string> = {
  1: 'CPM',
  2: 'CPD',
  3: '通用'
};

export type ChannelStatus = 0 | 1 | 2; // 0: 审核通过, 1: 未通过, 2: 未审核

export const CHANNEL_STATUS_MAP: Record<ChannelStatus, string> = {
  0: '审核通过',
  1: '未通过',
  2: '未审核'
};

export type Channel = {
  channelId?: number;
  channelName?: string;
  channelType?: ChannelType;
  isEnable?: boolean;
  ekey?: string;
  companyName?: string;
  imageUrl?: string;
  contactName?: string;
  contactPhone?: string;
  mailBox?: string;
  taxPoint?: number;
  account?: string;
  createTime?: string;
  subjectId?: number;
  subjectName?: string;
  channelSubject?: number;
  bank?: string;
  bankAccount?: string;
  bankName?: string;
  accountName?: string;
  password?: string;
  uri?: string;
  macroParams?: string;
};

export type ChannelListParams = {
  channelId?: number;
  isEnable?: ChannelStatus;
  companyName?: string;
  startTime?: string;
  endTime?: string;
  pageNum?: number;
  pageSize?: number;
};

