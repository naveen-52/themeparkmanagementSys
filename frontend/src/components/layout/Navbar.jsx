import React from 'react';
import { useNavigate } from 'react-router-dom';
import { getRoleFromToken } from '../../utils/authUtils';
import './layout.css';

export default function Navbar() {
  const navigate = useNavigate();
  const role = getRoleFromToken() || 'GUEST';

  const handleLogout = () => {
    localStorage.removeItem('token');
    navigate('/login');
  };

  return (
    <nav className="navbar">
      <div className="navbar-brand">
        <span className="brand-icon">🎡</span>
        <h1>ThemePark Buddy</h1>
      </div>
      <div className="navbar-user">
        <div className="user-chip">
          <span className="role-dot" />
          {role}
        </div>
        <button className="logout-btn" onClick={handleLogout}>
          ⏏ Logout
        </button>
      </div>
    </nav>
  );
}
