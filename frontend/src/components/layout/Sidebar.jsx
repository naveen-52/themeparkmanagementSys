import React from 'react';
import { NavLink } from 'react-router-dom';
import { getRoleFromToken } from '../../utils/authUtils';
import './layout.css';

const NAV = {
  VISITOR: [
    { to: '/dashboard',   icon: '🏠', label: 'Dashboard' },
    { to: '/buy-ticket',  icon: '🎟️', label: 'Buy Ticket' },
    { to: '/join-queue',  icon: '⏳', label: 'Join Queue' },
  ],
  STAFF: [
    { to: '/dashboard',       icon: '🏠', label: 'Dashboard' },
    { to: '/validate-ticket', icon: '🔐', label: 'Validate Ticket' },
    { to: '/board-ride',      icon: '🚀', label: 'Board Ride' },
    { to: '/maintenance',     icon: '🛠️', label: 'Maintenance' },
  ],
  ADMIN: [
    { to: '/dashboard',   icon: '🏠', label: 'Dashboard' },
    { to: '/users',       icon: '👥', label: 'Users' },
    { to: '/maintenance', icon: '🛠️', label: 'Maintenance' },
    { to: '/reports',     icon: '📊', label: 'Reports' },
  ],
};

export default function Sidebar() {
  const role = getRoleFromToken() || 'VISITOR';
  const links = NAV[role] || NAV.VISITOR;

  return (
    <aside className="sidebar">
      <div className="sidebar-logo-area">
        <span className={`role-badge role-${role}`}>{role}</span>
      </div>
      <div className="sidebar-section-label">Menu</div>
      <nav className="sidebar-nav">
        {links.map(link => (
          <NavLink key={link.to} to={link.to}
            className={({ isActive }) => `nav-link${isActive ? ' active' : ''}`}>
            <span className="nav-icon">{link.icon}</span>
            {link.label}
          </NavLink>
        ))}
      </nav>
    </aside>
  );
}
