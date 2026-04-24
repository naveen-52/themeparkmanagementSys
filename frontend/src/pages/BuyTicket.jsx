import React, { useState } from 'react';
import { Link } from 'react-router-dom';
import api from '../api';

function StatusBadge({ status }) {
  const map = {
    ACTIVE: 'badge-green', USED: 'badge-gray', EXPIRED: 'badge-red',
  };
  return <span className={`badge ${map[status] || 'badge-gray'}`}>{status}</span>;
}

export default function BuyTicket() {
  const [validDate, setValidDate] = useState('');
  const [result, setResult] = useState(null);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const handleBuy = async (e) => {
    e.preventDefault();
    setError(''); setResult(null); setLoading(true);
    try {
      const res = await api.post('/api/tickets/buy', { validDate });
      setResult(res.data);
    } catch (err) {
      setError(err.response?.data?.error || err.response?.data?.message || 'Failed to buy ticket.');
    } finally { setLoading(false); }
  };

  return (
    <div>
      <div className="page-header">
        <h1>🎟️ Get Your Park Pass</h1>
        <p>Book your entry ticket for a day of thrills and fun.</p>
      </div>

      <div className="two-col">
        <div className="card form-container" style={{ maxWidth: '100%' }}>
          <div className="card-title">Select Date</div>
          {error && <div className="alert alert-error">❌ {error}</div>}
          <form onSubmit={handleBuy}>
            <div className="form-group">
              <label>When will you visit?</label>
              <input type="date" required value={validDate}
                min={new Date().toISOString().split('T')[0]}
                onChange={e => setValidDate(e.target.value)} 
                style={{ fontSize: '1.1rem', padding: '14px' }}/>
            </div>
            <div className="alert alert-info">
              💡 <strong>Pro Tip:</strong> Buy tickets in advance to skip the entry queues! Valid for one full day.
            </div>
            <button type="submit" className="btn btn-primary btn-full" disabled={loading}>
              {loading ? 'Processing...' : '💳 Complete Purchase'}
            </button>
          </form>
        </div>

        {result && (
          <div className="ticket" style={{ alignSelf: 'flex-start' }}>
            <div style={{ textAlign: 'center', marginBottom: '20px' }}>
              <div style={{ fontSize: '3rem', marginBottom: '10px' }}>🎢</div>
              <h3 style={{ color: 'white', letterSpacing: '2px', textTransform: 'uppercase' }}>Magic Pass</h3>
            </div>
            
            <div style={{ background: 'rgba(0,0,0,0.3)', padding: '20px', borderRadius: '12px', textAlign: 'center' }}>
              <div className="ticket-meta">Your Unique Entry Code</div>
              <div className="ticket-code">{result.ticketCode}</div>
            </div>
            
            <div style={{ display: 'flex', justifyContent: 'space-between', marginTop: '24px', padding: '0 10px' }}>
              <div>
                <div className="ticket-meta">Valid Date</div>
                <div className="ticket-value">{result.validDate}</div>
              </div>
              <div style={{ textAlign: 'right' }}>
                <div className="ticket-meta">Status</div>
                <StatusBadge status={result.status} />
              </div>
            </div>
            
            <div style={{ marginTop: '30px', textAlign: 'center' }}>
               <Link to="/join-queue" className="btn btn-success" style={{ width: '100%', justifyContent: 'center' }}>
                Join a Ride Queue Now 🚀
              </Link>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}
