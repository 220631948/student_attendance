import { tokenStore } from '../auth/tokenStore';

export const apiClient = async (endpoint, options = {}) => {
  const { headers, ...rest } = options;
  
  const authHeaders = {};
  const token = tokenStore.getAccessToken();
  if (token) {
    authHeaders['Authorization'] = `Bearer ${token}`;
  }

  let response = await fetch(endpoint, {
    ...rest,
    headers: {
      ...authHeaders,
      'Content-Type': 'application/json',
      ...headers,
    },
  });

  if (response.status === 401 && tokenStore.getRefreshToken()) {
    // Attempt refresh
    const refreshResponse = await fetch('/auth/refresh', {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify({ refreshToken: tokenStore.getRefreshToken() }),
    });

    if (refreshResponse.ok) {
      const { accessToken, refreshToken } = await refreshResponse.json();
      tokenStore.setTokens(accessToken, refreshToken);
      
      // Retry original request
      response = await fetch(endpoint, {
        ...rest,
        headers: {
          'Authorization': `Bearer ${accessToken}`,
          'Content-Type': 'application/json',
          ...headers,
        },
      });
    } else {
      tokenStore.clearTokens();
      window.dispatchEvent(new CustomEvent('unauthorized'));
    }
  }

  return response;
};
