import React, { useState, useEffect } from 'react';
import api from '../api';

export default function BoardRide() {
  const [rideId, setRideId] = useState('');
  const [limit, setLimit] = useState(5);
  const [results, setResults] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const [rides, setRides] = useState([]);

  useEffect(() => {
    api.get('/api/rides').then(r => setRides(r.data)).catch(() => {});
  }, []);

  const handleBoard = async (e) => {
    e.preventDefault();
    setError(''); setResults(null); setLoading(true);
    try {
      const res = await api.post('/api/queue/board', { rideId: Number(rideId), limit: Number(limit) });
      setResults(res.data);
    } catch (err) {
      setError(err.response?.data?.error || err.response?.data?.message || 'Failed to board ride.');
    } finally { setLoading(false); }
  };

  return (
    <div>
      <div className="page-header">
        <h1>🚀 Ride Dispatch</h1>
        <p>Control panel to batch-process the virtual queue and board riders.</p>
      </div>

      <div className="two-col">
        <div className="card" style={{ alignSelf: 'flex-start' }}>
          <div className="card-title">Launch Configuration</div>
          {error && <div className="alert alert-error">❌ {error}</div>}
          <form onSubmit={handleBoard}>
            <div className="form-group">
              <label>Select Ride</label>
              <select required value={rideId} onChange={e => {
                  setRideId(e.target.value);
                  const r = rides.find(ride => ride.id == e.target.value);
                  if (r) setLimit(r.capacity);
                }} style={{ padding: '12px' }}>
                <option value="">-- Choose a ride to dispatch --</option>
                {rides.map(r => (
                  <option key={r.id} value={r.id}>{r.name} (Cap: {r.capacity})</option>
                ))}
              </select>
            </div>
            <div className="form-group">
              <label>Riders to Board (Batch Size)</label>
              <div style={{ display: 'flex', gap: '10px' }}>
                <input type="range" min="1" max="50" value={limit} onChange={e => setLimit(e.target.value)} style={{ flex: 1 }} />
                <input type="number" min="1" max="50" required value={limit} onChange={e => setLimit(e.target.value)} style={{ width: '80px', textAlign: 'center' }} />
              </div>
            </div>
            <button type="submit" className="btn btn-primary btn-full" disabled={loading || !rideId}>
              {loading ? 'Dispatching...' : '🚀 Launch Ride Session'}
            </button>
          </form>
        </div>

        <div className="card">
          <div className="card-title">Boarding Manifest</div>
          {results === null ? (
            <div className="empty-state">
              <span className="empty-icon">🛸</span>
              <h3>Awaiting Dispatch</h3>
              <p>Configure and launch a session to see who gets on.</p>
            </div>
          ) : results.length === 0 ? (
            <div className="alert alert-warning">Ghost town! No one is currently waiting for this ride.</div>
          ) : (
            <>
              <div className="alert alert-success">✅ Successfully boarded <strong>{results.length}</strong> riders!</div>
              <div className="table-wrap">
                <table className="data-table">
                  <thead>
                    <tr><th>Q-ID</th><th>Queue Pos</th><th>Status</th></tr>
                  </thead>
                  <tbody>
                    {results.map(r => (
                      <tr key={r.id}>
                        <td>#{r.id}</td>
                        <td>{r.position !== undefined ? r.position : '—'}</td>
                        <td><span className="badge badge-green">{r.status}</span></td>
                      </tr>
                    ))}
                  </tbody>
                </table>
              </div>
            </>
          )}
        </div>
      </div>
    </div>
  );
}
