import React, { useState } from 'react';
import { NavLink, useNavigate } from 'react-router-dom';
import { LogOut, User, Moon, Sun, Menu, X } from 'lucide-react';
import { AnimatePresence, motion } from 'framer-motion';
import { tokenStore } from '../auth/tokenStore';
import { useTheme } from '../context/ThemeContext';

const Navbar = () => {
  const navigate = useNavigate();
  const role = tokenStore.getRole();
  const username = tokenStore.getUsername();
  const { theme, toggleTheme } = useTheme();
  const [menuOpen, setMenuOpen] = useState(false);

  const handleLogout = () => {
    tokenStore.clearAuth();
    setMenuOpen(false);
    navigate('/login');
  };

  const navLinks = [
    { to: '/dashboard', label: 'Dashboard' },
    ...(role === 'ADMIN' ? [{ to: '/scholars', label: 'Scholars' }] : []),
  ];

  return (
    <nav className="navbar" role="navigation" aria-label="Main navigation">
      {/* Brand */}
      <NavLink to="/dashboard" className="nav-brand" aria-label="Future Attendance home">
        Future Attendance
      </NavLink>

      {/* Desktop links */}
      <div className="nav-links" id="main-nav-links" role="menubar">
        {navLinks.map(link => (
          <NavLink
            key={link.to}
            to={link.to}
            role="menuitem"
            className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}
            aria-current={({ isActive }) => isActive ? 'page' : undefined}
          >
            {link.label}
          </NavLink>
        ))}
      </div>

      {/* Right side controls */}
      <div style={{ display: 'flex', alignItems: 'center', gap: 'var(--sp-3)' }}>
        {/* User info — desktop */}
        {username && (
          <div style={{ display: 'flex', alignItems: 'center', gap: 'var(--sp-2)', fontSize: '0.8rem' }}
               className="hide-mobile">
            <User size={15} color="var(--accent)" aria-hidden="true" />
            <span style={{ color: 'var(--text)', fontWeight: 500 }}>{username}</span>
            <span className="badge badge-purple" aria-label={`Role: ${role}`}>{role}</span>
          </div>
        )}

        {/* Theme toggle */}
        <button
          className="theme-toggle"
          onClick={toggleTheme}
          aria-label={`Switch to ${theme === 'dark' ? 'light' : 'dark'} mode`}
          title={`Switch to ${theme === 'dark' ? 'light' : 'dark'} mode`}
        >
          {theme === 'dark' ? <Sun size={17} /> : <Moon size={17} />}
        </button>

        {/* Logout — desktop */}
        <motion.button
          whileHover={{ scale: 1.04 }}
          whileTap={{ scale: 0.95 }}
          onClick={handleLogout}
          className="btn btn-outline hide-mobile"
          style={{ padding: '0.4rem 0.9rem', fontSize: '0.65rem', minHeight: 36 }}
          aria-label="Log out"
        >
          <LogOut size={14} />
          Logout
        </motion.button>

        {/* Hamburger — mobile */}
        <button
          className="nav-hamburger"
          onClick={() => setMenuOpen(o => !o)}
          aria-expanded={menuOpen}
          aria-controls="mobile-nav-menu"
          aria-label={menuOpen ? 'Close menu' : 'Open menu'}
        >
          {menuOpen ? <X size={22} /> : <Menu size={22} />}
        </button>
      </div>

      {/* Mobile nav drawer */}
      <AnimatePresence>
        {menuOpen && (
          <motion.div
            id="mobile-nav-menu"
            role="menu"
            initial={{ opacity: 0, y: -8 }}
            animate={{ opacity: 1, y: 0 }}
            exit={{ opacity: 0, y: -8 }}
            transition={{ duration: 0.18 }}
            style={{
              position: 'fixed',
              top: 'var(--nav-h)', left: 0, right: 0,
              background: 'var(--bg-surface)',
              borderBottom: '1px solid var(--border)',
              padding: 'var(--sp-4)',
              display: 'flex', flexDirection: 'column', gap: 'var(--sp-3)',
              zIndex: 999,
              boxShadow: 'var(--shadow-lg)',
            }}
          >
            {/* User info */}
            {username && (
              <div style={{
                display: 'flex', alignItems: 'center', gap: 'var(--sp-2)',
                padding: 'var(--sp-3)',
                background: 'var(--accent-bg)', borderRadius: 'var(--radius-sm)',
                border: '1px solid var(--accent-border)',
              }}>
                <User size={16} color="var(--accent)" />
                <span style={{ fontWeight: 600, color: 'var(--text-h)' }}>{username}</span>
                <span className="badge badge-purple">{role}</span>
              </div>
            )}
            {navLinks.map(link => (
              <NavLink
                key={link.to}
                to={link.to}
                role="menuitem"
                className={({ isActive }) => isActive ? 'nav-link active' : 'nav-link'}
                onClick={() => setMenuOpen(false)}
                style={{ padding: 'var(--sp-3)', fontSize: '0.85rem' }}
              >
                {link.label}
              </NavLink>
            ))}
            <button
              className="btn btn-outline"
              onClick={handleLogout}
              style={{ justifyContent: 'center' }}
            >
              <LogOut size={15} />
              Logout
            </button>
          </motion.div>
        )}
      </AnimatePresence>
    </nav>
  );
};

export default Navbar;
