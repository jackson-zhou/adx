import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { Button, Card, Form, Input, message, Modal, Select, Table, Tag, Typography } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined, CheckCircleOutlined, CloseCircleOutlined } from '@ant-design/icons';
import { useState } from 'react';

import { apiClient } from '@/api/client';

type Creative = {
  creativeId: number;
  crid: string;
  slotId: number;
  dspId: number;
  creativeStatus: number;
  title: string;
  textDesc: string;
  imgUrl: string;
  videoUrl: string;
  landingPage: string;
  createTime: string;
};

type CreativeListResponse = {
  items: Creative[];
  total: number;
  page: number;
  pageSize: number;
};

export const CreativeListPage = () => {
  const [form] = Form.useForm();
  const [editingCreative, setEditingCreative] = useState<Creative | null>(null);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery<CreativeListResponse>({
    queryKey: ['creatives', form.getFieldsValue()],
    queryFn: async () => {
      const params = form.getFieldsValue();
      const { data } = await apiClient.get('/api/creatives', { params });
      return data;
    }
  });

  const createMutation = useMutation({
    mutationFn: async (creative: Partial<Creative>) => {
      await apiClient.post('/api/creatives', creative);
    },
    onSuccess: () => {
      message.success('创建成功');
      setIsModalOpen(false);
      setEditingCreative(null);
      queryClient.invalidateQueries({ queryKey: ['creatives'] });
    }
  });

  const updateMutation = useMutation({
    mutationFn: async ({ id, creative }: { id: number; creative: Partial<Creative> }) => {
      await apiClient.put(`/api/creatives/${id}`, creative);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsModalOpen(false);
      setEditingCreative(null);
      queryClient.invalidateQueries({ queryKey: ['creatives'] });
    }
  });

  const deleteMutation = useMutation({
    mutationFn: async (id: number) => {
      await apiClient.delete(`/api/creatives/${id}`);
    },
    onSuccess: () => {
      message.success('删除成功');
      queryClient.invalidateQueries({ queryKey: ['creatives'] });
    }
  });

  const auditMutation = useMutation({
    mutationFn: async ({ id, status, reason }: { id: number; status: number; reason?: string }) => {
      await apiClient.post(`/api/creatives/${id}/audit`, null, { params: { status, reason } });
    },
    onSuccess: () => {
      message.success('审核成功');
      queryClient.invalidateQueries({ queryKey: ['creatives'] });
    }
  });

  const handleCreate = () => {
    setEditingCreative(null);
    setIsModalOpen(true);
  };

  const handleEdit = (creative: Creative) => {
    setEditingCreative(creative);
    setIsModalOpen(true);
  };

  const handleDelete = (id: number) => {
    Modal.confirm({
      title: '确认删除',
      content: '确定要删除这个创意吗？',
      onOk: () => deleteMutation.mutate(id)
    });
  };

  const handleAudit = (id: number, status: number) => {
    Modal.confirm({
      title: status === 1 ? '确认通过' : '确认拒绝',
      content: '确定要执行此操作吗？',
      onOk: () => auditMutation.mutate({ id, status })
    });
  };

  const handleSubmit = (values: Partial<Creative>) => {
    if (editingCreative) {
      updateMutation.mutate({ id: editingCreative.creativeId, creative: values });
    } else {
      createMutation.mutate(values);
    }
  };

  const statusMap: Record<number, { text: string; color: string }> = {
    0: { text: '待审核', color: 'orange' },
    1: { text: '已通过', color: 'green' },
    2: { text: '已拒绝', color: 'red' },
    3: { text: '已删除', color: 'default' }
  };

  return (
    <Card>
      <div style={{ marginBottom: 16, display: 'flex', justifyContent: 'space-between' }}>
        <Typography.Title level={4}>创意管理</Typography.Title>
        <Button type="primary" icon={<PlusOutlined />} onClick={handleCreate}>
          新建创意
        </Button>
      </div>

      <Form form={form} layout="inline" style={{ marginBottom: 16 }}>
        <Form.Item name="crid">
          <Input placeholder="创意ID" allowClear />
        </Form.Item>
        <Form.Item name="slotId">
          <Input placeholder="广告位ID" allowClear type="number" />
        </Form.Item>
        <Form.Item name="dspId">
          <Input placeholder="DSP ID" allowClear type="number" />
        </Form.Item>
        <Form.Item name="creativeStatus">
          <Select placeholder="状态" allowClear style={{ width: 120 }}>
            {Object.entries(statusMap).map(([value, { text }]) => (
              <Select.Option key={value} value={Number(value)}>
                {text}
              </Select.Option>
            ))}
          </Select>
        </Form.Item>
        <Form.Item>
          <Button type="primary" onClick={() => queryClient.invalidateQueries({ queryKey: ['creatives'] })}>
            查询
          </Button>
        </Form.Item>
      </Form>

      <Table<Creative>
        loading={isLoading}
        dataSource={data?.items ?? []}
        rowKey="creativeId"
        pagination={{
          current: data?.page,
          pageSize: data?.pageSize,
          total: data?.total,
          showSizeChanger: true,
          showTotal: (total) => `共 ${total} 条`
        }}
        columns={[
          { title: 'ID', dataIndex: 'creativeId', width: 80 },
          { title: '创意ID', dataIndex: 'crid', width: 150 },
          { title: '广告位ID', dataIndex: 'slotId', width: 100 },
          { title: 'DSP ID', dataIndex: 'dspId', width: 100 },
          { title: '标题', dataIndex: 'title', ellipsis: true },
          { title: '描述', dataIndex: 'textDesc', ellipsis: true },
          {
            title: '状态',
            dataIndex: 'creativeStatus',
            width: 100,
            render: (status: number) => {
              const statusInfo = statusMap[status] || { text: '未知', color: 'default' };
              return <Tag color={statusInfo.color}>{statusInfo.text}</Tag>;
            }
          },
          {
            title: '操作',
            width: 200,
            fixed: 'right',
            render: (_: any, record: Creative) => (
              <>
                <Button type="link" icon={<EditOutlined />} onClick={() => handleEdit(record)}>
                  编辑
                </Button>
                {record.creativeStatus === 0 && (
                  <>
                    <Button
                      type="link"
                      icon={<CheckCircleOutlined />}
                      onClick={() => handleAudit(record.creativeId, 1)}
                    >
                      通过
                    </Button>
                    <Button
                      type="link"
                      danger
                      icon={<CloseCircleOutlined />}
                      onClick={() => handleAudit(record.creativeId, 2)}
                    >
                      拒绝
                    </Button>
                  </>
                )}
                <Button type="link" danger icon={<DeleteOutlined />} onClick={() => handleDelete(record.creativeId)}>
                  删除
                </Button>
              </>
            )
          }
        ]}
      />

      <Modal
        title={editingCreative ? '编辑创意' : '新建创意'}
        open={isModalOpen}
        onCancel={() => {
          setIsModalOpen(false);
          setEditingCreative(null);
        }}
        footer={null}
        width={800}
      >
        <Form initialValues={editingCreative ?? {}} onFinish={handleSubmit} layout="vertical">
          <Form.Item name="crid" label="创意ID" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="slotId" label="广告位ID" rules={[{ required: true }]}>
            <Input type="number" />
          </Form.Item>
          <Form.Item name="dspId" label="DSP ID" rules={[{ required: true }]}>
            <Input type="number" />
          </Form.Item>
          <Form.Item name="title" label="标题">
            <Input />
          </Form.Item>
          <Form.Item name="textDesc" label="描述">
            <Input.TextArea rows={3} />
          </Form.Item>
          <Form.Item name="imgUrl" label="图片URL">
            <Input />
          </Form.Item>
          <Form.Item name="videoUrl" label="视频URL">
            <Input />
          </Form.Item>
          <Form.Item name="landingPage" label="落地页">
            <Input />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" loading={createMutation.isPending || updateMutation.isPending}>
              提交
            </Button>
            <Button style={{ marginLeft: 8 }} onClick={() => setIsModalOpen(false)}>
              取消
            </Button>
          </Form.Item>
        </Form>
      </Modal>
    </Card>
  );
};

