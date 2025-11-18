import { AppstoreOutlined, FileImageOutlined, LaptopOutlined, LineChartOutlined, TeamOutlined, ApiOutlined, BarChartOutlined } from '@ant-design/icons';
import { Breadcrumb, Layout, Menu, Typography } from 'antd';
import { Link, Outlet, useLocation } from 'react-router-dom';
import { useMemo, useState } from 'react';

import { userStore } from '@/store/userStore';

const { Header, Content, Sider } = Layout;

const menuItems = [
  {
    key: '/',
    icon: <LineChartOutlined />,
    label: <Link to="/">仪表盘</Link>
  },
  {
    key: '/campaigns',
    icon: <LaptopOutlined />,
    label: <Link to="/campaigns">投放计划</Link>
  },
  {
    key: '/slots',
    icon: <AppstoreOutlined />,
    label: <Link to="/slots">广告位管理</Link>
  },
  {
    key: '/creatives',
    icon: <FileImageOutlined />,
    label: <Link to="/creatives">创意管理</Link>
  },
  {
    key: '/dsps',
    icon: <ApiOutlined />,
    label: <Link to="/dsps">DSP 管理</Link>
  },
  {
    key: '/users',
    icon: <TeamOutlined />,
    label: <Link to="/users">用户管理</Link>
  },
  {
    key: '/reports',
    icon: <BarChartOutlined />,
    label: '报表管理',
    children: [
      {
        key: '/reports/channel',
        label: <Link to="/reports/channel">渠道报表</Link>
      },
      {
        key: '/reports/summary',
        label: <Link to="/reports/summary">汇总报表</Link>
      }
    ]
  }
];

export const AppLayout = () => {
  const location = useLocation();
  const [collapsed, setCollapsed] = useState(false);
  const { clear } = userStore();

  const breadcrumbItems = useMemo(() => {
    const pathnames = location.pathname.split('/').filter(Boolean);
    if (pathnames.length === 0) {
      return [{ title: '仪表盘' }];
    }
    return pathnames.map((segment, index) => ({
      title: segment,
      href: `/${pathnames.slice(0, index + 1).join('/')}`
    }));
  }, [location.pathname]);

  return (
    <Layout style={{ minHeight: '100vh' }}>
      <Header
        style={{
          display: 'flex',
          alignItems: 'center',
          justifyContent: 'space-between',
          color: '#fff'
        }}
      >
        <Typography.Title level={4} style={{ color: '#fff', margin: 0 }}>
          AdX 控制台
        </Typography.Title>
        <Typography.Link style={{ color: '#fff' }} onClick={() => clear()}>
          退出登录
        </Typography.Link>
      </Header>
      <Layout>
        <Sider collapsible collapsed={collapsed} onCollapse={setCollapsed}>
          <Menu
            theme="dark"
            mode="inline"
            selectedKeys={[location.pathname]}
            items={menuItems}
          />
        </Sider>
        <Layout style={{ padding: '0 24px 24px' }}>
          <Breadcrumb style={{ margin: '16px 0' }} items={breadcrumbItems} />
          <Content
            style={{
              padding: 24,
              margin: 0,
              minHeight: 280,
              background: '#fff',
              borderRadius: 12
            }}
          >
            <Outlet />
          </Content>
        </Layout>
      </Layout>
    </Layout>
  );
};

