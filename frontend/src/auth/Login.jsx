import React, { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import { AnimatePresence, motion } from 'framer-motion';
import { ShieldCheck, LogIn } from 'lucide-react';
import { tokenStore } from './tokenStore';
import { useTheme } from '../context/ThemeContext';

function Login() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();
  const { theme: _theme } = useTheme(); // kept for potential future theme-aware styling

  const handleSubmit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      const response = await fetch('/auth/login', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ username, password }),
      });
      if (response.ok) {
        const data = await response.json();
        tokenStore.setAuth(data.token, data.refreshToken, data.username, data.role);
        navigate('/dashboard');
      } else {
        const errData = await response.json().catch(() => ({}));
        setError(errData.message || 'Invalid credentials. Please try again.');
      }
    } catch {
      setError('Connection error. Please check your network and try again.');
    } finally {
      setLoading(false);
    }
  };

  return (
    <div style={{
      minHeight: '100vh',
      display: 'flex',
      alignItems: 'center',
      justifyContent: 'center',
      padding: 'var(--sp-5)',
      background: 'var(--bg)',
      position: 'relative',
      overflow: 'hidden',
    }}>
      {/* Background gradient */}
      <div style={{
        position: 'absolute', top: 0, left: 0, right: 0, bottom: 0,
        background: 'radial-gradient(ellipse at center, color-mix(in srgb, var(--accent) 8%, transparent), transparent 65%)',
        pointerEvents: 'none',
      }} />

      <motion.div
        initial={{ opacity: 0, y: 24 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.5, ease: 'easeOut' }}
        style={{ width: '100%', maxWidth: 420, position: 'relative', zIndex: 1 }}
      >
        <div className="card" style={{ padding: 'clamp(2rem, 5vw, 2.75rem)' }}>
          {/* Icon header */}
          <div style={{ textAlign: 'center', marginBottom: 'var(--sp-6)' }}>
            <motion.div
              animate={{ rotate: [0, 8, -8, 0] }}
              transition={{ duration: 6, repeat: Infinity, ease: 'easeInOut' }}
              style={{
                width: 72, height: 72,
                borderRadius: '50%',
                background: 'var(--accent-bg)',
                border: '1.5px solid var(--accent-border)',
                display: 'flex', alignItems: 'center', justifyContent: 'center',
                margin: '0 auto var(--sp-4)',
                boxShadow: 'var(--neon-glow)',
              }}
            >
              <ShieldCheck size={34} style={{ color: 'var(--accent)' }} aria-hidden="true" />
            </motion.div>
            <h2 style={{ fontSize: '1.5rem', marginBottom: 'var(--sp-2)' }}>Secure Access</h2>
            <p style={{ fontSize: '0.82rem', color: 'var(--text-muted)' }}>
              Enter your credentials to continue
            </p>
          </div>

          <form onSubmit={handleSubmit} noValidate>
            <div style={{ display: 'flex', flexDirection: 'column', gap: 'var(--sp-4)' }}>
              {/* Username */}
              <div>
                <label className="form-label" htmlFor="login-username">Identity</label>
                <input
                  id="login-username"
                  type="text"
                  autoComplete="username"
                  className="input-field"
                  placeholder="Username"
                  value={username}
                  onChange={e => setUsername(e.target.value)}
                  required
                  aria-required="true"
                  aria-describedby={error ? 'login-error' : undefined}
                />
              </div>

              {/* Password */}
              <div>
                <label className="form-label" htmlFor="login-password">Passcode</label>
                <input
                  id="login-password"
                  type="password"
                  autoComplete="current-password"
                  className="input-field"
                  placeholder="••••••••"
                  value={password}
                  onChange={e => setPassword(e.target.value)}
                  required
                  aria-required="true"
                  aria-describedby={error ? 'login-error' : undefined}
                />
              </div>

              {/* Error */}
              <AnimatePresence>
                {error && (
                  <motion.div
                    id="login-error"
                    role="alert"
                    initial={{ opacity: 0, height: 0 }}
                    animate={{ opacity: 1, height: 'auto' }}
                    exit={{ opacity: 0, height: 0 }}
                    className="alert alert-error"
                  >
                    {error}
                  </motion.div>
                )}
              </AnimatePresence>

              {/* Submit */}
              <motion.button
                whileHover={{ scale: loading ? 1 : 1.02 }}
                whileTap={{ scale: loading ? 1 : 0.98 }}
                type="submit"
                className="btn btn-primary btn-lg"
                style={{ width: '100%', marginTop: 'var(--sp-2)' }}
                disabled={loading}
                aria-busy={loading}
              >
                <LogIn size={17} />
                {loading ? 'Authenticating…' : 'Initialize Session'}
              </motion.button>
            </div>
          </form>
        </div>

        {/* Demo credentials hint */}
        <p style={{ textAlign: 'center', marginTop: 'var(--sp-4)', fontSize: '0.75rem', color: 'var(--text-muted)' }}>
          Demo: <code style={{ fontFamily: 'var(--mono)', color: 'var(--accent)', fontSize: '0.8rem' }}>admin / admin123</code>
          {' or '}
          <code style={{ fontFamily: 'var(--mono)', color: 'var(--accent)', fontSize: '0.8rem' }}>teacher1 / teacher123</code>
        </p>
      </motion.div>
    </div>
  );
}

export default Login;
