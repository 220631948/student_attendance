// Hydrate from sessionStorage on module load (survives page refresh, cleared on tab close)
const _session = (() => {
  try {
    return JSON.parse(sessionStorage.getItem('auth') || 'null');
  } catch { return null; }
})();

let accessToken  = _session?.accessToken  ?? null;
let refreshToken = _session?.refreshToken ?? null;
let username     = _session?.username     ?? null;
let role         = _session?.role         ?? null;

const _persist = () => {
  if (accessToken) {
    sessionStorage.setItem('auth', JSON.stringify({ accessToken, refreshToken, username, role }));
  } else {
    sessionStorage.removeItem('auth');
  }
};

export const tokenStore = {
  getAccessToken:  () => accessToken,
  getRefreshToken: () => refreshToken,
  getUsername:     () => username,
  getRole:         () => role,
  setAuth: (access, refresh, user, r) => {
    accessToken = access; refreshToken = refresh; username = user; role = r;
    _persist();
  },
  clearAuth: () => {
    accessToken = refreshToken = username = role = null;
    _persist();
  },
  isAuthenticated: () => !!accessToken,
};
