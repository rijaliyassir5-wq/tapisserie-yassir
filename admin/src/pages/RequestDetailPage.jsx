import { useEffect, useState, useCallback } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import {
  Box, Typography, Paper, Grid, Chip, Button, TextField, MenuItem,
  CircularProgress, Divider, Stack, Alert, List, ListItem, ListItemText,
} from '@mui/material';
import ArrowBackIcon from '@mui/icons-material/ArrowBack';
import ChatIcon from '@mui/icons-material/Chat';
import api from '../api/client.js';
import { REQUEST_STATUS, OFFER_STATUS, imageUrl } from '../utils/status.js';

export default function RequestDetailPage() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [request, setRequest] = useState(null);
  const [offers, setOffers] = useState([]);
  const [status, setStatus] = useState('');
  const [offer, setOffer] = useState({ price: '', description: '', deliveryDelay: '' });
  const [msg, setMsg] = useState('');

  const load = useCallback(async () => {
    const [r, o] = await Promise.all([
      api.get(`/requests/${id}`),
      api.get(`/offers?requestId=${id}`),
    ]);
    setRequest(r.data);
    setStatus(r.data.status);
    setOffers(o.data);
  }, [id]);

  useEffect(() => { load(); }, [load]);

  const saveStatus = async () => {
    await api.put(`/requests/${id}/status`, { status });
    setMsg('Statut mis à jour.');
    load();
  };

  const sendOffer = async (e) => {
    e.preventDefault();
    await api.post('/offers', {
      requestId: Number(id),
      price: Number(offer.price),
      description: offer.description,
      deliveryDelay: offer.deliveryDelay,
    });
    setOffer({ price: '', description: '', deliveryDelay: '' });
    setMsg('Offre envoyée au client.');
    load();
  };

  if (!request) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}><CircularProgress /></Box>;
  }

  const hasLocation = request.latitude != null && request.longitude != null;
  const mapSrc = hasLocation
    ? `https://www.google.com/maps?q=${request.latitude},${request.longitude}&z=15&output=embed`
    : null;

  return (
    <Box>
      <Button startIcon={<ArrowBackIcon />} onClick={() => navigate('/requests')} sx={{ mb: 2 }}>
        Retour
      </Button>
      <Typography variant="h4" gutterBottom>Demande #{request.id}</Typography>

      {msg && <Alert severity="success" sx={{ mb: 2 }} onClose={() => setMsg('')}>{msg}</Alert>}

      <Grid container spacing={3}>
        {/* Photo + dimensions */}
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>Pièce</Typography>
            {request.image ? (
              <Box
                component="img" src={imageUrl(request.image)} alt="pièce"
                sx={{ width: '100%', borderRadius: 2, maxHeight: 320, objectFit: 'cover' }}
              />
            ) : (
              <Alert severity="info">Aucune photo fournie.</Alert>
            )}
            <Stack spacing={1} sx={{ mt: 2 }}>
              <Typography sx={{ textTransform: 'capitalize' }}><b>Type :</b> {request.roomType}</Typography>
              <Typography><b>Largeur :</b> {request.width ?? '—'} m</Typography>
              <Typography><b>Longueur :</b> {request.length ?? '—'} m</Typography>
              <Typography><b>Hauteur :</b> {request.height ?? '—'} m</Typography>
            </Stack>
          </Paper>
        </Grid>

        {/* Client + localisation */}
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>Client</Typography>
            <Typography>{request.userFullname}</Typography>
            <Typography color="text.secondary">{request.userPhone || 'Téléphone non renseigné'}</Typography>
            <Button
              size="small" startIcon={<ChatIcon />} sx={{ mt: 1 }}
              onClick={() => navigate(`/chat?userId=${request.userId}`)}
            >
              Ouvrir la conversation
            </Button>

            <Divider sx={{ my: 2 }} />
            <Typography variant="h6" gutterBottom>Localisation GPS</Typography>
            {hasLocation ? (
              <iframe
                title="map" src={mapSrc} width="100%" height="220"
                style={{ border: 0, borderRadius: 8 }} loading="lazy"
              />
            ) : (
              <Alert severity="info">Position non partagée.</Alert>
            )}
          </Paper>
        </Grid>

        {/* Statut */}
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>Statut de la commande</Typography>
            <Stack direction="row" spacing={2} alignItems="center">
              <TextField
                select label="Statut" value={status} size="small"
                onChange={(e) => setStatus(e.target.value)} sx={{ minWidth: 200 }}
              >
                {Object.entries(REQUEST_STATUS).map(([key, v]) => (
                  <MenuItem key={key} value={key}>{v.label}</MenuItem>
                ))}
              </TextField>
              <Button variant="contained" onClick={saveStatus}>Mettre à jour</Button>
            </Stack>
          </Paper>
        </Grid>

        {/* Offres */}
        <Grid item xs={12} md={6}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>Envoyer une proposition</Typography>
            <form onSubmit={sendOffer}>
              <Stack spacing={2}>
                <TextField
                  label="Prix (MAD)" type="number" size="small" required
                  value={offer.price} onChange={(e) => setOffer({ ...offer, price: e.target.value })}
                />
                <TextField
                  label="Délai de livraison" size="small" placeholder="ex: 7 jours"
                  value={offer.deliveryDelay} onChange={(e) => setOffer({ ...offer, deliveryDelay: e.target.value })}
                />
                <TextField
                  label="Description" multiline rows={2} size="small"
                  value={offer.description} onChange={(e) => setOffer({ ...offer, description: e.target.value })}
                />
                <Button type="submit" variant="contained">Envoyer l'offre</Button>
              </Stack>
            </form>
          </Paper>
        </Grid>

        {/* Liste des offres */}
        <Grid item xs={12}>
          <Paper sx={{ p: 2 }}>
            <Typography variant="h6" gutterBottom>Propositions envoyées</Typography>
            {offers.length === 0 ? (
              <Typography color="text.secondary">Aucune offre pour cette demande.</Typography>
            ) : (
              <List>
                {offers.map((o) => {
                  const st = OFFER_STATUS[o.status] || { label: o.status, color: 'default' };
                  return (
                    <ListItem key={o.id} divider
                      secondaryAction={<Chip label={st.label} color={st.color} size="small" />}>
                      <ListItemText
                        primary={`${o.price} MAD — ${o.deliveryDelay || 'délai non précisé'}`}
                        secondary={o.description}
                      />
                    </ListItem>
                  );
                })}
              </List>
            )}
          </Paper>
        </Grid>
      </Grid>
    </Box>
  );
}
