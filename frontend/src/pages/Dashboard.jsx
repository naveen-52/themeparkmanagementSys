import React, { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { getRoleFromToken } from '../utils/authUtils';
import api from '../api';

function QuickAction({ to, icon, title, desc, color }) {
  return (
    <Link to={to} style={{ textDecoration: 'none' }}>
      <div className="action-card" style={{ borderTop: `4px solid ${color}` }}>
        <div className="action-icon">{icon}</div>
        <h3>{title}</h3>
        <p>{desc}</p>
      </div>
    </Link>
  );
}

export default function Dashboard() {
  const role = getRoleFromToken() || 'VISITOR';
  const [report, setReport] = useState(null);

  useEffect(() => {
    if (role === 'ADMIN') {
      api.get('/api/reports/summary').then(r => setReport(r.data)).catch(() => {});
    }
  }, [role]);

  const visitorActions = [
    { to: '/buy-ticket', icon: '🎟️', title: 'Buy Ticket', desc: 'Get your entry pass for the park', color: 'var(--park-pink)' },
    { to: '/join-queue', icon: '🎢', title: 'Join Queue', desc: 'Secure your spot for the best rides', color: 'var(--park-purple)' },
  ];

  const staffActions = [
    { to: '/validate-ticket', icon: '🎫', title: 'Validate Ticket', desc: 'Scan visitor entry passes', color: 'var(--park-green)' },
    { to: '/board-ride', icon: '🚀', title: 'Board Ride', desc: 'Process queue and launch rides', color: 'var(--park-blue)' },
    { to: '/maintenance', icon: '🛠️', title: 'Maintenance', desc: 'Report or resolve ride issues', color: 'var(--park-orange)' },
  ];

  const adminActions = [
    { to: '/users', icon: '👥', title: 'Users', desc: 'Manage accounts & roles', color: 'var(--park-purple)' },
    { to: '/maintenance', icon: '🛠️', title: 'Maintenance', desc: 'Overview of ride issues', color: 'var(--park-orange)' },
    { to: '/reports', icon: '📊', title: 'Analytics', desc: 'Park statistics & metrics', color: 'var(--park-teal)' },
  ];

  const actions = role === 'ADMIN' ? adminActions : role === 'STAFF' ? staffActions : visitorActions;

  return (
    <div>
      <div className="page-header">
        <h1>Welcome to ThemePark Buddy! ✨</h1>
        <p>Ready for an adventure? You are logged in as <strong>{role}</strong>.</p>
      </div>

      {role === 'ADMIN' && report && (
        <div className="stats-grid" style={{ marginBottom: '40px' }}>
          <div className="stat-card purple">
            <span className="stat-icon">👥</span>
            <div className="stat-label">Total Visitors</div>
            <div className="stat-value">{report.visitors?.total}</div>
          </div>
          <div className="stat-card green">
             <span className="stat-icon">🎟️</span>
            <div className="stat-label">Active Tickets</div>
            <div className="stat-value">{report.tickets?.active}</div>
          </div>
          <div className="stat-card blue">
             <span className="stat-icon">🎢</span>
            <div className="stat-label">Rides Operational</div>
            <div className="stat-value">{report.rides?.operational}</div>
          </div>
          <div className="stat-card red">
             <span className="stat-icon">⚠️</span>
            <div className="stat-label">Open Issues</div>
            <div className="stat-value">{report.maintenance?.openIssues}</div>
          </div>
        </div>
      )}

      <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(250px, 1fr))', gap: '24px' }}>
        {actions.map(a => <QuickAction key={a.to} {...a} />)}
      </div>
    </div>
  );
}
