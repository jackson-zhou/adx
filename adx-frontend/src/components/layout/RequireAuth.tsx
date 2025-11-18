import { Navigate, Outlet, useLocation } from 'react-router-dom';

import { userStore } from '@/store/userStore';

export const RequireAuth = () => {
  const token = userStore((state) => state.token);
  const location = useLocation();

  if (!token) {
    return <Navigate to="/login" replace state={{ from: location }} />;
  }

  return <Outlet />;
};

