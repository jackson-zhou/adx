import { useQuery } from '@tanstack/react-query';
import { Card, Col, Row, Statistic, Tag, Typography } from 'antd';

import { apiClient } from '@/api/client';
import type { CampaignSummary } from '@/types/campaign';

type ProbeResponse = {
  success: boolean;
  message: string;
  timestamp: string;
};

export const DashboardPage = () => {
  const { data: dbProbe } = useQuery<ProbeResponse>({
    queryKey: ['probe', 'db'],
    queryFn: async () => {
      const { data } = await apiClient.get('/api/probe/db');
      return data;
    },
    staleTime: 10_000
  });

  const { data: redisProbe } = useQuery<ProbeResponse>({
    queryKey: ['probe', 'redis'],
    queryFn: async () => {
      const { data } = await apiClient.get('/api/probe/redis');
      return data;
    },
    staleTime: 10_000
  });

  const { data: campaigns } = useQuery<CampaignSummary[]>({
    queryKey: ['campaigns', 'active'],
    queryFn: async () => {
      const { data } = await apiClient.get('/api/campaigns/active');
      return data;
    },
    staleTime: 10_000
  });

  return (
    <>
      <Typography.Title level={3} style={{ marginBottom: 24 }}>
        今日运行概览
      </Typography.Title>
      <Row gutter={[16, 16]}>
        <Col span={8}>
          <Card>
            <Statistic
              title="活跃投放"
              value={campaigns?.length ?? 0}
              suffix="条"
              valueStyle={{ color: '#1677ff' }}
            />
          </Card>
        </Col>
        <Col span={8}>
          <Card>
            <Statistic
              title="数据库状态"
              valueRender={() => (
                <Tag color={dbProbe?.success ? 'green' : 'red'}>
                  {dbProbe?.success ? '可用' : '异常'}
                </Tag>
              )}
            />
            <Typography.Paragraph style={{ marginTop: 8 }} type="secondary">
              {dbProbe?.message ?? '等待检测'}
            </Typography.Paragraph>
          </Card>
        </Col>
        <Col span={8}>
          <Card>
            <Statistic
              title="Redis 状态"
              valueRender={() => (
                <Tag color={redisProbe?.success ? 'green' : 'red'}>
                  {redisProbe?.success ? '可用' : '异常'}
                </Tag>
              )}
            />
            <Typography.Paragraph style={{ marginTop: 8 }} type="secondary">
              {redisProbe?.message ?? '等待检测'}
            </Typography.Paragraph>
          </Card>
        </Col>
      </Row>
    </>
  );
};

