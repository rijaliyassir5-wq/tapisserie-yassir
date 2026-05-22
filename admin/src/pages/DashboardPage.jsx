import { useEffect, useState } from 'react';
import { Grid, Paper, Typography, Box, CircularProgress } from '@mui/material';
import PeopleIcon from '@mui/icons-material/People';
import AssignmentIcon from '@mui/icons-material/Assignment';
import HourglassEmptyIcon from '@mui/icons-material/HourglassEmpty';
import CheckCircleIcon from '@mui/icons-material/CheckCircle';
import api from '../api/client.js';

function StatCard({ icon, label, value, color }) {
  return (
    <Paper sx={{ p: 3, display: 'flex', alignItems: 'center', gap: 2 }}>
      <Box sx={{ color, display: 'flex' }}>{icon}</Box>
      <Box>
        <Typography variant="h4">{value}</Typography>
        <Typography variant="body2" color="text.secondary">{label}</Typography>
      </Box>
    </Paper>
  );
}

export default function DashboardPage() {
  const [stats, setStats] = useState(null);

  useEffect(() => {
    Promise.all([api.get('/users'), api.get('/requests')]).then(([clients, requests]) => {
      const rs = requests.data;
      setStats({
        clients: clients.data.length,
        total: rs.length,
        pending: rs.filter((r) => r.status === 'PENDING').length,
        completed: rs.filter((r) => r.status === 'COMPLETED').length,
      });
    });
  }, []);

  if (!stats) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}><CircularProgress /></Box>;
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Tableau de bord</Typography>
      <Grid container spacing={3} sx={{ mt: 1 }}>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard icon={<PeopleIcon fontSize="large" />} label="Clients" value={stats.clients} color="#1976d2" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard icon={<AssignmentIcon fontSize="large" />} label="Demandes totales" value={stats.total} color="#6d4c41" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard icon={<HourglassEmptyIcon fontSize="large" />} label="En attente" value={stats.pending} color="#ed6c02" />
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <StatCard icon={<CheckCircleIcon fontSize="large" />} label="Terminées" value={stats.completed} color="#2e7d32" />
        </Grid>
      </Grid>
    </Box>
  );
}
