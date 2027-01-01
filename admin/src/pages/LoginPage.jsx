import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  Box, Paper, TextField, Button, Typography, Alert, CircularProgress,
} from '@mui/material';
import { useAuth } from '../auth/AuthContext.jsx';

export default function LoginPage() {
  const navigate = useNavigate();
  const { login } = useAuth();
  const [email, setEmail] = useState('admin@tapisserie.com');
  const [password, setPassword] = useState(import.meta.env.DEV ? 'admin123' : '');
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  const submit = async (e) => {
    e.preventDefault();
    setError('');
    setLoading(true);
    try {
      await login(email, password);
      navigate('/');
    } catch (err) {
      setError(err.response?.data?.message || err.message || 'Échec de la connexion');
    } finally {
      setLoading(false);
    }
  };

  return (
    <Box
      sx={{
        minHeight: '100vh', display: 'flex', alignItems: 'center',
        justifyContent: 'center', bgcolor: 'background.default',
      }}
    >
      <Paper sx={{ p: 4, width: 380 }} elevation={4}>
        <Typography variant="h5" align="center" gutterBottom>
          🧵 Tapisserie Admin
        </Typography>
        <Typography variant="body2" align="center" color="text.secondary" sx={{ mb: 3 }}>
          Connexion à l'espace administrateur
        </Typography>

        {error && <Alert severity="error" sx={{ mb: 2 }}>{error}</Alert>}

        <form onSubmit={submit}>
          <TextField
            label="Email" type="email" fullWidth margin="normal"
            value={email} onChange={(e) => setEmail(e.target.value)} required
          />
          <TextField
            label="Mot de passe" type="password" fullWidth margin="normal"
            value={password} onChange={(e) => setPassword(e.target.value)} required
          />
          <Button
            type="submit" variant="contained" fullWidth size="large"
            sx={{ mt: 2 }} disabled={loading}
          >
            {loading ? <CircularProgress size={24} /> : 'Se connecter'}
          </Button>
        </form>

        {import.meta.env.DEV && (
          <Typography variant="caption" display="block" align="center" sx={{ mt: 2 }} color="text.secondary">
            Démo : admin@tapisserie.com / admin123
          </Typography>
        )}
      </Paper>
    </Box>
  );
}
