import React, { useState, useEffect, useMemo } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { apiClient } from '../api/apiClient';
import {
  CheckCircle, XCircle, Clock, Save, Search,
  CheckSquare, AlertCircle, Loader2, TrendingUp
} from 'lucide-react';

const Dashboard = () => {
  const [scholars, setScholars]     = useState([]);
  const [attendances, setAttendances] = useState({});
  const [selectedGrade, setSelectedGrade] = useState('');
  const [searchTerm, setSearchTerm] = useState('');
  const [loading, setLoading]       = useState(true);
  const [saving, setSaving]         = useState(false);
  const [error, setError]           = useState('');
  const [success, setSuccess]       = useState('');

  useEffect(() => { fetchScholars(); }, []);

  const fetchScholars = async () => {
    setLoading(true);
    try {
      const res = await apiClient('/api/scholars/all');
      if (res.ok) setScholars(await res.json());
      else setError('Failed to fetch scholars.');
    } catch {
      setError('Connection error. Please try again later.');
    } finally {
      setLoading(false);
    }
  };

  const handleStatusChange = (cemis, status) =>
    setAttendances(prev => ({ ...prev, [cemis]: status }));

  const markAllAsPresent = () => {
    const updates = {};
    filteredScholars.forEach(s => { updates[s.cemisNumber] = 'PRESENT'; });
    setAttendances(prev => ({ ...prev, ...updates }));
  };

  const handleSave = async () => {
    setSaving(true); setError(''); setSuccess('');
    try {
      const today = new Date().toISOString().split('T')[0];
      const time  = new Date().toTimeString().split(' ')[0];
      const payload = Object.entries(attendances).map(([cemis, status]) => ({
        scholarCemisNumber: cemis, status, attendanceDate: today, time,
      }));
      const res = await apiClient('/api/attendances/batch-mark', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(payload),
      });
      if (res.ok) {
        setSuccess('Attendance records synced successfully!');
        setAttendances({});
        setTimeout(() => setSuccess(''), 5000);
      } else if (res.status === 403) {
        setError('Access denied: You can only mark attendance for your assigned grade.');
      } else {
        const data = await res.json().catch(() => ({}));
        setError(data.message || 'Failed to sync records. Check your connection or payload format.');
      }
    } catch {
      setError('A network error occurred while saving.');
    } finally {
      setSaving(false);
    }
  };

  const grades = useMemo(() => [...new Set(scholars.map(s => s.grade))].sort(), [scholars]);

  const filteredScholars = useMemo(() =>
    scholars.filter(s => {
      const matchGrade  = !selectedGrade || s.grade === selectedGrade;
      const matchSearch = !searchTerm ||
        `${s.firstName} ${s.lastName} ${s.cemisNumber}`.toLowerCase().includes(searchTerm.toLowerCase());
      return matchGrade && matchSearch;
    }), [scholars, selectedGrade, searchTerm]);

  const stats = useMemo(() => ({
    total:   filteredScholars.length,
    marked:  filteredScholars.filter(s => attendances[s.cemisNumber]).length,
    present: filteredScholars.filter(s => attendances[s.cemisNumber] === 'PRESENT').length,
    late:    filteredScholars.filter(s => attendances[s.cemisNumber] === 'LATE').length,
    absent:  filteredScholars.filter(s => attendances[s.cemisNumber] === 'ABSENT').length,
  }), [filteredScholars, attendances]);

  const today = new Date().toLocaleDateString('en-ZA', {
    weekday: 'long', year: 'numeric', month: 'long', day: 'numeric',
  });

  if (loading) {
    return (
      <div className="page-container" style={{ display: 'grid', placeItems: 'center', minHeight: '60vh' }}>
        <div style={{ textAlign: 'center' }}>
          <Loader2 className="animate-spin" size={42} style={{ color: 'var(--accent)', marginBottom: 'var(--sp-4)' }} />
          <p style={{ color: 'var(--text-muted)', fontSize: '0.85rem' }}>Loading scholars…</p>
        </div>
      </div>
    );
  }

  return (
    <div className="page-container">
      {/* ── Page Header ── */}
      <motion.div
        initial={{ opacity: 0, y: 12 }}
        animate={{ opacity: 1, y: 0 }}
        style={{
          display: 'flex', justifyContent: 'space-between',
          alignItems: 'flex-start', marginBottom: 'var(--sp-6)',
          flexWrap: 'wrap', gap: 'var(--sp-4)',
        }}
      >
        <div>
          <h1 style={{ marginBottom: 'var(--sp-2)' }}>Daily Attendance</h1>
          <p style={{ color: 'var(--text-muted)', fontSize: '0.875rem' }}>{today}</p>
        </div>

        {/* Stats chips */}
        <div style={{ display: 'flex', gap: 'var(--sp-3)', flexWrap: 'wrap' }}>
          {[
            { label: 'Marked', value: `${stats.marked}/${stats.total}`, color: 'var(--accent)' },
            { label: 'Present', value: stats.present, color: 'var(--success)' },
            { label: 'Late', value: stats.late, color: 'var(--warning)' },
            { label: 'Absent', value: stats.absent, color: 'var(--error)' },
          ].map(chip => (
            <div key={chip.label} className="card" style={{
              padding: '0.6rem 1.1rem', textAlign: 'center', minWidth: 72,
            }}>
              <div style={{ fontSize: '1.3rem', fontWeight: 700, color: chip.color, fontFamily: 'var(--heading)', lineHeight: 1 }}>
                {chip.value}
              </div>
              <div style={{ fontSize: '0.62rem', color: 'var(--text-muted)', textTransform: 'uppercase', letterSpacing: '0.08em', marginTop: 4 }}>
                {chip.label}
              </div>
            </div>
          ))}
        </div>
      </motion.div>

      {/* ── Control Bar ── */}
      <div className="glass" style={{
        padding: 'var(--sp-4)', marginBottom: 'var(--sp-4)',
        display: 'flex', gap: 'var(--sp-3)',
        alignItems: 'center', flexWrap: 'wrap',
        position: 'sticky', top: 'var(--nav-h)', zIndex: 50,
      }}>
        {/* Search */}
        <div style={{ flex: 1, minWidth: 200, position: 'relative' }}>
          <Search size={16} aria-hidden="true" style={{
            position: 'absolute', left: '0.75rem', top: '50%',
            transform: 'translateY(-50%)', color: 'var(--text-muted)',
          }} />
          <input
            type="search"
            aria-label="Search scholars"
            placeholder="Search scholars…"
            className="input-field"
            style={{ paddingLeft: '2.25rem' }}
            value={searchTerm}
            onChange={e => setSearchTerm(e.target.value)}
          />
        </div>

        {/* Grade filter */}
        <select
          aria-label="Filter by grade"
          className="input-field"
          style={{ maxWidth: 160 }}
          value={selectedGrade}
          onChange={e => setSelectedGrade(e.target.value)}
        >
          <option value="">All Grades</option>
          {grades.map(g => <option key={g} value={g}>{g}</option>)}
        </select>

        <button className="btn btn-outline" onClick={markAllAsPresent} aria-label="Mark all as present">
          <CheckSquare size={15} aria-hidden="true" /> All Present
        </button>

        <button
          className="btn btn-primary"
          onClick={handleSave}
          disabled={saving || Object.keys(attendances).length === 0}
          style={{ minWidth: 150 }}
          aria-busy={saving}
        >
          {saving ? <Loader2 size={15} className="animate-spin" aria-hidden="true" /> : <Save size={15} aria-hidden="true" />}
          {saving ? 'Saving…' : 'Sync Changes'}
        </button>
      </div>

      {/* ── Notifications ── */}
      <AnimatePresence>
        {success && (
          <motion.div role="status" aria-live="polite"
            initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }}
            className="alert alert-success" style={{ marginBottom: 'var(--sp-4)' }}
          >
            <CheckCircle size={18} aria-hidden="true" /> {success}
          </motion.div>
        )}
        {error && (
          <motion.div role="alert" aria-live="assertive"
            initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }}
            className="alert alert-error" style={{ marginBottom: 'var(--sp-4)' }}
          >
            <AlertCircle size={18} aria-hidden="true" /> {error}
          </motion.div>
        )}
      </AnimatePresence>

      {/* ── Attendance Table ── */}
      <div className="card" style={{ padding: 0, overflow: 'hidden' }}>
        <div style={{ overflowX: 'auto' }}>
          <table className="data-table" aria-label="Scholar attendance table">
            <thead>
              <tr>
                <th scope="col">Scholar</th>
                <th scope="col">Grade</th>
                <th scope="col" style={{ textAlign: 'center' }}>Status</th>
              </tr>
            </thead>
            <tbody>
              {filteredScholars.length > 0 ? filteredScholars.map(s => {
                const current = attendances[s.cemisNumber];
                return (
                  <tr key={s.cemisNumber}>
                    <td>
                      <div style={{ fontWeight: 600, color: 'var(--text-h)', lineHeight: 1.3 }}>
                        {s.firstName} {s.lastName}
                      </div>
                      <div style={{ fontSize: '0.72rem', color: 'var(--text-muted)', fontFamily: 'var(--mono)', marginTop: 2 }}>
                        {s.cemisNumber}
                      </div>
                    </td>
                    <td>
                      <span className="badge badge-purple">{s.grade}</span>
                    </td>
                    <td style={{ textAlign: 'center' }}>
                      <div style={{ display: 'flex', gap: 'var(--sp-2)', justifyContent: 'center' }}
                           role="group" aria-label={`Attendance for ${s.firstName} ${s.lastName}`}>
                        {[
                          { id: 'PRESENT', icon: CheckCircle, label: 'Present' },
                          { id: 'ABSENT',  icon: XCircle,     label: 'Absent'  },
                          { id: 'LATE',    icon: Clock,        label: 'Late'    },
                        ].map(st => (
                          <button
                            key={st.id}
                            onClick={() => handleStatusChange(s.cemisNumber, st.id)}
                            className={[
                              'status-btn',
                              current === st.id ? `active-${st.id.toLowerCase()}` : '',
                              current && current !== st.id ? 'dimmed' : '',
                            ].join(' ')}
                            aria-pressed={current === st.id}
                            aria-label={st.label}
                            title={st.label}
                          >
                            <st.icon size={14} aria-hidden="true" />
                            <span>{st.label}</span>
                          </button>
                        ))}
                      </div>
                    </td>
                  </tr>
                );
              }) : (
                <tr>
                  <td colSpan={3} style={{ textAlign: 'center', padding: '4rem', color: 'var(--text-muted)' }}>
                    No scholars found matching your criteria.
                  </td>
                </tr>
              )}
            </tbody>
          </table>
        </div>
      </div>

      <footer style={{ marginTop: 'var(--sp-8)', textAlign: 'center', fontSize: '0.75rem', color: 'var(--text-muted)' }}>
        Future Attendance System · Operational View · {scholars.length} scholars enrolled
      </footer>
    </div>
  );
};

export default Dashboard;
