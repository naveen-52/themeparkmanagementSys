import React, { useState, useEffect } from 'react';
import api from '../api';

const ISSUE_TYPES = ['MECHANICAL', 'ELECTRICAL', 'SAFETY', 'ROUTINE'];

function StatusBadge({ status }) {
  const map = { REPORTED: 'badge-red', IN_PROGRESS: 'badge-yellow', RESOLVED: 'badge-green' };
  return <span className={`badge ${map[status] || 'badge-gray'}`}>{status}</span>;
}

export default function Maintenance() {
  const [logs, setLogs] = useState([]);
  const [rides, setRides] = useState([]);
  const [form, setForm] = useState({ rideId: '', issueType: 'MECHANICAL', description: '' });
  const [message, setMessage] = useState(null);
  const [loading, setLoading] = useState(false);
  const [logsLoading, setLogsLoading] = useState(true);

  useEffect(() => {
    fetchLogs();
    api.get('/api/rides').then(r => setRides(r.data)).catch(() => {});
  }, []);

  const fetchLogs = async () => {
    setLogsLoading(true);
    try {
      const res = await api.get('/api/maintenance');
      setLogs(res.data);
    } catch (err) {
      setMessage({ type: 'error', text: 'Failed to load logs.' });
    } finally { setLogsLoading(false); }
  };

  const handleReport = async (e) => {
    e.preventDefault();
    setMessage(null); setLoading(true);
    try {
      await api.post('/api/maintenance/report', { ...form, rideId: Number(form.rideId) });
      setMessage({ type: 'success', text: '⚠️ Issue reported. Ride safely halted.' });
      setForm({ rideId: '', issueType: 'MECHANICAL', description: '' });
      fetchLogs();
    } catch (err) {
      setMessage({ type: 'error', text: err.response?.data?.error || 'Failed to report issue.' });
    } finally { setLoading(false); }
  };

  const handleStatusUpdate = async (id, status) => {
    try {
      await api.patch(`/api/maintenance/${id}/status`, { status });
      setMessage({ type: 'success', text: `✔ Log updated to ${status}.` });
      fetchLogs();
    } catch (err) {
      setMessage({ type: 'error', text: 'Update failed.' });
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1>🛠️ Maintenance & Engineering</h1>
        <p>Log safety concerns, schedule routine checks, and track repair status.</p>
      </div>

      {message && (
        <div className={`alert alert-${message.type === 'success' ? 'success' : 'error'}`}>
          {message.text}
        </div>
      )}

      <div className="two-col" style={{ marginBottom: '24px' }}>
        <div className="card">
          <div className="card-title">Log an Issue</div>
          <form onSubmit={handleReport}>
            <div className="form-group">
              <label>Affected Ride</label>
              <select required value={form.rideId} onChange={e => setForm({ ...form, rideId: e.target.value })}>
                <option value="">-- Select Ride --</option>
                {rides.map(r => <option key={r.id} value={r.id}>{r.name}</option>)}
              </select>
            </div>
            <div className="form-group">
              <label>Category</label>
              <select value={form.issueType} onChange={e => setForm({ ...form, issueType: e.target.value })}>
                {ISSUE_TYPES.map(t => <option key={t} value={t}>{t}</option>)}
              </select>
            </div>
            <div className="form-group">
              <label>Field Notes / Description</label>
              <textarea placeholder="Describe the anomaly in detail..." required
                value={form.description} onChange={e => setForm({ ...form, description: e.target.value })} />
            </div>
            <button type="submit" className="btn btn-danger btn-full" disabled={loading}>
              {loading ? 'Submitting...' : '🚨 Report Issue & Halt Ride'}
            </button>
          </form>
        </div>
      </div>

      <div className="card">
        <div className="card-title">Engineering Logbook</div>
        {logsLoading ? (
          <div className="loading"><div className="spinner"></div>Syncing logs...</div>
        ) : logs.length === 0 ? (
          <div className="empty-state">
            <span className="empty-icon">✨</span>
            <h3>No Active Issues</h3>
            <p>All rides are fully operational. Great job, team!</p>
          </div>
        ) : (
          <div className="table-wrap">
            <table className="data-table">
              <thead>
                <tr>
                  <th>Log #</th>
                  <th>Ride</th>
                  <th>Category</th>
                  <th>Description</th>
                  <th>Reported By</th>
                  <th>Status</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {logs.map(log => (
                  <tr key={log.id}>
                    <td>#{log.id}</td>
                    <td><div style={{ fontWeight: 600 }}>{log.ride?.name || `ID: ${log.ride?.id}`}</div></td>
                    <td><span className="badge badge-purple">{log.issueType}</span></td>
                    <td style={{ maxWidth: '200px', whiteSpace: 'nowrap', overflow: 'hidden', textOverflow: 'ellipsis' }}>{log.description}</td>
                    <td style={{ color: 'var(--text-muted)' }}>{log.reportedBy}</td>
                    <td><StatusBadge status={log.status} /></td>
                    <td>
                      {log.status !== 'RESOLVED' && (
                        <div style={{ display: 'flex', gap: '8px' }}>
                          {log.status === 'REPORTED' && (
                            <button className="btn btn-secondary btn-sm" onClick={() => handleStatusUpdate(log.id, 'IN_PROGRESS')}>Investigate</button>
                          )}
                          <button className="btn btn-success btn-sm" onClick={() => handleStatusUpdate(log.id, 'RESOLVED')}>Clear</button>
                        </div>
                      )}
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        )}
      </div>
    </div>
  );
}
