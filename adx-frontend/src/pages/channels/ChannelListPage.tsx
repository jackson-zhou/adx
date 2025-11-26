import { useMutation, useQuery } from '@tanstack/react-query';
import { EditOutlined, PlusOutlined, UploadOutlined } from '@ant-design/icons';
import { Button, Card, Form, Image, Input, message, Modal, Popover, Select, Space, Table, Typography, Upload } from 'antd';
import dayjs from 'dayjs';
import { useState } from 'react';

import { BaseDatePicker } from '@/components/date/BaseDatePicker';
import { SearchChannelSelect } from '@/components/select';
import { TableToolbar } from '@/components/table/TableToolbar';
import { useTable } from '@/hooks/useTable';
import { channelService } from '@/services/channel';
import { userStore } from '@/store/userStore';
import type { Channel } from '@/types/channel';
import { CHANNEL_TYPE_MAP, CHANNEL_STATUS_MAP } from '@/types/channel';

const columns = [
  { field: 'channelId', title: '渠道ID', width: 100 },
  { field: 'channelName', title: '渠道名称', width: 120 },
  { field: 'channelType', title: '渠道类型', width: 100 },
  { field: 'isEnable', title: '渠道状态', width: 100 },
  { field: 'ekey', title: '渠道密钥', width: 150 },
  { field: 'companyName', title: '公司名称', width: 150 },
  { field: 'imageUrl', title: '营业执照', width: 120 },
  { field: 'contactName', title: '联系人', width: 100 },
  { field: 'contactPhone', title: '联系电话', width: 120 },
  { field: 'mailBox', title: '联系邮箱', width: 150 },
  { field: 'taxPoint', title: '收益分成', width: 100 },
  { field: 'account', title: '账户', width: 120 },
  { field: 'createTime', title: '创建时间', width: 180 }
];

export const ChannelListPage = () => {
  const [form] = Form.useForm();
  const [modalForm] = Form.useForm();
  const [searchVisible, setSearchVisible] = useState(true);
  const [visibleColumns, setVisibleColumns] = useState(columns);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingChannel, setEditingChannel] = useState<Channel | null>(null);
  const [dateRange, setDateRange] = useState<{ startTime?: string; endTime?: string }>({});
  const { token } = userStore();

  const { data, loading, pagination, handleTableChange, handleSearch, refresh } = useTable<Channel>({
    fetchData: async (params) => {
      const result = await channelService.getList(params);
      return { data: result.records, total: result.total };
    },
    initialParams: { pageNum: 1, pageSize: 30 }
  });

  // 获取主体信息列表
  const { data: subjectList = [] } = useQuery({
    queryKey: ['subjectList'],
    queryFn: () => channelService.getSubjectInfo()
  });

  // 获取渠道主体列表
  const { data: channelSubjectList = [] } = useQuery({
    queryKey: ['channelSubjectList'],
    queryFn: () => channelService.getChannelSubjectList()
  });

  // 新增渠道
  const createMutation = useMutation({
    mutationFn: async (channel: Partial<Channel>) => {
      await channelService.add(channel);
    },
    onSuccess: () => {
      message.success('新增成功');
      setIsModalOpen(false);
      setEditingChannel(null);
      modalForm.resetFields();
      refresh();
    },
    onError: (error: any) => {
      message.error(error?.message || '新增失败');
    }
  });

  // 更新渠道
  const updateMutation = useMutation({
    mutationFn: async (channel: Partial<Channel>) => {
      await channelService.update(channel);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsModalOpen(false);
      setEditingChannel(null);
      modalForm.resetFields();
      refresh();
    },
    onError: (error: any) => {
      message.error(error?.message || '更新失败');
    }
  });

  const handleFormSearch = () => {
    const values = form.getFieldsValue();
    // 合并表单值和日期范围
    const searchParams = {
      ...values,
      startTime: dateRange.startTime,
      endTime: dateRange.endTime
    };
    handleSearch(searchParams);
  };

  const handleDateChange = (range: { startTime?: string; endTime?: string }) => {
    setDateRange(range);
    form.setFieldsValue({
      startTime: range.startTime,
      endTime: range.endTime
    });
  };

  const handleReset = () => {
    form.resetFields();
    setDateRange({});
    // 重置后重新搜索
    handleSearch({ pageNum: 1, pageSize: 30 });
  };

  const handleCreate = () => {
    setEditingChannel(null);
    setIsModalOpen(true);
    modalForm.resetFields();
  };

  const handleEdit = async (channel: Channel) => {
    if (!channel.channelId) return;
    try {
      const channelInfo = await channelService.getInfo(channel.channelId);
      setEditingChannel(channelInfo);
      setIsModalOpen(true);
      modalForm.setFieldsValue({
        ...channelInfo,
        isEnable: channelInfo.isEnable ? 1 : 0
      });
    } catch (error) {
      message.error('获取渠道信息失败');
    }
  };

  const handleSubmit = (values: any) => {
    const submitData: Partial<Channel> = {
      ...values,
      isEnable: values.isEnable === 1,
      taxPoint: values.taxPoint ? Number(values.taxPoint) : 0,
      channelId: editingChannel?.channelId
    };

    if (editingChannel?.channelId) {
      updateMutation.mutate(submitData);
    } else {
      createMutation.mutate(submitData);
    }
  };

  const handleImageUpload = (info: any) => {
    if (info.file.status === 'done' && info.file.response) {
      // 响应已经被apiClient的拦截器处理过，直接使用response或response.data
      const imageUrl = info.file.response?.data || info.file.response || info.file.response?.url;
      if (imageUrl) {
        modalForm.setFieldsValue({ imageUrl });
        message.success('图片上传成功');
      } else {
        message.error('获取图片URL失败');
      }
    } else if (info.file.status === 'error') {
      message.error('图片上传失败');
    }
  };

  const tableColumns = [
    ...visibleColumns.map((col) => {
      const baseCol: {
        title: string;
        dataIndex: string;
        width?: number;
        align: 'center';
        render?: (value: unknown, record: Channel) => React.ReactNode;
      } = {
        title: col.title,
        dataIndex: col.field,
        width: col.width,
        align: 'center' as const
      };

      if (col.field === 'channelType') {
        baseCol.render = (type: number) => CHANNEL_TYPE_MAP[type as keyof typeof CHANNEL_TYPE_MAP] || '-';
      } else if (col.field === 'isEnable') {
        baseCol.render = (isEnable: boolean) => (isEnable ? '禁用' : '正常');
      } else if (col.field === 'imageUrl') {
        baseCol.render = (url: string) => {
          if (!url) return '-';
          const imgUrl = `${import.meta.env.VITE_IMG_URL ?? ''}${url}`;
          return (
            <Popover
              content={<Image src={imgUrl} alt="营业执照" style={{ height: 250 }} />}
              trigger="hover"
            >
              <Image src={imgUrl} alt="营业执照" width={100} preview={false} />
            </Popover>
          );
        };
      } else if (col.field === 'createTime') {
        baseCol.render = (text: string) => (text ? dayjs(text).format('YYYY-MM-DD HH:mm:ss') : '-');
      }

      return baseCol;
    }),
    {
      title: '操作',
      width: 100,
      fixed: 'right' as const,
      render: (_: unknown, record: Channel) => (
        <Button type="link" icon={<EditOutlined />} onClick={() => handleEdit(record)}>
          编辑
        </Button>
      )
    }
  ];

  return (
    <Card>
      <Typography.Title level={4}>渠道管理</Typography.Title>

      {searchVisible && (
        <Card size="small" style={{ marginBottom: 16, background: '#fff' }}>
          <Form form={form} layout="inline" onFinish={handleFormSearch}>
            <Form.Item name="channelId">
              <SearchChannelSelect placeholder="渠道" style={{ width: 200 }} />
            </Form.Item>
            <Form.Item name="isEnable">
              <Select placeholder="审核状态" allowClear style={{ width: 110 }}>
                {Object.entries(CHANNEL_STATUS_MAP).map(([value, label]) => (
                  <Select.Option key={value} value={Number(value)}>
                    {label}
                  </Select.Option>
                ))}
              </Select>
            </Form.Item>
            <Form.Item name="companyName">
              <Input placeholder="请输入公司名称" allowClear style={{ width: 200 }} />
            </Form.Item>
            <Form.Item>
              <BaseDatePicker onChange={handleDateChange} style={{ width: 270 }} />
            </Form.Item>
            <Form.Item>
              <Space>
                <Button type="primary" htmlType="submit">
                  搜索
                </Button>
                <Button onClick={handleReset}>重置</Button>
              </Space>
            </Form.Item>
          </Form>
        </Card>
      )}

      <TableToolbar
        columns={columns}
        tableId="channel-list"
        onColumnsChange={setVisibleColumns}
        onRefresh={refresh}
        onSearchToggle={() => setSearchVisible(!searchVisible)}
      >
        <Button type="primary" icon={<PlusOutlined />} onClick={handleCreate}>
          新增
        </Button>
      </TableToolbar>

      <Table<Channel>
        loading={loading}
        dataSource={data}
        rowKey="channelId"
        scroll={{ x: 1500 }}
        pagination={pagination}
        onChange={handleTableChange}
        columns={tableColumns}
      />

      <Modal
        title={editingChannel ? '编辑渠道' : '新增渠道'}
        open={isModalOpen}
        onCancel={() => {
          setIsModalOpen(false);
          setEditingChannel(null);
          modalForm.resetFields();
        }}
        footer={null}
        width={800}
        destroyOnClose
      >
        <Form
          form={modalForm}
          layout="vertical"
          onFinish={handleSubmit}
          initialValues={{
            channelType: 1,
            isEnable: 0,
            taxPoint: 0
          }}
        >
          <Form.Item name="companyName" label="公司名称" rules={[{ required: true, message: '请输入公司名称' }]}>
            <Input placeholder="请输入公司名称" />
          </Form.Item>

          <Form.Item name="contactName" label="联系人" rules={[{ required: true, message: '请输入联系人' }]}>
            <Input placeholder="请输入联系人" />
          </Form.Item>

          <Form.Item
            name="contactPhone"
            label="联系电话"
            rules={[
              { required: true, message: '请输入联系电话' },
              { pattern: /^1[3-9]\d{9}$/, message: '请输入正确的手机号码' }
            ]}
          >
            <Input placeholder="请输入联系电话" />
          </Form.Item>

          <Form.Item
            name="mailBox"
            label="联系邮箱"
            rules={[
              { required: true, message: '请输入联系邮箱' },
              { type: 'email', message: '请输入正确的邮箱地址' }
            ]}
          >
            <Input placeholder="请输入联系邮箱" />
          </Form.Item>

          <Form.Item
            name="taxPoint"
            label="收益分成"
            rules={[
              { required: false, message: '请输入收益分成' },
              { type: 'number', min: 0, max: 100, message: '收益分成应在0-100之间' }
            ]}
          >
            <Input type="number" placeholder="请输入收益分成" />
          </Form.Item>

          <Form.Item name="subjectId" label="主体名称" rules={[{ required: true, message: '请选择主体名称' }]}>
            <Select placeholder="请选择主体名称" allowClear>
              {subjectList.map((subject) => (
                <Select.Option key={subject.subjectId} value={subject.subjectId}>
                  {subject.subjectName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>

          <Form.Item name="channelSubject" label="渠道主体" rules={[{ required: true, message: '请选择渠道主体' }]}>
            <Select placeholder="请选择渠道主体" allowClear>
              {channelSubjectList.map((subject) => (
                <Select.Option key={subject.subjectId} value={subject.subjectId}>
                  {subject.subjectName}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>

          <Form.Item name="imageUrl" label="营业执照">
            <Space direction="vertical" style={{ width: '100%' }}>
              <Form.Item noStyle shouldUpdate={(prevValues, currentValues) => prevValues.imageUrl !== currentValues.imageUrl}>
                {({ getFieldValue }) => {
                  const imageUrl = getFieldValue('imageUrl');
                  return imageUrl ? (
                    <Image
                      src={`${import.meta.env.VITE_IMG_URL ?? ''}${imageUrl}`}
                      alt="营业执照"
                      width={200}
                      preview
                    />
                  ) : null;
                }}
              </Form.Item>
              <Upload
                action={`${import.meta.env.VITE_API_BASE_URL ?? 'http://localhost:8081'}/common/upload/image`}
                headers={{ Authorization: `Bearer ${token}` }}
                showUploadList={false}
                accept="image/*"
                onChange={handleImageUpload}
              >
                <Button icon={<UploadOutlined />}>上传营业执照</Button>
              </Upload>
            </Space>
          </Form.Item>

          <Form.Item name="channelName" label="渠道名称" rules={[{ required: true, message: '请输入渠道名称' }]}>
            <Input placeholder="请输入渠道名称" />
          </Form.Item>

          <Form.Item name="channelType" label="渠道类型" rules={[{ required: true, message: '请选择渠道类型' }]}>
            <Select placeholder="请选择渠道类型">
              {Object.entries(CHANNEL_TYPE_MAP).map(([value, label]) => (
                <Select.Option key={value} value={Number(value)}>
                  {label}
                </Select.Option>
              ))}
            </Select>
          </Form.Item>

          <Form.Item name="isEnable" label="渠道状态">
            <Select placeholder="请选择渠道状态">
              <Select.Option value={0}>正常</Select.Option>
              <Select.Option value={1}>禁用</Select.Option>
            </Select>
          </Form.Item>

          <Form.Item name="bank" label="开户行">
            <Input placeholder="请输入开户行" />
          </Form.Item>

          <Form.Item name="bankAccount" label="银行账号">
            <Input placeholder="请输入银行账号" />
          </Form.Item>

          <Form.Item name="bankName" label="开户名">
            <Input placeholder="请输入开户名" />
          </Form.Item>

          {!editingChannel && (
            <>
              <Form.Item name="accountName" label="账号名" rules={[{ required: true, message: '请输入账号名' }]}>
                <Input placeholder="请输入账号名" />
              </Form.Item>

              <Form.Item name="account" label="登录账户" rules={[{ required: true, message: '请输入登录账户' }]}>
                <Input placeholder="请输入登录账户" />
              </Form.Item>

              <Form.Item name="password" label="登录密码" rules={[{ required: true, message: '请输入登录密码' }]}>
                <Input.Password placeholder="请输入登录密码" />
              </Form.Item>
            </>
          )}

          <Form.Item noStyle shouldUpdate={(prevValues, currentValues) => prevValues.channelType !== currentValues.channelType}>
            {({ getFieldValue }) => {
              const channelType = getFieldValue('channelType');
              return channelType === 2 ? (
                <>
                  <Form.Item name="uri" label="URI">
                    <Input placeholder="请输入URI" />
                  </Form.Item>

                  <Form.Item name="macroParams" label="宏参数">
                    <Input placeholder="请输入宏参数" />
                  </Form.Item>

                  <Form.Item name="ekey" label="密钥">
                    <Input placeholder="请输入密钥" />
                  </Form.Item>
                </>
              ) : null;
            }}
          </Form.Item>

          <Form.Item>
            <Space>
              <Button
                type="primary"
                htmlType="submit"
                loading={createMutation.isPending || updateMutation.isPending}
              >
                提交
              </Button>
              <Button
                onClick={() => {
                  setIsModalOpen(false);
                  setEditingChannel(null);
                  modalForm.resetFields();
                }}
              >
                取消
              </Button>
            </Space>
          </Form.Item>
        </Form>
      </Modal>
    </Card>
  );
};

