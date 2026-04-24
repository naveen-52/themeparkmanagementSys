import React, { useState } from 'react';
import api from '../api';

export default function ValidateTicket() {
  const [ticketCode, setTicketCode] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleValidate = async (e) => {
    e.preventDefault();
    setError(''); setResult(null); setLoading(true);
    try {
      const res = await api.post('/api/tickets/use', { ticketCode: ticketCode.toUpperCase() });
      setResult(res.data);
      setTicketCode('');
    } catch (err) {
      setError(err.response?.data?.error || err.response?.data?.message || 'Validation failed. Invalid or already used.');
    } finally { setLoading(false); }
  };

  return (
    <div>
      <div className="page-header">
        <h1>🎫 Entry Control</h1>
        <p>Staff portal for scanning and validating visitor park passes.</p>
      </div>

      <div className="two-col">
        <div className="card">
          <div className="card-title">Scanner Input</div>
          {error && <div className="alert alert-error">❌ {error}</div>}
          <form onSubmit={handleValidate}>
            <div className="form-group">
              <label>Ticket Code</label>
              <input
                type="text"
                placeholder="TPB-XXXXX"
                required
                value={ticketCode}
                onChange={e => setTicketCode(e.target.value.toUpperCase())}
                style={{ fontFamily: 'monospace', fontSize: '1.5rem', letterSpacing: '4px', textAlign: 'center', padding: '16px' }}
              />
            </div>
            <button type="submit" className="btn btn-success btn-full" disabled={loading || !ticketCode.trim()}>
              {loading ? 'Verifying...' : '✅ Validate & Grant Entry'}
            </button>
          </form>
        </div>

        <div>
          {result ? (
            <div className="card-hero" style={{ background: 'var(--grad-success)' }}>
              <div style={{ textAlign: 'center' }}>
                <div style={{ fontSize: '4rem', marginBottom: '10px' }}>✅</div>
                <h2 style={{ color: 'white', marginBottom: '4px' }}>Entry Granted</h2>
                <p style={{ color: 'rgba(255,255,255,0.9)', fontSize: '0.9rem', marginBottom: '20px' }}>
                  Ticket consumed successfully.
                </p>
                <div style={{ background: 'rgba(0,0,0,0.2)', padding: '12px', borderRadius: '8px', fontFamily: 'monospace', fontSize: '1.5rem', letterSpacing: '2px', color: 'white' }}>
                  {result.ticketCode}
                </div>
                <button className="btn btn-secondary" style={{ marginTop: '24px', background: 'white', color: '#065f46', border: 'none' }} onClick={() => setResult(null)}>
                  Scan Next Guest
                </button>
              </div>
            </div>
          ) : (
            <div className="card empty-state" style={{ height: '100%', display: 'flex', flexDirection: 'column', justifyContent: 'center' }}>
              <div className="empty-icon">📱</div>
              <h3>Ready to Scan</h3>
              <p>Type or scan a barcode into the input field to verify a guest.</p>
            </div>
          )}
        </div>
      </div>
    </div>
  );
}
