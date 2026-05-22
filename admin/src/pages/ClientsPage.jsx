import { useEffect, useState } from 'react';
import {
  Box, Typography, Paper, Table, TableHead, TableRow, TableCell,
  TableBody, CircularProgress, Chip,
} from '@mui/material';
import api from '../api/client.js';

export default function ClientsPage() {
  const [clients, setClients] = useState(null);

  useEffect(() => {
    api.get('/users').then((res) => setClients(res.data));
  }, []);

  if (!clients) {
    return <Box sx={{ display: 'flex', justifyContent: 'center', mt: 8 }}><CircularProgress /></Box>;
  }

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Clients</Typography>
      <Paper>
        <Table>
          <TableHead>
            <TableRow>
              <TableCell>#</TableCell>
              <TableCell>Nom complet</TableCell>
              <TableCell>Email</TableCell>
              <TableCell>Téléphone</TableCell>
              <TableCell>Adresse</TableCell>
            </TableRow>
          </TableHead>
          <TableBody>
            {clients.map((c) => (
              <TableRow key={c.id} hover>
                <TableCell>{c.id}</TableCell>
                <TableCell>{c.fullname}</TableCell>
                <TableCell>{c.email}</TableCell>
                <TableCell>{c.phone || <Chip size="small" label="—" />}</TableCell>
                <TableCell>{c.address || <Chip size="small" label="—" />}</TableCell>
              </TableRow>
            ))}
            {clients.length === 0 && (
              <TableRow><TableCell colSpan={5} align="center">Aucun client.</TableCell></TableRow>
            )}
          </TableBody>
        </Table>
      </Paper>
    </Box>
  );
}
