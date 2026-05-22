import { useEffect, useState, useRef, useCallback } from 'react';
import { useSearchParams } from 'react-router-dom';
import {
  Box, Typography, Paper, List, ListItemButton, ListItemText, TextField,
  IconButton, Divider, Avatar, Stack,
} from '@mui/material';
import SendIcon from '@mui/icons-material/Send';
import api from '../api/client.js';
import { imageUrl } from '../utils/status.js';

export default function ChatPage() {
  const [params] = useSearchParams();
  const me = JSON.parse(localStorage.getItem('user') || '{}');
  const [conversations, setConversations] = useState([]);
  const [selected, setSelected] = useState(null);   // userId of the client
  const [messages, setMessages] = useState([]);
  const [text, setText] = useState('');
  const bottomRef = useRef(null);

  const loadConversations = useCallback(async () => {
    const { data } = await api.get('/messages/conversations');
    setConversations(data);
    return data;
  }, []);

  // Pre-select a client passed via ?userId= (from the request detail page).
  useEffect(() => {
    const init = async () => {
      const data = await loadConversations();
      const fromQuery = params.get('userId');
      if (fromQuery) {
        setSelected(Number(fromQuery));
      } else if (data.length && selected == null) {
        setSelected(data[0].userId);
      }
    };
    init();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  const loadMessages = useCallback(async (userId) => {
    if (!userId) return;
    const { data } = await api.get(`/messages?withUserId=${userId}`);
    setMessages(data);
  }, []);

  // Poll messages of the open conversation every 4s (semi real-time).
  useEffect(() => {
    if (selected == null) return;
    loadMessages(selected);
    const t = setInterval(() => loadMessages(selected), 4000);
    return () => clearInterval(t);
  }, [selected, loadMessages]);

  useEffect(() => {
    bottomRef.current?.scrollIntoView({ behavior: 'smooth' });
  }, [messages]);

  const send = async (e) => {
    e.preventDefault();
    if (!text.trim() || selected == null) return;
    await api.post('/messages', { receiverId: selected, content: text });
    setText('');
    await loadMessages(selected);
    loadConversations();
  };

  const current = conversations.find((c) => c.userId === selected);

  return (
    <Box>
      <Typography variant="h4" gutterBottom>Messagerie</Typography>
      <Paper sx={{ display: 'flex', height: '70vh' }}>
        {/* Conversations */}
        <Box sx={{ width: 300, borderRight: '1px solid #eee', overflowY: 'auto' }}>
          <List disablePadding>
            {conversations.map((c) => (
              <ListItemButton
                key={c.userId} selected={c.userId === selected}
                onClick={() => setSelected(c.userId)}
              >
                <Avatar sx={{ mr: 2 }}>{c.fullname?.[0]?.toUpperCase()}</Avatar>
                <ListItemText primary={c.fullname} secondary={c.lastMessage} />
              </ListItemButton>
            ))}
            {conversations.length === 0 && (
              <Typography sx={{ p: 2 }} color="text.secondary">Aucune conversation.</Typography>
            )}
          </List>
        </Box>

        {/* Thread */}
        <Box sx={{ flex: 1, display: 'flex', flexDirection: 'column' }}>
          <Box sx={{ p: 2 }}>
            <Typography variant="h6">{current ? current.fullname : 'Sélectionnez une conversation'}</Typography>
          </Box>
          <Divider />
          <Box sx={{ flex: 1, overflowY: 'auto', p: 2, bgcolor: '#faf8f5' }}>
            {messages.map((m) => {
              const mine = m.senderId === me.id;
              return (
                <Stack key={m.id} direction="row" justifyContent={mine ? 'flex-end' : 'flex-start'} sx={{ mb: 1 }}>
                  <Paper
                    sx={{
                      p: 1.2, maxWidth: '70%',
                      bgcolor: mine ? 'primary.main' : 'white',
                      color: mine ? 'white' : 'text.primary',
                    }}
                  >
                    {m.image && (
                      <Box component="img" src={imageUrl(m.image)} alt="pièce jointe"
                        sx={{ maxWidth: 200, borderRadius: 1, display: 'block', mb: m.content ? 1 : 0 }} />
                    )}
                    {m.content && <Typography variant="body2">{m.content}</Typography>}
                  </Paper>
                </Stack>
              );
            })}
            <div ref={bottomRef} />
          </Box>
          <Divider />
          <Box component="form" onSubmit={send} sx={{ p: 1.5, display: 'flex', gap: 1 }}>
            <TextField
              fullWidth size="small" placeholder="Écrire un message…"
              value={text} onChange={(e) => setText(e.target.value)} disabled={selected == null}
            />
            <IconButton color="primary" type="submit" disabled={selected == null}>
              <SendIcon />
            </IconButton>
          </Box>
        </Box>
      </Paper>
    </Box>
  );
}
