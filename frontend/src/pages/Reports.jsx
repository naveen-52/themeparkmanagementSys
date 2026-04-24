import React, { useState, useEffect } from 'react';
import api from '../api';
import {
  LineChart, Line, AreaChart, Area, BarChart, Bar, PieChart, Pie,
  XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer, Cell, Legend
} from 'recharts';

export default function Reports() {
  const [report, setReport] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');
  const [queueData, setQueueData] = useState([]);

  useEffect(() => {
    const fetchAnalytics = async () => {
      try {
        const summaryRes = await api.get('/api/reports/summary');
        setReport(summaryRes.data);

        // Fetch rides and their queues to get real-time ride usage & load
        const ridesRes = await api.get('/api/rides');
        const rides = ridesRes.data;

        const queuePromises = rides.map(r => api.get(`/api/queue/${r.id}`));
        const queueResponses = await Promise.all(queuePromises);

        const realQueueData = rides.map((ride, index) => {
          const queueItems = queueResponses[index].data;
          const waiting = queueItems.filter(q => q.status === 'WAITING').length;
          const boarded = queueItems.filter(q => q.status === 'BOARDED').length;
          return {
            name: ride.name,
            waiting,
            boarded,
            totalProcessed: waiting + boarded
          };
        });

        setQueueData(realQueueData);
      } catch (err) {
        setError('Failed to load telemetry: ' + (err.response?.data?.error || err.message));
      } finally {
        setLoading(false);
      }
    };

    fetchAnalytics();
  }, []);

  if (loading) return <div className="loading"><div className="spinner"></div>Compiling telemetry...</div>;
  if (error) return <div className="alert alert-error">❌ {error}</div>;

  // -- Derived Data for Charts --
  
  // 1. Ticket Breakdown (Real Data)
  const ticketData = report ? [
    { name: 'Active', value: report.tickets.active, color: '#4ade80' },
    { name: 'Consumed', value: report.tickets.used, color: '#a78bfa' }
  ] : [];

  // 2. Mock 7-day trend (derived from total, since backend lacks historical timestamps)
  const totalVis = report?.visitors?.total || 0;
  const dailyVisitors = Array.from({ length: 7 }).map((_, i) => {
    const day = new Date();
    day.setDate(day.getDate() - (6 - i));
    // Create a realistic-looking curve ending at our total
    const curve = Math.sin((i / 6) * Math.PI) * 10;
    const value = Math.max(0, Math.floor((totalVis / 7) * (1 + curve * 0.1)));
    return {
      name: day.toLocaleDateString('en-US', { weekday: 'short' }),
      visitors: value
    };
  });

  // 3. Mock peak hours curve (since backend lacks timestamps)
  const peakHours = [
    { time: '9 AM', load: 10 }, { time: '11 AM', load: 45 },
    { time: '1 PM', load: 85 }, { time: '3 PM', load: 95 },
    { time: '5 PM', load: 60 }, { time: '7 PM', load: 30 },
    { time: '9 PM', load: 15 }
  ];

  const COLORS = ['#7c3aed', '#ec4899', '#0d9488', '#f97316', '#3b82f6'];

  const CustomTooltip = ({ active, payload, label }) => {
    if (active && payload && payload.length) {
      return (
        <div style={{ background: 'rgba(15,10,30,0.9)', border: '1px solid rgba(124,58,237,0.3)', padding: '10px 14px', borderRadius: '8px', color: '#fff' }}>
          <p style={{ margin: 0, fontWeight: 700, marginBottom: '4px' }}>{label}</p>
          {payload.map((entry, index) => (
            <p key={index} style={{ color: entry.color, margin: 0, fontSize: '0.9rem' }}>
              {entry.name}: {entry.value}
            </p>
          ))}
        </div>
      );
    }
    return null;
  };

  return (
    <div>
      <div className="page-header">
        <h1>📊 Command Center</h1>
        <p>Live telemetry, queue distribution, and aggregate park statistics.</p>
      </div>

      {report && (
        <div style={{ display: 'flex', flexDirection: 'column', gap: '32px' }}>
          
          {/* Top Stat Cards */}
          <div className="stats-grid">
            <div className="stat-card purple">
              <div className="stat-label">Total Registered</div>
              <div className="stat-value">{report.visitors?.total}</div>
            </div>
            <div className="stat-card green">
              <div className="stat-label">Tickets Sold</div>
              <div className="stat-value">{report.tickets?.total}</div>
            </div>
            <div className="stat-card teal">
              <div className="stat-label">Queue Throughput</div>
              <div className="stat-value">{report.queue?.totalEntries}</div>
            </div>
            <div className="stat-card red">
              <div className="stat-label">Active Faults</div>
              <div className="stat-value">{report.maintenance?.openIssues}</div>
            </div>
          </div>

          {/* Charts Grid */}
          <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fit, minmax(450px, 1fr))', gap: '24px' }}>
            
            {/* 1. Real Queue Load Per Ride (Bar Chart) */}
            <div className="card" style={{ display: 'flex', flexDirection: 'column' }}>
              <div className="section-title">Queue Load & Boarding (Real-Time)</div>
              <div style={{ height: '300px', width: '100%', marginTop: '16px' }}>
                <ResponsiveContainer>
                  <BarChart data={queueData} margin={{ top: 5, right: 20, left: 0, bottom: 5 }}>
                    <CartesianGrid strokeDasharray="3 3" stroke="rgba(255,255,255,0.05)" vertical={false} />
                    <XAxis dataKey="name" stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} />
                    <YAxis stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} />
                    <Tooltip content={<CustomTooltip />} />
                    <Legend wrapperStyle={{ paddingTop: '10px' }} />
                    <Bar dataKey="waiting" name="Waiting in Line" stackId="a" fill="#eab308" radius={[0,0,4,4]} />
                    <Bar dataKey="boarded" name="Boarded" stackId="a" fill="#10b981" radius={[4,4,0,0]} />
                  </BarChart>
                </ResponsiveContainer>
              </div>
            </div>

            {/* 2. Ticket Status Breakdown (Donut Chart) */}
            <div className="card" style={{ display: 'flex', flexDirection: 'column' }}>
              <div className="section-title">Ticket Status Distribution</div>
              <div style={{ height: '300px', width: '100%', marginTop: '16px' }}>
                <ResponsiveContainer>
                  <PieChart>
                    <Pie
                      data={ticketData}
                      innerRadius={80}
                      outerRadius={110}
                      paddingAngle={5}
                      dataKey="value"
                      stroke="none"
                    >
                      {ticketData.map((entry, index) => (
                        <Cell key={`cell-${index}`} fill={entry.color} />
                      ))}
                    </Pie>
                    <Tooltip content={<CustomTooltip />} />
                    <Legend wrapperStyle={{ paddingTop: '10px' }} />
                  </PieChart>
                </ResponsiveContainer>
              </div>
            </div>

            {/* 3. Daily Visitor Trend (Simulated Time-Series) */}
            <div className="card" style={{ display: 'flex', flexDirection: 'column' }}>
              <div className="section-title">Daily Visitor Trend (Simulated)</div>
              <div style={{ height: '300px', width: '100%', marginTop: '16px' }}>
                <ResponsiveContainer>
                  <AreaChart data={dailyVisitors} margin={{ top: 5, right: 0, left: 0, bottom: 0 }}>
                    <defs>
                      <linearGradient id="colorVis" x1="0" y1="0" x2="0" y2="1">
                        <stop offset="5%" stopColor="#7c3aed" stopOpacity={0.6}/>
                        <stop offset="95%" stopColor="#7c3aed" stopOpacity={0}/>
                      </linearGradient>
                    </defs>
                    <CartesianGrid strokeDasharray="3 3" stroke="rgba(255,255,255,0.05)" vertical={false} />
                    <XAxis dataKey="name" stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} />
                    <YAxis stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} />
                    <Tooltip content={<CustomTooltip />} />
                    <Area type="monotone" dataKey="visitors" name="Visitors" stroke="#7c3aed" strokeWidth={3} fillOpacity={1} fill="url(#colorVis)" />
                  </AreaChart>
                </ResponsiveContainer>
              </div>
            </div>

            {/* 4. Peak Park Hours (Simulated Curve) */}
            <div className="card" style={{ display: 'flex', flexDirection: 'column' }}>
              <div className="section-title">Estimated Peak Hours</div>
              <div style={{ height: '300px', width: '100%', marginTop: '16px' }}>
                <ResponsiveContainer>
                  <LineChart data={peakHours} margin={{ top: 5, right: 20, left: 0, bottom: 5 }}>
                    <CartesianGrid strokeDasharray="3 3" stroke="rgba(255,255,255,0.05)" vertical={false} />
                    <XAxis dataKey="time" stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} />
                    <YAxis stroke="rgba(255,255,255,0.3)" tick={{fill: '#94a3b8', fontSize: 12}} hide />
                    <Tooltip content={<CustomTooltip />} />
                    <Line type="monotone" dataKey="load" name="Capacity Load %" stroke="#ec4899" strokeWidth={4} dot={{ r: 4, fill: '#ec4899' }} activeDot={{ r: 8 }} />
                  </LineChart>
                </ResponsiveContainer>
              </div>
            </div>

          </div>
        </div>
      )}
    </div>
  );
}
