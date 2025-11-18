import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { Button, Card, Form, Input, message, Modal, Select, Table, Tag, Tabs, Typography } from 'antd';
import { PlusOutlined, EditOutlined, DeleteOutlined } from '@ant-design/icons';
import { useState } from 'react';

import { apiClient } from '@/api/client';

type Dsp = {
  dspId: number;
  dspName: string;
  dspType: number;
  bidUrl: string;
  ekey: string;
  priceMacro: string;
};

type DspSlot = {
  dspSlotId: number;
  dspId: number;
  dspSlotName: string;
  dspSlotCode: string;
  billingType: number;
  settlementType: number;
  cpmPrice: number;
  maxQps: number;
  isEnable: number;
};

type DspListResponse = {
  items: Dsp[];
  total: number;
  page: number;
  pageSize: number;
};

type DspSlotListResponse = {
  items: DspSlot[];
  total: number;
  page: number;
  pageSize: number;
};

export const DspListPage = () => {
  const [form] = Form.useForm();
  const [slotForm] = Form.useForm();
  const [editingDsp, setEditingDsp] = useState<Dsp | null>(null);
  const [editingSlot, setEditingSlot] = useState<DspSlot | null>(null);
  const [isDspModalOpen, setIsDspModalOpen] = useState(false);
  const [isSlotModalOpen, setIsSlotModalOpen] = useState(false);
  const [selectedDspId, setSelectedDspId] = useState<number | null>(null);
  const queryClient = useQueryClient();

  const { data: dspData, isLoading: dspLoading } = useQuery<DspListResponse>({
    queryKey: ['dsps', form.getFieldsValue()],
    queryFn: async () => {
      const params = form.getFieldsValue();
      const { data } = await apiClient.get('/api/dsps', { params });
      return data;
    }
  });

  const { data: slotData, isLoading: slotLoading } = useQuery<DspSlotListResponse>({
    queryKey: ['dsp-slots', selectedDspId, slotForm.getFieldsValue()],
    queryFn: async () => {
      const params = { ...slotForm.getFieldsValue(), dspId: selectedDspId };
      const { data } = await apiClient.get(`/api/dsps/${selectedDspId}/slots`, { params });
      return data;
    },
    enabled: selectedDspId !== null
  });

  const createDspMutation = useMutation({
    mutationFn: async (dsp: Partial<Dsp>) => {
      await apiClient.post('/api/dsps', dsp);
    },
    onSuccess: () => {
      message.success('创建成功');
      setIsDspModalOpen(false);
      setEditingDsp(null);
      queryClient.invalidateQueries({ queryKey: ['dsps'] });
    }
  });

  const updateDspMutation = useMutation({
    mutationFn: async ({ id, dsp }: { id: number; dsp: Partial<Dsp> }) => {
      await apiClient.put(`/api/dsps/${id}`, dsp);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsDspModalOpen(false);
      setEditingDsp(null);
      queryClient.invalidateQueries({ queryKey: ['dsps'] });
    }
  });

  const createSlotMutation = useMutation({
    mutationFn: async (slot: Partial<DspSlot>) => {
      await apiClient.post('/api/dsps/slots', slot);
    },
    onSuccess: () => {
      message.success('创建成功');
      setIsSlotModalOpen(false);
      setEditingSlot(null);
      queryClient.invalidateQueries({ queryKey: ['dsp-slots'] });
    }
  });

  const updateSlotMutation = useMutation({
    mutationFn: async ({ id, slot }: { id: number; slot: Partial<DspSlot> }) => {
      await apiClient.put(`/api/dsps/slots/${id}`, slot);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsSlotModalOpen(false);
      setEditingSlot(null);
      queryClient.invalidateQueries({ queryKey: ['dsp-slots'] });
    }
  });

  const deleteSlotMutation = useMutation({
    mutationFn: async (id: number) => {
      await apiClient.delete(`/api/dsps/slots/${id}`);
    },
    onSuccess: () => {
      message.success('删除成功');
      queryClient.invalidateQueries({ queryKey: ['dsp-slots'] });
    }
  });

  const handleCreateDsp = () => {
    setEditingDsp(null);
    setIsDspModalOpen(true);
  };

  const handleEditDsp = (dsp: Dsp) => {
    setEditingDsp(dsp);
    setIsDspModalOpen(true);
  };

  const handleCreateSlot = () => {
    if (!selectedDspId) {
      message.warning('请先选择 DSP');
      return;
    }
    setEditingSlot(null);
    setIsSlotModalOpen(true);
  };

  const handleEditSlot = (slot: DspSlot) => {
    setEditingSlot(slot);
    setIsSlotModalOpen(true);
  };

  const handleDeleteSlot = (id: number) => {
    Modal.confirm({
      title: '确认删除',
      content: '确定要删除这个 DSP 广告位吗？',
      onOk: () => deleteSlotMutation.mutate(id)
    });
  };

  const handleDspSubmit = (values: Partial<Dsp>) => {
    if (editingDsp) {
      updateDspMutation.mutate({ id: editingDsp.dspId, dsp: values });
    } else {
      createDspMutation.mutate(values);
    }
  };

  const handleSlotSubmit = (values: Partial<DspSlot>) => {
    if (!selectedDspId) {
      message.error('请先选择 DSP');
      return;
    }
    const slot = { ...values, dspId: selectedDspId };
    if (editingSlot) {
      updateSlotMutation.mutate({ id: editingSlot.dspSlotId, slot });
    } else {
      createSlotMutation.mutate(slot);
    }
  };

  const tabItems = [
    {
      key: 'dsp',
      label: 'DSP 管理',
      children: (
        <>
          <div style={{ marginBottom: 16, display: 'flex', justifyContent: 'space-between' }}>
            <Typography.Title level={4}>DSP 管理</Typography.Title>
            <Button type="primary" icon={<PlusOutlined />} onClick={handleCreateDsp}>
              新建 DSP
            </Button>
          </div>

          <Form form={form} layout="inline" style={{ marginBottom: 16 }}>
            <Form.Item name="dspName">
              <Input placeholder="DSP 名称" allowClear />
            </Form.Item>
            <Form.Item>
              <Button type="primary" onClick={() => queryClient.invalidateQueries({ queryKey: ['dsps'] })}>
                查询
              </Button>
            </Form.Item>
          </Form>

          <Table<Dsp>
            loading={dspLoading}
            dataSource={dspData?.items ?? []}
            rowKey="dspId"
            pagination={{
              current: dspData?.page,
              pageSize: dspData?.pageSize,
              total: dspData?.total,
              showSizeChanger: true,
              showTotal: (total) => `共 ${total} 条`
            }}
            onRow={(record) => ({
              onClick: () => setSelectedDspId(record.dspId)
            })}
            rowSelection={{
              type: 'radio',
              selectedRowKeys: selectedDspId ? [selectedDspId] : [],
              onSelect: (record) => setSelectedDspId(record.dspId)
            }}
            columns={[
              { title: 'ID', dataIndex: 'dspId', width: 80 },
              { title: '名称', dataIndex: 'dspName' },
              {
                title: '类型',
                dataIndex: 'dspType',
                width: 100,
                render: (type: number) => {
                  const types: Record<number, string> = { 1: '类型1', 2: '类型2' };
                  return types[type] || '未知';
                }
              },
              { title: '竞价URL', dataIndex: 'bidUrl', ellipsis: true },
              {
                title: '操作',
                width: 150,
                fixed: 'right',
                render: (_: any, record: Dsp) => (
                  <>
                    <Button type="link" icon={<EditOutlined />} onClick={() => handleEditDsp(record)}>
                      编辑
                    </Button>
                  </>
                )
              }
            ]}
          />
        </>
      )
    },
    {
      key: 'slot',
      label: 'DSP 广告位管理',
      children: (
        <>
          <div style={{ marginBottom: 16, display: 'flex', justifyContent: 'space-between' }}>
            <Typography.Title level={4}>DSP 广告位管理</Typography.Title>
            <Button
              type="primary"
              icon={<PlusOutlined />}
              onClick={handleCreateSlot}
              disabled={!selectedDspId}
            >
              新建广告位
            </Button>
          </div>

          {selectedDspId && (
            <>
              <Form form={slotForm} layout="inline" style={{ marginBottom: 16 }}>
                <Form.Item name="dspSlotName">
                  <Input placeholder="广告位名称" allowClear />
                </Form.Item>
                <Form.Item>
                  <Button type="primary" onClick={() => queryClient.invalidateQueries({ queryKey: ['dsp-slots'] })}>
                    查询
                  </Button>
                </Form.Item>
              </Form>

              <Table<DspSlot>
                loading={slotLoading}
                dataSource={slotData?.items ?? []}
                rowKey="dspSlotId"
                pagination={{
                  current: slotData?.page,
                  pageSize: slotData?.pageSize,
                  total: slotData?.total,
                  showSizeChanger: true,
                  showTotal: (total) => `共 ${total} 条`
                }}
                columns={[
                  { title: 'ID', dataIndex: 'dspSlotId', width: 80 },
                  { title: '名称', dataIndex: 'dspSlotName' },
                  { title: '代码', dataIndex: 'dspSlotCode', width: 150 },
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
                  { title: 'CPM价格', dataIndex: 'cpmPrice', width: 100, render: (price: number) => `¥${price / 1000}` },
                  { title: '最大QPS', dataIndex: 'maxQps', width: 100 },
                  {
                    title: '操作',
                    width: 150,
                    fixed: 'right',
                    render: (_: any, record: DspSlot) => (
                      <>
                        <Button type="link" icon={<EditOutlined />} onClick={() => handleEditSlot(record)}>
                          编辑
                        </Button>
                        <Button type="link" danger icon={<DeleteOutlined />} onClick={() => handleDeleteSlot(record.dspSlotId)}>
                          删除
                        </Button>
                      </>
                    )
                  }
                ]}
              />
            </>
          )}
          {!selectedDspId && (
            <div style={{ textAlign: 'center', padding: 40, color: '#999' }}>
              请先在左侧选择 DSP
            </div>
          )}
        </>
      )
    }
  ];

  return (
    <Card>
      <Tabs items={tabItems} />
      
      <Modal
        title={editingDsp ? '编辑 DSP' : '新建 DSP'}
        open={isDspModalOpen}
        onCancel={() => {
          setIsDspModalOpen(false);
          setEditingDsp(null);
        }}
        footer={null}
        width={600}
      >
        <Form initialValues={editingDsp ?? {}} onFinish={handleDspSubmit} layout="vertical">
          <Form.Item name="dspName" label="DSP 名称" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="dspType" label="类型" rules={[{ required: true }]}>
            <Select>
              <Select.Option value={1}>类型1</Select.Option>
              <Select.Option value={2}>类型2</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item name="bidUrl" label="竞价URL" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="ekey" label="加密密钥">
            <Input />
          </Form.Item>
          <Form.Item name="priceMacro" label="价格宏">
            <Input />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" loading={createDspMutation.isPending || updateDspMutation.isPending}>
              提交
            </Button>
            <Button style={{ marginLeft: 8 }} onClick={() => setIsDspModalOpen(false)}>
              取消
            </Button>
          </Form.Item>
        </Form>
      </Modal>

      <Modal
        title={editingSlot ? '编辑 DSP 广告位' : '新建 DSP 广告位'}
        open={isSlotModalOpen}
        onCancel={() => {
          setIsSlotModalOpen(false);
          setEditingSlot(null);
        }}
        footer={null}
        width={600}
      >
        <Form initialValues={editingSlot ?? {}} onFinish={handleSlotSubmit} layout="vertical">
          <Form.Item name="dspSlotName" label="广告位名称" rules={[{ required: true }]}>
            <Input />
          </Form.Item>
          <Form.Item name="dspSlotCode" label="广告位代码" rules={[{ required: true }]}>
            <Input />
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
          <Form.Item name="cpmPrice" label="CPM价格（分）">
            <Input type="number" />
          </Form.Item>
          <Form.Item name="maxQps" label="最大QPS">
            <Input type="number" />
          </Form.Item>
          <Form.Item name="isEnable" label="状态">
            <Select>
              <Select.Option value={0}>禁用</Select.Option>
              <Select.Option value={1}>启用</Select.Option>
            </Select>
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" loading={createSlotMutation.isPending || updateSlotMutation.isPending}>
              提交
            </Button>
            <Button style={{ marginLeft: 8 }} onClick={() => setIsSlotModalOpen(false)}>
              取消
            </Button>
          </Form.Item>
        </Form>
      </Modal>
    </Card>
  );
};

