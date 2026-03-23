import React, { useState, useEffect } from 'react';
import { AnimatePresence, motion } from 'framer-motion';
import { apiClient } from '../api/apiClient';
import { Plus, Edit2, Trash2, X, Check, Search } from 'lucide-react';

const GRADE_OPTIONS = ['Grade 1','Grade 2','Grade 3','Grade 4','Grade 5','Grade 6','Grade 7'];

const EMPTY_FORM = { cemisNumber: '', firstName: '', lastName: '', grade: '', email: '' };

const ScholarManagement = () => {
  const [scholars, setScholars]   = useState([]);
  const [loading, setLoading]     = useState(true);
  const [error, setError]         = useState('');
  const [success, setSuccess]     = useState('');
  const [search, setSearch]       = useState('');
  const [isModalOpen, setModal]   = useState(false);
  const [editingScholar, setEditing] = useState(null);
  const [formData, setFormData]   = useState(EMPTY_FORM);
  const [formError, setFormError] = useState('');
  const [submitting, setSubmitting] = useState(false);

  useEffect(() => { fetchScholars(); }, []);

  const fetchScholars = async () => {
    setLoading(true);
    try {
      const res = await apiClient('/api/scholars/all');
      if (res.ok) setScholars(await res.json());
      else setError('Failed to fetch scholars.');
    } catch {
      setError('An error occurred while fetching data.');
    } finally {
      setLoading(false);
    }
  };

  const openModal = (scholar = null) => {
    setEditing(scholar);
    setFormData(scholar ? { ...scholar } : EMPTY_FORM);
    setFormError('');
    setModal(true);
  };
  const closeModal = () => { setModal(false); setEditing(null); setFormError(''); };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSubmitting(true); setFormError('');
    const url    = editingScholar ? `/api/scholars/update/${editingScholar.cemisNumber}` : '/api/scholars/create';
    const method = editingScholar ? 'PUT' : 'POST';
    try {
      const res = await apiClient(url, {
        method,
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify(formData),
      });
      if (res.ok) {
        closeModal();
        await fetchScholars();
        setSuccess(editingScholar ? 'Scholar updated successfully.' : 'Scholar added successfully.');
        setTimeout(() => setSuccess(''), 5000);
      } else {
        const data = await res.json().catch(() => ({}));
        setFormError(data.message || 'Operation failed. Please try again.');
      }
    } catch {
      setFormError('Network error. Please try again.');
    } finally {
      setSubmitting(false);
    }
  };

  const handleDelete = async (cemisNumber, name) => {
    if (!window.confirm(`Remove ${name} from the system? This cannot be undone.`)) return;
    try {
      const res = await apiClient(`/api/scholars/delete/${cemisNumber}`, { method: 'DELETE' });
      if (res.ok) {
        await fetchScholars();
        setSuccess('Scholar removed successfully.');
        setTimeout(() => setSuccess(''), 5000);
      } else {
        setError('Failed to delete scholar.');
      }
    } catch {
      setError('Network error. Please try again.');
    }
  };

  const filtered = scholars.filter(s =>
    !search || `${s.firstName} ${s.lastName} ${s.cemisNumber} ${s.grade}`.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="page-container">
      {/* ── Header ── */}
      <motion.div
        initial={{ opacity: 0, y: 12 }}
        animate={{ opacity: 1, y: 0 }}
        style={{
          display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start',
          marginBottom: 'var(--sp-6)', flexWrap: 'wrap', gap: 'var(--sp-4)',
        }}
      >
        <div>
          <h1 style={{ marginBottom: 'var(--sp-2)' }}>Scholar Management</h1>
          <p style={{ color: 'var(--text-muted)', fontSize: '0.875rem' }}>
            {scholars.length} scholars enrolled · Admin view
          </p>
        </div>
        <button className="btn btn-primary" onClick={() => openModal()} style={{ gap: 'var(--sp-2)' }}>
          <Plus size={16} aria-hidden="true" /> Add Scholar
        </button>
      </motion.div>

      {/* ── Notifications ── */}
      <AnimatePresence>
        {success && (
          <motion.div role="status" initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }} className="alert alert-success" style={{ marginBottom: 'var(--sp-4)' }}>
            <Check size={16} aria-hidden="true" /> {success}
          </motion.div>
        )}
        {error && (
          <motion.div role="alert" initial={{ opacity: 0, height: 0 }} animate={{ opacity: 1, height: 'auto' }}
            exit={{ opacity: 0, height: 0 }} className="alert alert-error" style={{ marginBottom: 'var(--sp-4)' }}>
            {error}
          </motion.div>
        )}
      </AnimatePresence>

      {/* ── Search ── */}
      <div style={{ position: 'relative', marginBottom: 'var(--sp-4)', maxWidth: 380 }}>
        <Search size={16} aria-hidden="true" style={{
          position: 'absolute', left: '0.75rem', top: '50%',
          transform: 'translateY(-50%)', color: 'var(--text-muted)',
        }} />
        <input
          type="search"
          aria-label="Search scholars"
          placeholder="Search by name, CEMIS, or grade…"
          className="input-field"
          style={{ paddingLeft: '2.25rem' }}
          value={search}
          onChange={e => setSearch(e.target.value)}
        />
      </div>

      {/* ── Table ── */}
      <motion.div initial={{ opacity: 0, y: 12 }} animate={{ opacity: 1, y: 0 }} className="card" style={{ padding: 0, overflow: 'hidden' }}>
        {loading ? (
          <div style={{ padding: '4rem', textAlign: 'center', color: 'var(--text-muted)' }}>
            Loading scholars…
          </div>
        ) : (
          <div style={{ overflowX: 'auto' }}>
            <table className="data-table" aria-label="Scholar management table">
              <thead>
                <tr>
                  <th scope="col">CEMIS #</th>
                  <th scope="col">Scholar</th>
                  <th scope="col">Grade</th>
                  <th scope="col">Email</th>
                  <th scope="col" style={{ textAlign: 'center' }}>Actions</th>
                </tr>
              </thead>
              <tbody>
                {filtered.length > 0 ? filtered.map(s => (
                  <tr key={s.cemisNumber}>
                    <td>
                      <span className="mono" style={{ fontSize: '0.8rem', color: 'var(--accent)' }}>{s.cemisNumber}</span>
                    </td>
                    <td>
                      <div style={{ fontWeight: 600, color: 'var(--text-h)' }}>{s.firstName} {s.lastName}</div>
                    </td>
                    <td>
                      <span className="badge badge-orange">{s.grade}</span>
                    </td>
                    <td style={{ color: 'var(--text-muted)', fontSize: '0.875rem' }}>{s.email}</td>
                    <td style={{ textAlign: 'center' }}>
                      <div style={{ display: 'flex', gap: 'var(--sp-2)', justifyContent: 'center' }}>
                        <motion.button
                          whileHover={{ scale: 1.1 }} whileTap={{ scale: 0.95 }}
                          className="btn btn-ghost"
                          onClick={() => openModal(s)}
                          aria-label={`Edit ${s.firstName} ${s.lastName}`}
                          style={{ color: 'var(--ocean-blue)', padding: '0.4rem 0.6rem', minHeight: 36 }}
                        >
                          <Edit2 size={16} />
                        </motion.button>
                        <motion.button
                          whileHover={{ scale: 1.1 }} whileTap={{ scale: 0.95 }}
                          className="btn btn-ghost"
                          onClick={() => handleDelete(s.cemisNumber, `${s.firstName} ${s.lastName}`)}
                          aria-label={`Delete ${s.firstName} ${s.lastName}`}
                          style={{ color: 'var(--error)', padding: '0.4rem 0.6rem', minHeight: 36 }}
                        >
                          <Trash2 size={16} />
                        </motion.button>
                      </div>
                    </td>
                  </tr>
                )) : (
                  <tr>
                    <td colSpan={5} style={{ textAlign: 'center', padding: '4rem', color: 'var(--text-muted)' }}>
                      {search ? 'No scholars match your search.' : 'No scholars found.'}
                    </td>
                  </tr>
                )}
              </tbody>
            </table>
          </div>
        )}
      </motion.div>

      {/* ── Modal ── */}
      <AnimatePresence>
        {isModalOpen && (
          <div
            role="dialog"
            aria-modal="true"
            aria-labelledby="modal-title"
            style={{
              position: 'fixed', inset: 0,
              background: 'rgba(0,0,0,0.65)',
              backdropFilter: 'blur(8px)',
              display: 'flex', alignItems: 'center', justifyContent: 'center',
              zIndex: 1001, padding: 'var(--sp-4)',
            }}
            onClick={e => { if (e.target === e.currentTarget) closeModal(); }}
          >
            <motion.div
              initial={{ scale: 0.92, opacity: 0 }} animate={{ scale: 1, opacity: 1 }}
              exit={{ scale: 0.92, opacity: 0 }} transition={{ duration: 0.2 }}
              className="card"
              style={{ width: '100%', maxWidth: 500 }}
            >
              <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: 'var(--sp-5)' }}>
                <h2 id="modal-title" style={{ fontSize: '1.35rem' }}>
                  {editingScholar ? 'Edit Scholar' : 'Add Scholar'}
                </h2>
                <button className="btn btn-ghost" onClick={closeModal} aria-label="Close dialog"
                  style={{ padding: '0.4rem', minHeight: 'auto' }}>
                  <X size={20} />
                </button>
              </div>

              {formError && (
                <div className="alert alert-error" role="alert" style={{ marginBottom: 'var(--sp-4)' }}>
                  {formError}
                </div>
              )}

              <form onSubmit={handleSubmit}>
                <div style={{ display: 'flex', flexDirection: 'column', gap: 'var(--sp-4)' }}>
                  <div>
                    <label className="form-label" htmlFor="m-cemis">CEMIS Number</label>
                    <input id="m-cemis" className="input-field" name="cemisNumber"
                      value={formData.cemisNumber} onChange={e => setFormData(p => ({ ...p, cemisNumber: e.target.value }))}
                      required disabled={!!editingScholar} placeholder="e.g. CEMIS001"
                      aria-required="true" />
                  </div>
                  <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: 'var(--sp-3)' }}>
                    <div>
                      <label className="form-label" htmlFor="m-first">First Name</label>
                      <input id="m-first" className="input-field" name="firstName"
                        value={formData.firstName} onChange={e => setFormData(p => ({ ...p, firstName: e.target.value }))}
                        required placeholder="Given name" aria-required="true" />
                    </div>
                    <div>
                      <label className="form-label" htmlFor="m-last">Last Name</label>
                      <input id="m-last" className="input-field" name="lastName"
                        value={formData.lastName} onChange={e => setFormData(p => ({ ...p, lastName: e.target.value }))}
                        required placeholder="Surname" aria-required="true" />
                    </div>
                  </div>
                  <div>
                    <label className="form-label" htmlFor="m-grade">Grade</label>
                    <select id="m-grade" className="input-field" name="grade"
                      value={formData.grade} onChange={e => setFormData(p => ({ ...p, grade: e.target.value }))}
                      required aria-required="true">
                      <option value="">Select grade…</option>
                      {GRADE_OPTIONS.map(g => <option key={g} value={g}>{g}</option>)}
                    </select>
                  </div>
                  <div>
                    <label className="form-label" htmlFor="m-email">Email</label>
                    <input id="m-email" className="input-field" type="email" name="email"
                      value={formData.email} onChange={e => setFormData(p => ({ ...p, email: e.target.value }))}
                      required placeholder="student@school.edu.za" aria-required="true" />
                  </div>
                  <div style={{ display: 'flex', gap: 'var(--sp-3)', justifyContent: 'flex-end', marginTop: 'var(--sp-2)' }}>
                    <button type="button" className="btn btn-outline" onClick={closeModal}>Cancel</button>
                    <button type="submit" className="btn btn-primary" disabled={submitting} aria-busy={submitting}>
                      <Check size={15} aria-hidden="true" />
                      {submitting ? 'Saving…' : editingScholar ? 'Update' : 'Add Scholar'}
                    </button>
                  </div>
                </div>
              </form>
            </motion.div>
          </div>
        )}
      </AnimatePresence>
    </div>
  );
};

export default ScholarManagement;
