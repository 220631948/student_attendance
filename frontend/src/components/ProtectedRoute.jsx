import React from 'react';
import { Navigate, useLocation } from 'react-router-dom';
import { tokenStore } from '../auth/tokenStore';

const ProtectedRoute = ({ children }) => {
  const location = useLocation();

  if (!tokenStore.isAuthenticated()) {
    return <Navigate to="/login" state={{ from: location }} replace />;
  }

  return children;
};

export default ProtectedRoute;
