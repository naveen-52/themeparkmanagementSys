import React, { useState, useEffect } from 'react';
import api from '../api';

const ROLES = ['VISITOR', 'STAFF', 'ADMIN'];

function RoleBadge({ role }) {
  const map = { ADMIN: 'badge-purple', STAFF: 'badge-blue', VISITOR: 'badge-green' };
  return <span className={`badge ${map[role] || 'badge-gray'}`}>{role}</span>;
}

export default function UserManagement() {
  const [users, setUsers] = useState([]);
  const [pendingRoles, setPendingRoles] = useState({});
  const [message, setMessage] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => { fetchUsers(); }, []);

  const fetchUsers = async () => {
    setLoading(true);
    try {
      const res = await api.get('/api/users');
      setUsers(res.data);
      const init = {};
      res.data.forEach(u => { init[u.id] = u.role; });
      setPendingRoles(init);
    } catch (err) {
      setMessage({ type: 'error', text: 'Failed to load users: ' + (err.response?.data?.error || err.message) });
    } finally { setLoading(false); }
  };

  const handleApply = async (id) => {
    try {
      await api.patch(`/api/users/${id}/role`, { role: pendingRoles[id] });
      setMessage({ type: 'success', text: `✔ Role updated successfully!` });
      fetchUsers();
    } catch (err) {
      setMessage({ type: 'error', text: 'Update failed: ' + (err.response?.data?.error || err.message) });
    }
  };

  return (
    <div>
      <div className="page-header">
        <h1>👥 Staff & Guest Roster</h1>
        <p>Administrative control over user access levels and roles.</p>
      </div>

      {message && (
        <div className={`alert alert-${message.type === 'success' ? 'success' : 'error'}`}>
          {message.text}
        </div>
      )}

      <div className="card">
        <div className="card-title">System Directory ({users.length})</div>
        {loading ? (
          <div className="loading"><div className="spinner"></div>Fetching records...</div>
        ) : (
          <div className="table-wrap">
            <table className="data-table">
              <thead>
                <tr>
                  <th>ID</th>
                  <th>Name</th>
                  <th>Email</th>
                  <th>Current Role</th>
                  <th>Reassign</th>
                  <th>Action</th>
                </tr>
              </thead>
              <tbody>
                {users.map(u => (
                  <tr key={u.id}>
                    <td>#{u.id}</td>
                    <td><div style={{ fontWeight: 600 }}>{u.name}</div></td>
                    <td style={{ color: 'var(--text-muted)' }}>{u.email}</td>
                    <td><RoleBadge role={u.role} /></td>
                    <td>
                      <select value={pendingRoles[u.id] || u.role}
                        onChange={e => setPendingRoles(p => ({ ...p, [u.id]: e.target.value }))}
                        style={{ padding: '6px 10px', borderRadius: '6px', border: '1px solid var(--border)', background: 'var(--bg-card)', color: 'var(--text)', outline: 'none' }}>
                        {ROLES.map(r => <option key={r} value={r}>{r}</option>)}
                      </select>
                    </td>
                    <td>
                      <button className="btn btn-primary btn-sm"
                        onClick={() => handleApply(u.id)}
                        disabled={pendingRoles[u.id] === u.role}>
                        Apply
                      </button>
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
