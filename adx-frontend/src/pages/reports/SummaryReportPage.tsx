import { useQuery } from '@tanstack/react-query';
import { Button, Card, DatePicker, Form, Input, Table, Tag, Typography } from 'antd';
import { useState } from 'react';
import dayjs, { Dayjs } from 'dayjs';

import { apiClient } from '@/api/client';

const { RangePicker } = DatePicker;

type SummaryReportRequest = {
  startTime: string;
  endTime: string;
  channelId?: string;
  dspId?: number;
  page: number;
  pageSize: number;
};

type SummaryReportResponse = {
  reportTime?: string;
  channelId: number;
  channelName?: string;
  dspId: number;
  dspName?: string;
  slotId: number;
  slotName?: string;
  dspSlotId: number;
  dspSlotName?: string;
  reqSmt: number;
  resSmt: number;
  uniShowSmt: number;
  uniClkSmt: number;
  income: number;
  cost: number;
  profit: number;
  fillRate: string;
  clickRate: string;
  ecpm: string;
};

type SummaryReportListResponse = {
  content: SummaryReportResponse[];
  totalElements: number;
};

export const SummaryReportPage = () => {
  const [form] = Form.useForm();
  const [filters, setFilters] = useState<SummaryReportRequest>({
    startTime: dayjs().subtract(7, 'day').format('YYYY-MM-DD'),
    endTime: dayjs().format('YYYY-MM-DD'),
    page: 1,
    pageSize: 10
  });

  const { data, isLoading } = useQuery<SummaryReportListResponse>({
    queryKey: ['summaryReport', filters],
    queryFn: async () => {
      const { data } = await apiClient.get('/api/reports/summary/list', { params: filters });
      return data;
    }
  });

  const handleSearch = (values: any) => {
    const dateRange = values.dateRange as [Dayjs, Dayjs];
    setFilters({
      ...filters,
      startTime: dateRange[0].format('YYYY-MM-DD'),
      endTime: dateRange[1].format('YYYY-MM-DD'),
      channelId: values.channelId,
      dspId: values.dspId,
      page: 1
    });
  };

  const handleDownload = () => {
    const params = new URLSearchParams();
    Object.entries(filters).forEach(([key, value]) => {
      if (value !== undefined && value !== null) {
        params.append(key, String(value));
      }
    });
    window.open(`/api/reports/summary/download?${params.toString()}`);
  };

  return (
    <Card>
      <Typography.Title level={3} style={{ marginBottom: 24 }}>
        汇总报表
      </Typography.Title>

      <Form form={form} layout="inline" onFinish={handleSearch} style={{ marginBottom: 16 }}>
        <Form.Item name="dateRange" label="时间范围" initialValue={[dayjs().subtract(7, 'day'), dayjs()]}>
          <RangePicker format="YYYY-MM-DD" />
        </Form.Item>
        <Form.Item name="channelId" label="渠道ID">
          <Input placeholder="渠道ID" />
        </Form.Item>
        <Form.Item name="dspId" label="DSP ID">
          <Input type="number" placeholder="DSP ID" />
        </Form.Item>
        <Form.Item>
          <Button type="primary" htmlType="submit">
            查询
          </Button>
        </Form.Item>
        <Form.Item>
          <Button onClick={handleDownload}>下载报表</Button>
        </Form.Item>
      </Form>

      <Table<SummaryReportResponse>
        loading={isLoading}
        dataSource={data?.content ?? []}
        rowKey={(record) => `${record.channelId}_${record.dspId}_${record.slotId}_${record.reportTime || ''}`}
        pagination={{
          current: filters.page,
          pageSize: filters.pageSize,
          total: data?.totalElements,
          onChange: (page, pageSize) => setFilters((prev) => ({ ...prev, page, pageSize }))
        }}
        columns={[
          { title: '报表时间', dataIndex: 'reportTime', width: 120 },
          { title: '渠道ID', dataIndex: 'channelId', width: 100 },
          { title: '渠道名称', dataIndex: 'channelName', width: 150 },
          { title: 'DSP ID', dataIndex: 'dspId', width: 100 },
          { title: 'DSP名称', dataIndex: 'dspName', width: 150 },
          { title: '广告位ID', dataIndex: 'slotId', width: 100 },
          { title: '广告位名称', dataIndex: 'slotName', width: 150 },
          { title: '请求数', dataIndex: 'reqSmt', width: 100 },
          { title: '响应数', dataIndex: 'resSmt', width: 100 },
          { title: '展示数', dataIndex: 'uniShowSmt', width: 100 },
          { title: '点击数', dataIndex: 'uniClkSmt', width: 100 },
          {
            title: '填充率',
            dataIndex: 'fillRate',
            width: 100,
            render: (rate: string) => <Tag color="blue">{rate}</Tag>
          },
          {
            title: '点击率',
            dataIndex: 'clickRate',
            width: 100,
            render: (rate: string) => <Tag color="green">{rate}</Tag>
          },
          { title: '收入', dataIndex: 'income', width: 100, render: (val) => `¥${val?.toFixed(2) || '0.00'}` },
          { title: '成本', dataIndex: 'cost', width: 100, render: (val) => `¥${val?.toFixed(2) || '0.00'}` },
          { title: '利润', dataIndex: 'profit', width: 100, render: (val) => `¥${val?.toFixed(2) || '0.00'}` },
          { title: 'eCPM', dataIndex: 'ecpm', width: 100 }
        ]}
        scroll={{ x: 1500 }}
      />
    </Card>
  );
};

