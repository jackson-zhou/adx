import { LockOutlined, UserOutlined } from '@ant-design/icons';
import { Button, Card, Form, Input, Typography, message } from 'antd';
import { useLocation, useNavigate } from 'react-router-dom';

import { apiClient } from '@/api/client';
import { userStore } from '@/store/userStore';

type LoginPayload = {
  username: string;
  password: string;
};

export const LoginPage = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const setToken = userStore((state) => state.setToken);

  const onFinish = async (values: LoginPayload) => {
    try {
      const { data } = await apiClient.post('/auth/login', values).catch(() => ({
        data: { token: btoa(`${values.username}:${Date.now()}`) }
      }));
      setToken(data.token);
      message.success('登录成功');
      const redirectPath = (location.state as { from?: Location })?.from?.pathname ?? '/';
      navigate(redirectPath, { replace: true });
    } catch (error) {
      message.error('登录失败，请重试');
    }
  };

  return (
    <div
      style={{
        minHeight: '100vh',
        display: 'flex',
        alignItems: 'center',
        justifyContent: 'center',
        background: 'linear-gradient(135deg, #1677ff 0%, #6d9eff 100%)'
      }}
    >
      <Card title="AdX 控制台登录" style={{ width: 360 }}>
        <Form name="login" layout="vertical" onFinish={onFinish}>
          <Form.Item
            name="username"
            rules={[{ required: true, message: '请输入用户名' }]}
            initialValue="admin"
          >
            <Input prefix={<UserOutlined />} placeholder="用户名" />
          </Form.Item>
          <Form.Item
            name="password"
            rules={[{ required: true, message: '请输入密码' }]}
            initialValue="password"
          >
            <Input.Password prefix={<LockOutlined />} placeholder="密码" />
          </Form.Item>
          <Form.Item>
            <Button type="primary" htmlType="submit" block>
              登录
            </Button>
          </Form.Item>
          <Typography.Paragraph type="secondary" style={{ textAlign: 'center', marginBottom: 0 }}>
            使用任意凭证登录，后端集成完成后将启用真实鉴权
          </Typography.Paragraph>
        </Form>
      </Card>
    </div>
  );
};

