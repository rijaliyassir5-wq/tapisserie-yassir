import { useEffect, useState } from 'react';
import { useNavigate } from 'react-router-dom';
import {
  Box, Typography, Paper, Table, TableHead, TableRow, TableCell,
  TableBody, CircularProgress, Chip, Button, Avatar,
} from '@mui/material';
import VisibilityIcon from '@mui/icons-material/Visibility';
import api from '../api/client.js';
import { REQUEST_STATUS, imageUrl } from '../utils/status.js';

export default function RequestsPage() {
  const [requests, setRequests] = useState(null);
  const navigate = useNavigate();

  useEffect(() => {
    api.get('/requests').then((res) => setRequests(res.data));
  }, []);

  if (!requests) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}><CircularProgress /></Box>;
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Demandes</Typography>
      <Paper>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>Photo</TableCell>
              <TableCell>Client</TableCell>
              <TableCell>Pièce</TableCell>
              <TableCell>Dimensions (L×l×H)</TableCell>
              <TableCell>Statut</TableCell>
              <TableCell align="right">Action</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {requests.map((r) => {
              const st = REQUEST_STATUS[r.status] || { label: r.status, color: 'default' };
              return (
                <TableRow key={r.id} hover>
                  <TableCell>
                    <Avatar variant="rounded" src={imageUrl(r.image)} sx={{ width: 56, height: 56 }}>
                      {r.roomType?.[0]?.toUpperCase()}
                    </Avatar>
                  </TableCell>
                  <TableCell>{r.userFullname}</TableCell>
                  <TableCell sx={{ textTransform: 'capitalize' }}>{r.roomType}</TableCell>
                  <TableCell>
                    {(r.length ?? '?')}×{(r.width ?? '?')}×{(r.height ?? '?')} m
                  </TableCell>
                  <TableCell><Chip label={st.label} color={st.color} size="small" /></TableCell>
                  <TableCell align="right">
                    <Button
                      size="small" startIcon={<VisibilityIcon />}
                      onClick={() => navigate(`/requests/${r.id}`)}
                    >
                      Détails
                    </Button>
                  </TableCell>
                </TableRow>
              );
            })}
            {requests.length === 0 && (
              <TableRow><TableCell colSpan={6} align="center">Aucune demande.</TableCell></TableRow>
            )}
          </TableBody>
        </Table>
      </Paper>
    </Box>
  );
}
