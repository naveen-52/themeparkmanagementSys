import React from 'react';
import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom';
import Layout from './components/layout/Layout';
import Login from './pages/Login';
import Register from './pages/Register';
import Dashboard from './pages/Dashboard';
import BuyTicket from './pages/BuyTicket';
import ValidateTicket from './pages/ValidateTicket';
import JoinQueue from './pages/JoinQueue';
import BoardRide from './pages/BoardRide';
import UserManagement from './pages/UserManagement';
import Maintenance from './pages/Maintenance';
import Reports from './pages/Reports';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Public */}
        <Route path="/" element={<Navigate to="/login" />} />
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register />} />

        {/* Protected – wrapped in shared Layout */}
        <Route element={<Layout />}>
          <Route path="/dashboard" element={<Dashboard />} />
          <Route path="/buy-ticket" element={<BuyTicket />} />
          <Route path="/validate-ticket" element={<ValidateTicket />} />
          <Route path="/join-queue" element={<JoinQueue />} />
          <Route path="/board-ride" element={<BoardRide />} />
          <Route path="/users" element={<UserManagement />} />
          <Route path="/maintenance" element={<Maintenance />} />
          <Route path="/reports" element={<Reports />} />
        </Route>
      </Routes>
    </BrowserRouter>
  );
}

export default App;
