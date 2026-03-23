import React from 'react';
import { useNavigate } from 'react-router-dom';
import { motion } from 'framer-motion';
import { Calendar, LogIn, Zap, ShieldCheck, TrendingUp, Users, CheckCircle, Star } from 'lucide-react';

const STATS = [
  { value: '28', label: 'Scholars Enrolled' },
  { value: '7',  label: 'Grade Levels' },
  { value: '85%', label: 'Avg Attendance' },
  { value: '5',  label: 'Days of History' },
];

const FEATURES = [
  {
    icon: Zap,
    title: 'Lightning Fast',
    desc: 'Batch-mark entire classes in a single click — no more manual roll-call.',
    color: '#fbbf24',
  },
  {
    icon: ShieldCheck,
    title: 'Secure by Design',
    desc: 'JWT-powered authentication and role-based access keep your data safe.',
    color: '#c026d3',
  },
  {
    icon: TrendingUp,
    title: 'Real-time Insights',
    desc: 'Track attendance trends with live charts and grade-based filtering.',
    color: '#38bdf8',
  },
  {
    icon: Users,
    title: 'Role-based Views',
    desc: 'Admins manage everything; teachers see exactly what they need.',
    color: '#22c55e',
  },
];

const WelcomePage = () => {
  const navigate = useNavigate();

  return (
    <div style={{ minHeight: '100vh', background: 'var(--bg)', color: 'var(--text)' }}>

      {/* ── Top Header ── */}
      <header style={{
        position: 'fixed', top: 0, left: 0, right: 0, zIndex: 100,
        height: 'var(--nav-h)',
        display: 'flex', alignItems: 'center', justifyContent: 'space-between',
        padding: '0 var(--sp-6)',
        background: 'color-mix(in srgb, var(--bg) 80%, transparent)',
        backdropFilter: 'blur(20px)',
        borderBottom: '1px solid var(--border)',
      }}>
        <div style={{ display: 'flex', alignItems: 'center', gap: 'var(--sp-3)' }}>
          <div style={{
            width: 36, height: 36, borderRadius: 'var(--radius-sm)',
            background: 'var(--accent)', display: 'flex', alignItems: 'center', justifyContent: 'center',
            boxShadow: 'var(--neon-glow)',
          }}>
            <Calendar size={20} color="#fff" />
          </div>
          <span className="nav-brand">Future Attendance</span>
        </div>
        <button
          id="welcome-signin-btn"
          onClick={() => navigate('/login')}
          className="btn btn-outline"
          style={{ gap: '0.5rem' }}
          aria-label="Sign in to your account"
        >
          <LogIn size={15} />
          Sign In
        </button>
      </header>

      {/* ── Hero ── */}
      <section style={{
        minHeight: '100vh',
        display: 'flex', flexDirection: 'column',
        alignItems: 'center', justifyContent: 'center',
        textAlign: 'center',
        padding: 'calc(var(--nav-h) + 3rem) var(--sp-5) 5rem',
        position: 'relative', overflow: 'hidden',
      }}>
        {/* Background glow blobs */}
        <div style={{
          position: 'absolute', top: '20%', left: '50%', transform: 'translateX(-50%)',
          width: 'clamp(300px, 60vw, 700px)', height: 'clamp(300px, 60vw, 700px)',
          borderRadius: '50%',
          background: 'radial-gradient(circle, rgba(192,38,211,0.12) 0%, transparent 70%)',
          pointerEvents: 'none', zIndex: 0,
        }} />

        <motion.div
          initial={{ opacity: 0, y: 30 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.7, ease: 'easeOut' }}
          style={{ maxWidth: 800, position: 'relative', zIndex: 1 }}
        >
          {/* Pill badge */}
          <motion.div
            initial={{ opacity: 0, scale: 0.8 }}
            animate={{ opacity: 1, scale: 1 }}
            transition={{ delay: 0.1 }}
            style={{
              display: 'inline-flex', alignItems: 'center', gap: 'var(--sp-2)',
              padding: '0.35rem 1rem',
              background: 'var(--accent-bg)', border: '1px solid var(--accent-border)',
              borderRadius: '99px', marginBottom: 'var(--sp-5)',
              fontSize: '0.7rem', color: 'var(--accent)',
              fontFamily: 'var(--heading)', letterSpacing: '0.10em',
            }}
          >
            <Star size={12} style={{ fill: 'currentColor' }} />
            South African Primary Schools
          </motion.div>

          <h1 style={{
            fontSize: 'clamp(2.4rem, 7vw, 5rem)',
            lineHeight: 1.08,
            marginBottom: 'var(--sp-5)',
            letterSpacing: '-0.01em',
          }}>
            Attendance Tracking,{' '}
            <span style={{
              background: 'linear-gradient(135deg, var(--accent), var(--ocean-blue))',
              WebkitBackgroundClip: 'text', WebkitTextFillColor: 'transparent',
              backgroundClip: 'text',
            }}>
              Reimagined.
            </span>
          </h1>

          <p style={{
            fontSize: 'clamp(1rem, 2.5vw, 1.25rem)',
            color: 'var(--text)',
            maxWidth: 560, marginInline: 'auto',
            marginBottom: 'var(--sp-8)',
            lineHeight: 1.7,
          }}>
            A high-performance attendance system built for SA primary schools —
            fast, secure, and designed to save teachers time every single day.
          </p>

          {/* CTAs */}
          <div style={{ display: 'flex', gap: 'var(--sp-3)', justifyContent: 'center', flexWrap: 'wrap' }}>
            <motion.button
              id="get-started-btn"
              whileHover={{ scale: 1.04, boxShadow: 'var(--neon-glow)' }}
              whileTap={{ scale: 0.97 }}
              onClick={() => navigate('/login')}
              className="btn btn-primary btn-lg"
              aria-label="Get started — go to login"
            >
              <CheckCircle size={18} />
              GET STARTED NOW
            </motion.button>
            <motion.button
              whileHover={{ scale: 1.04 }}
              whileTap={{ scale: 0.97 }}
              onClick={() => navigate('/dashboard')}
              className="btn btn-outline btn-lg"
              aria-label="View live demo dashboard"
            >
              View Demo
            </motion.button>
          </div>
        </motion.div>
      </section>

      {/* ── Stats Bar ── */}
      <section style={{
        background: 'var(--bg-surface)',
        borderTop: '1px solid var(--border)', borderBottom: '1px solid var(--border)',
      }}>
        <div style={{
          maxWidth: 1100, marginInline: 'auto',
          display: 'grid',
          gridTemplateColumns: 'repeat(auto-fit, minmax(130px, 1fr))',
          padding: 'var(--sp-6) var(--sp-5)',
          gap: 'var(--sp-4)',
        }}>
          {STATS.map((stat, i) => (
            <motion.div
              key={i}
              initial={{ opacity: 0, y: 12 }}
              whileInView={{ opacity: 1, y: 0 }}
              viewport={{ once: true }}
              transition={{ delay: i * 0.08 }}
              style={{ textAlign: 'center', padding: 'var(--sp-4) var(--sp-3)' }}
            >
              <div style={{
                fontSize: 'clamp(1.8rem, 4vw, 2.8rem)',
                fontFamily: 'var(--heading)',
                fontWeight: 900,
                color: 'var(--accent)',
                lineHeight: 1,
                marginBottom: 'var(--sp-2)',
              }}>
                {stat.value}
              </div>
              <div style={{ fontSize: '0.78rem', color: 'var(--text-muted)', textTransform: 'uppercase', letterSpacing: '0.08em' }}>
                {stat.label}
              </div>
            </motion.div>
          ))}
        </div>
      </section>

      {/* ── Features Grid ── */}
      <section style={{ padding: 'var(--sp-10) var(--sp-5)' }}>
        <div style={{ maxWidth: 1100, marginInline: 'auto' }}>
          <motion.div
            initial={{ opacity: 0, y: 16 }}
            whileInView={{ opacity: 1, y: 0 }}
            viewport={{ once: true }}
            style={{ textAlign: 'center', marginBottom: 'var(--sp-8)' }}
          >
            <h2 style={{ marginBottom: 'var(--sp-3)' }}>Everything You Need</h2>
            <p style={{ color: 'var(--text-muted)', maxWidth: 480, marginInline: 'auto' }}>
              Designed from the ground up for busy educators who value their time.
            </p>
          </motion.div>

          <div style={{
            display: 'grid',
            gridTemplateColumns: 'repeat(auto-fit, minmax(240px, 1fr))',
            gap: 'var(--sp-4)',
          }}>
            {FEATURES.map((f, i) => (
              <motion.div
                key={i}
                initial={{ opacity: 0, y: 20 }}
                whileInView={{ opacity: 1, y: 0 }}
                viewport={{ once: true }}
                transition={{ delay: i * 0.1 }}
                whileHover={{ y: -4, boxShadow: 'var(--shadow-lg)' }}
                className="card"
                style={{ textAlign: 'left' }}
              >
                <div style={{
                  width: 44, height: 44, borderRadius: 'var(--radius-sm)',
                  background: `${f.color}18`,
                  border: `1px solid ${f.color}40`,
                  display: 'flex', alignItems: 'center', justifyContent: 'center',
                  marginBottom: 'var(--sp-4)',
                }}>
                  <f.icon size={22} style={{ color: f.color }} />
                </div>
                <h3 style={{ fontSize: '0.95rem', marginBottom: 'var(--sp-2)', color: 'var(--text-h)' }}>
                  {f.title}
                </h3>
                <p style={{ fontSize: '0.875rem', color: 'var(--text-muted)', lineHeight: 1.6 }}>
                  {f.desc}
                </p>
              </motion.div>
            ))}
          </div>
        </div>
      </section>

      {/* ── CTA Banner ── */}
      <section style={{ padding: '0 var(--sp-5) var(--sp-10)' }}>
        <motion.div
          initial={{ opacity: 0, y: 20 }}
          whileInView={{ opacity: 1, y: 0 }}
          viewport={{ once: true }}
          style={{
            maxWidth: 800, marginInline: 'auto',
            background: 'var(--accent-bg)',
            border: '1px solid var(--accent-border)',
            borderRadius: 'var(--radius-lg)',
            padding: 'clamp(2rem, 5vw, 3rem)',
            textAlign: 'center',
          }}
        >
          <h2 style={{ marginBottom: 'var(--sp-3)', fontSize: 'clamp(1.4rem, 3vw, 2rem)' }}>
            Ready to get started?
          </h2>
          <p style={{ color: 'var(--text-muted)', marginBottom: 'var(--sp-6)', maxWidth: 400, marginInline: 'auto' }}>
            Login with your credentials and start marking attendance in seconds.
          </p>
          <motion.button
            whileHover={{ scale: 1.05, boxShadow: 'var(--neon-glow)' }}
            whileTap={{ scale: 0.97 }}
            onClick={() => navigate('/login')}
            className="btn btn-primary btn-lg"
          >
            <LogIn size={18} />
            LOGIN NOW
          </motion.button>
        </motion.div>
      </section>

      {/* ── Footer ── */}
      <footer style={{
        borderTop: '1px solid var(--border)',
        padding: 'var(--sp-6) var(--sp-5)',
        textAlign: 'center',
        fontSize: '0.8rem',
        color: 'var(--text-muted)',
      }}>
        © 2026 Future School Systems · Cape Town, South Africa · Built for Educators
      </footer>
    </div>
  );
};

export default WelcomePage;
