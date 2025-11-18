import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { Button, Card, Form, Input, message, Modal, Select, Table, Tag, Typography } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined } from '@ant-design/icons';
import { useState } from 'react';

import { apiClient } from '@/api/client';

type Slot = {
  slotId: number;
  slotName: string;
  channelId: number;
  isEnable: number;
  billingType: number;
  settlementType: number;
  lowPrice: number;
  createTime: string;
};

type SlotListResponse = {
  items: Slot[];
  total: number;
  page: number;
  pageSize: number;
};

export const SlotListPage = () => {
  const [form] = Form.useForm();
  const [editingSlot, setEditingSlot] = useState<Slot | null>(null);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery<SlotListResponse>({
    queryKey: ['slots', form.getFieldsValue()],
    queryFn: async () => {
      const params = form.getFieldsValue();
      const { data } = await apiClient.get('/api/slots', { params });
      return data;
    }
  });

  const createMutation = useMutation({
    mutationFn: async (slot: Partial<Slot>) => {
      await apiClient.post('/api/slots', slot);
    },
    onSuccess: () => {
      message.success('创建成功');
      setIsModalOpen(false);
      setEditingSlot(null);
      queryClient.invalidateQueries({ queryKey: ['slots'] });
    }
  });

  const updateMutation = useMutation({
    mutationFn: async ({ id, slot }: { id: number; slot: Partial<Slot> }) => {
      await apiClient.put(`/api/slots/${id}`, slot);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsModalOpen(false);
      setEditingSlot(null);
      queryClient.invalidateQueries({ queryKey: ['slots'] });
    }
  });

  const deleteMutation = useMutation({
    mutationFn: async (id: number) => {
      await apiClient.delete(`/api/slots/${id}`);
    },
    onSuccess: () => {
      message.success('删除成功');
      queryClient.invalidateQueries({ queryKey: ['slots'] });
    }
  });

  const handleCreate = () => {
    setEditingSlot(null);
    setIsModalOpen(true);
  };

  const handleEdit = (slot: Slot) => {
    setEditingSlot(slot);
    setIsModalOpen(true);
  };

  const handleDelete = (id: number) => {
    Modal.confirm({
      title: '确认删除',
      content: '确定要删除这个广告位吗？',
      onOk: () => deleteMutation.mutate(id)
    });
  };

  const handleSubmit = (values: Partial<Slot>) => {
    if (editingSlot) {
      updateMutation.mutate({ id: editingSlot.slotId, slot: values });
    } else {
      createMutation.mutate(values);
    }
  };

  return (
    <Card>
      <div style={{ marginBottom: 16, display: 'flex', justifyContent: 'space-between' }}>
        <Typography.Title level={4}>广告位管理</Typography.Title>
        <Button type="primary" icon={<PlusOutlined />} onClick={handleCreate}>
          新建广告位
        </Button>
      </div>

      <Form form={form} layout="inline" style={{ marginBottom: 16 }}>
        <Form.Item name="slotName">
          <Input placeholder="广告位名称" allowClear />
        </Form.Item>
        <Form.Item name="channelId">
          <Select placeholder="渠道" allowClear style={{ width: 150 }}>
            {/* TODO: 加载渠道列表 */}
          </Select>
        </Form.Item>
        <Form.Item name="isEnable">
          <Select placeholder="状态" allowClear style={{ width: 120 }}>
            <Select.Option value={0}>禁用</Select.Option>
            <Select.Option value={1}>启用</Select.Option>
          </Select>
        </Form.Item>
        <Form.Item>
          <Button type="primary" onClick={() => queryClient.invalidateQueries({ queryKey: ['slots'] })}>
            查询
          </Button>
        </Form.Item>
      </Form>

      <Table<Slot>
        loading={isLoading}
        dataSource={data?.items ?? []}
        rowKey="slotId"
        pagination={{
          current: data?.page,
          pageSize: data?.pageSize,
          total: data?.total,
          showSizeChanger: true,
          showTotal: (total) => `共 ${total} 条`
        }}
        columns={[
          { title: 'ID', dataIndex: 'slotId', width: 80 },
          { title: '名称', dataIndex: 'slotName' },
          { title: '渠道ID', dataIndex: 'channelId', width: 100 },
          {
            title: '状态',
            dataIndex: 'isEnable',
            width: 100,
            render: (status: number) => (
              <Tag color={status === 1 ? 'green' : 'red'}>{status === 1 ? '启用' : '禁用'}</Tag>
            )
          },
          {
            title: '计费类型',
            dataIndex: 'billingType',
            width: 100,
            render: (type: number) => {
              const types: Record<number, string> = { 1: 'CPM', 2: 'CPC', 3: 'CPA' };
              return types[type] || '未知';
            }
          },
          {
            title: '结算类型',
            dataIndex: 'settlementType',
            width: 100,
            render: (type: number) => {
              const types: Record<number, string> = { 0: '固价', 1: '分成', 2: '竞价' };
              return types[type] || '未知';
            }
          },
          { title: '底价', dataIndex: 'lowPrice', width: 100, render: (price: number) => `¥${price / 1000}` },
          {
            title: '操作',
            width: 150,
            fixed: 'right',
            render: (_: any, record: Slot) => (
              <>
                <Button type="link" icon={<EditOutlined />} onClick={() => handleEdit(record)}>
                  编辑
                </Button>
                <Button type="link" danger icon={<DeleteOutlined />} onClick={() => handleDelete(record.slotId)}>
                  删除
                </Button>
              </>
            )
          }
        ]}
      />

      <Modal
        title={editingSlot ? '编辑广告位' : '新建广告位'}
        open={isModalOpen}
        onCancel={() => {
          setIsModalOpen(false);
          setEditingSlot(null);
        }}
        footer={null}
        width={600}
      >
        <Form
          initialValues={editingSlot ?? {}}
          onFinish={handleSubmit}
          layout="vertical"
        >
          <Form.Item name="slotName" label="广告位名称" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="channelId" label="渠道ID" rules={[{ required: true }]}>
            <Input type="number" />
          </Form.Item>
          <Form.Item name="billingType" label="计费类型" rules={[{ required: true }]}>
            <Select>
              <Select.Option value={1}>CPM</Select.Option>
              <Select.Option value={2}>CPC</Select.Option>
              <Select.Option value={3}>CPA</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item name="settlementType" label="结算类型" rules={[{ required: true }]}>
            <Select>
              <Select.Option value={0}>固价</Select.Option>
              <Select.Option value={1}>分成</Select.Option>
              <Select.Option value={2}>竞价</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item name="lowPrice" label="底价（分）">
            <Input type="number" />
          </Form.Item>
          <Form.Item name="isEnable" label="状态">
            <Select>
              <Select.Option value={0}>禁用</Select.Option>
              <Select.Option value={1}>启用</Select.Option>
            </Select>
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

