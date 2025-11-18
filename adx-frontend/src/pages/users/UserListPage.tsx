import { useMutation, useQuery, useQueryClient } from '@tanstack/react-query';
import { Button, Card, Form, Input, message, Modal, Select, Table, Tag, Typography } from 'antd';
import { PlusOutlined, EditOutlined, LockOutlined } from '@ant-design/icons';
import { useState } from 'react';

import { apiClient } from '@/api/client';

type User = {
  accountId: number;
  username: string;
  nickname: string;
  email: string;
  phone: string;
  status: number;
  createTime: string;
};

type UserListResponse = {
  items: User[];
  total: number;
  page: number;
  pageSize: number;
};

export const UserListPage = () => {
  const [form] = Form.useForm();
  const [editingUser, setEditingUser] = useState<User | null>(null);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [isPasswordModalOpen, setIsPasswordModalOpen] = useState(false);
  const [passwordUserId, setPasswordUserId] = useState<number | null>(null);
  const [passwordForm] = Form.useForm();
  const queryClient = useQueryClient();

  const { data, isLoading } = useQuery<UserListResponse>({
    queryKey: ['users', form.getFieldsValue()],
    queryFn: async () => {
      const params = form.getFieldsValue();
      const { data } = await apiClient.get('/api/users', { params });
      return data;
    }
  });

  const createMutation = useMutation({
    mutationFn: async (user: Partial<User>) => {
      await apiClient.post('/api/users', user);
    },
    onSuccess: () => {
      message.success('创建成功');
      setIsModalOpen(false);
      setEditingUser(null);
      queryClient.invalidateQueries({ queryKey: ['users'] });
    }
  });

  const updateMutation = useMutation({
    mutationFn: async ({ id, user }: { id: number; user: Partial<User> }) => {
      await apiClient.put(`/api/users/${id}`, user);
    },
    onSuccess: () => {
      message.success('更新成功');
      setIsModalOpen(false);
      setEditingUser(null);
      queryClient.invalidateQueries({ queryKey: ['users'] });
    }
  });

  const updateStatusMutation = useMutation({
    mutationFn: async ({ id, status }: { id: number; status: number }) => {
      await apiClient.put(`/api/users/${id}/status`, null, { params: { status } });
    },
    onSuccess: () => {
      message.success('状态更新成功');
      queryClient.invalidateQueries({ queryKey: ['users'] });
    }
  });

  const updatePasswordMutation = useMutation({
    mutationFn: async ({ id, password }: { id: number; password: string }) => {
      await apiClient.put(`/api/users/${id}/password`, null, { params: { password } });
    },
    onSuccess: () => {
      message.success('密码更新成功');
      setIsPasswordModalOpen(false);
      setPasswordUserId(null);
      passwordForm.resetFields();
    }
  });

  const handleCreate = () => {
    setEditingUser(null);
    setIsModalOpen(true);
  };

  const handleEdit = (user: User) => {
    setEditingUser(user);
    setIsModalOpen(true);
  };

  const handleUpdateStatus = (id: number, status: number) => {
    updateStatusMutation.mutate({ id, status });
  };

  const handleUpdatePassword = (id: number) => {
    setPasswordUserId(id);
    setIsPasswordModalOpen(true);
  };

  const handleSubmit = (values: Partial<User>) => {
    if (editingUser) {
      updateMutation.mutate({ id: editingUser.accountId, user: values });
    } else {
      createMutation.mutate(values);
    }
  };

  const handlePasswordSubmit = (values: { password: string; confirmPassword: string }) => {
    if (values.password !== values.confirmPassword) {
      message.error('两次输入的密码不一致');
      return;
    }
    if (passwordUserId) {
      updatePasswordMutation.mutate({ id: passwordUserId, password: values.password });
    }
  };

  return (
    <Card>
      <div style={{ marginBottom: 16, display: 'flex', justifyContent: 'space-between' }}>
        <Typography.Title level={4}>用户管理</Typography.Title>
        <Button type="primary" icon={<PlusOutlined />} onClick={handleCreate}>
          新建用户
        </Button>
      </div>

      <Form form={form} layout="inline" style={{ marginBottom: 16 }}>
        <Form.Item name="username">
          <Input placeholder="用户名" allowClear />
        </Form.Item>
        <Form.Item name="status">
          <Select placeholder="状态" allowClear style={{ width: 120 }}>
            <Select.Option value={0}>正常</Select.Option>
            <Select.Option value={1}>禁用</Select.Option>
          </Select>
        </Form.Item>
        <Form.Item>
          <Button type="primary" onClick={() => queryClient.invalidateQueries({ queryKey: ['users'] })}>
            查询
          </Button>
        </Form.Item>
      </Form>

      <Table<User>
        loading={isLoading}
        dataSource={data?.items ?? []}
        rowKey="accountId"
        pagination={{
          current: data?.page,
          pageSize: data?.pageSize,
          total: data?.total,
          showSizeChanger: true,
          showTotal: (total) => `共 ${total} 条`
        }}
        columns={[
          { title: 'ID', dataIndex: 'accountId', width: 80 },
          { title: '用户名', dataIndex: 'username' },
          { title: '昵称', dataIndex: 'nickname' },
          { title: '邮箱', dataIndex: 'email' },
          { title: '手机', dataIndex: 'phone' },
          {
            title: '状态',
            dataIndex: 'status',
            width: 100,
            render: (status: number) => (
              <Tag color={status === 0 ? 'green' : 'red'}>{status === 0 ? '正常' : '禁用'}</Tag>
            )
          },
          {
            title: '操作',
            width: 200,
            fixed: 'right',
            render: (_: any, record: User) => (
              <>
                <Button type="link" icon={<EditOutlined />} onClick={() => handleEdit(record)}>
                  编辑
                </Button>
                <Button
                  type="link"
                  icon={<LockOutlined />}
                  onClick={() => handleUpdatePassword(record.accountId)}
                >
                  改密
                </Button>
                <Button
                  type="link"
                  onClick={() => handleUpdateStatus(record.accountId, record.status === 0 ? 1 : 0)}
                >
                  {record.status === 0 ? '禁用' : '启用'}
                </Button>
              </>
            )
          }
        ]}
      />

      <Modal
        title={editingUser ? '编辑用户' : '新建用户'}
        open={isModalOpen}
        onCancel={() => {
          setIsModalOpen(false);
          setEditingUser(null);
        }}
        footer={null}
        width={600}
      >
        <Form initialValues={editingUser ?? {}} onFinish={handleSubmit} layout="vertical">
          <Form.Item name="username" label="用户名" rules={[{ required: true }]}>
            <Input disabled={!!editingUser} />
          </Form.Item>
          {!editingUser && (
            <Form.Item name="password" label="密码" rules={[{ required: true }]}>
              <Input.Password />
            </Form.Item>
          )}
          <Form.Item name="nickname" label="昵称">
            <Input />
          </Form.Item>
          <Form.Item name="email" label="邮箱">
            <Input />
          </Form.Item>
          <Form.Item name="phone" label="手机">
            <Input />
          </Form.Item>
          <Form.Item name="status" label="状态">
            <Select>
              <Select.Option value={0}>正常</Select.Option>
              <Select.Option value={1}>禁用</Select.Option>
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

      <Modal
        title="修改密码"
        open={isPasswordModalOpen}
        onCancel={() => {
          setIsPasswordModalOpen(false);
          setPasswordUserId(null);
          passwordForm.resetFields();
        }}
        footer={null}
        width={400}
      >
        <Form form={passwordForm} onFinish={handlePasswordSubmit} layout="vertical">
          <Form.Item name="password" label="新密码" rules={[{ required: true, min: 6 }]}>
            <Input.Password />
          </Form.Item>
          <Form.Item
            name="confirmPassword"
            label="确认密码"
            rules={[
              { required: true },
              ({ getFieldValue }) => ({
                validator(_, value) {
                  if (!value || getFieldValue('password') === value) {
                    return Promise.resolve();
                  }
                  return Promise.reject(new Error('两次输入的密码不一致'));
                }
              })
            ]}
          >
            <Input.Password />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" loading={updatePasswordMutation.isPending}>
              提交
            </Button>
            <Button style={{ marginLeft: 8 }} onClick={() => setIsPasswordModalOpen(false)}>
              取消
            </Button>
          </Form.Item>
        </Form>
      </Modal>
    </Card>
  );
};

