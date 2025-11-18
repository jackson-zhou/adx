import { BrowserRouter, Route, Routes } from 'react-router-dom';

import { AppLayout } from '@/components/layout/AppLayout';
import { RequireAuth } from '@/components/layout/RequireAuth';
import { CampaignListPage } from '@/pages/campaigns/CampaignListPage';
import { DashboardPage } from '@/pages/dashboard/DashboardPage';
import { LoginPage } from '@/pages/login/LoginPage';
import { SlotListPage } from '@/pages/slots/SlotListPage';
import { CreativeListPage } from '@/pages/creatives/CreativeListPage';
import { DspListPage } from '@/pages/dsps/DspListPage';
import { UserListPage } from '@/pages/users/UserListPage';
import { ChannelReportPage } from '@/pages/reports/ChannelReportPage';
import { SummaryReportPage } from '@/pages/reports/SummaryReportPage';

const App = () => (
  <BrowserRouter>
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route element={<RequireAuth />}>
        <Route element={<AppLayout />}>
          <Route index element={<DashboardPage />} />
          <Route path="/campaigns" element={<CampaignListPage />} />
                  <Route path="/slots" element={<SlotListPage />} />
                  <Route path="/creatives" element={<CreativeListPage />} />
                  <Route path="/dsps" element={<DspListPage />} />
                  <Route path="/users" element={<UserListPage />} />
                  <Route path="/reports/channel" element={<ChannelReportPage />} />
                  <Route path="/reports/summary" element={<SummaryReportPage />} />
        </Route>
      </Route>
    </Routes>
  </BrowserRouter>
);

export default App;

