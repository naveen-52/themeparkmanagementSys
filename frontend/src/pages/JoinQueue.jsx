import React, { useState, useEffect } from 'react';
import api from '../api';

export default function JoinQueue() {
  const [rideId, setRideId] = useState('');
  const [rides, setRides] = useState([]);
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    api.get('/api/rides').then(r => setRides(r.data)).catch(() => {});
  }, []);

  const handleJoin = async (e) => {
    e.preventDefault();
    setError(''); setResult(null); setLoading(true);
    try {
      const res = await api.post('/api/queue/join', { rideId: Number(rideId) });
      setResult(res.data);
    } catch (err) {
      setError(err.response?.data?.error || err.response?.data?.message || 'Failed to join queue. Ensure your ticket is validated.');
    } finally { setLoading(false); }
  };

  return (
    <div>
      <div className="page-header">
        <h1>🎢 Join the Action</h1>
        <p>Pick your next thrill. Choose an operational ride to join its virtual queue.</p>
      </div>

      <div className="two-col">
        <div style={{ display: 'flex', flexDirection: 'column', gap: '16px' }}>
          <div className="section-title">Available Rides</div>
          {rides.length === 0 ? (
            <div className="loading"><div className="spinner"></div>Loading park data...</div>
          ) : (
            rides.map(r => (
              <div 
                key={r.id} 
                className={`ride-card ${rideId == r.id ? 'selected' : ''}`}
                onClick={() => r.status === 'OPERATIONAL' && setRideId(String(r.id))}
                style={{ opacity: r.status === 'OPERATIONAL' ? 1 : 0.5 }}
              >
                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'flex-start' }}>
                  <div className="ride-name">{r.name}</div>
                  <span className={`badge ${r.status === 'OPERATIONAL' ? 'badge-green' : 'badge-red'}`}>
                    {r.status}
                  </span>
                </div>
                <div className="ride-meta">
                  <span>⏱️ {r.durationMinutes} min</span>
                  <span>👥 {r.capacity} / batch</span>
                  <span>📏 Min {r.minHeightCm}cm</span>
                </div>
                <p style={{ fontSize: '0.85rem', color: 'var(--text-muted)', marginTop: '10px' }}>
                  {r.description}
                </p>
              </div>
            ))
          )}
        </div>

        <div className="card form-container" style={{ alignSelf: 'flex-start', position: 'sticky', top: '24px', maxWidth: '100%' }}>
          <div className="card-title">Virtual Queue Entry</div>
          {error && <div className="alert alert-error">❌ {error}</div>}
          {result && (
            <div className="card-hero" style={{ marginBottom: '20px', textAlign: 'center' }}>
              <h2 style={{ color: 'white', marginBottom: '8px' }}>You're in line!</h2>
              <div style={{ fontSize: '3.5rem', fontWeight: 900, color: 'white', lineHeight: 1 }}>#{result.position}</div>
              <p style={{ color: 'rgba(255,255,255,0.8)', fontSize: '0.9rem', marginTop: '10px' }}>
                Keep an eye on your position. Get ready to ride!
              </p>
            </div>
          )}
          <form onSubmit={handleJoin}>
            <div className="form-group">
              <label>Selected Ride</label>
              <select required value={rideId} onChange={e => setRideId(e.target.value)} style={{ padding: '12px' }}>
                <option value="">-- Click a ride on the left --</option>
                {rides.filter(r => r.status === 'OPERATIONAL').map(r => (
                  <option key={r.id} value={r.id}>{r.name}</option>
                ))}
              </select>
            </div>
            <button type="submit" className="btn btn-primary btn-full" disabled={loading || !rideId}>
              {loading ? 'Entering Queue...' : '🚀 Enter Virtual Queue'}
            </button>
          </form>
        </div>
      </div>
    </div>
  );
}
