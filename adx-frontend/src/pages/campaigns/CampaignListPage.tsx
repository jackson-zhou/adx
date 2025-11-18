import { useQuery } from '@tanstack/react-query';
import { Card, Table, Tag, Typography } from 'antd';

import { apiClient } from '@/api/client';
import type { CampaignSummary } from '@/types/campaign';

const statusColorMap: Record<string, string> = {
  ACTIVE: 'green',
  PAUSED: 'orange',
  DRAFT: 'blue',
  ENDED: 'red'
};

export const CampaignListPage = () => {
  const { data, isLoading } = useQuery<CampaignSummary[]>({
    queryKey: ['campaigns', 'active'],
    queryFn: async () => {
      const { data } = await apiClient.get('/api/campaigns/active');
      return data;
    }
  });

  return (
    <Card>
      <Typography.Title level={4}>投放计划</Typography.Title>
      <Table<CampaignSummary>
        loading={isLoading}
        dataSource={data ?? []}
        rowKey="id"
        pagination={{ pageSize: 8 }}
        columns={[
          { title: 'ID', dataIndex: 'id', width: 80 },
          { title: '名称', dataIndex: 'name' },
          {
            title: '状态',
            dataIndex: 'status',
            render: (status: CampaignSummary['status']) => (
              <Tag color={statusColorMap[status]}>{status}</Tag>
            )
          },
          {
            title: '预算',
            dataIndex: 'dailyBudget',
            render: (budget: number) => `¥${budget.toFixed(2)}`
          },
          {
            title: '消耗',
            dataIndex: 'spent',
            render: (spent: number) => `¥${spent.toFixed(2)}`
          }
        ]}
      />
    </Card>
  );
};

