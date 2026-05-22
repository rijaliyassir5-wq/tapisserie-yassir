import { createTheme } from '@mui/material/styles';

const theme = createTheme({
  palette: {
    primary: { main: '#6d4c41' },   // brun tapisserie
    secondary: { main: '#c7a17a' },
    background: { default: '#f5f3f0' },
  },
  shape: { borderRadius: 10 },
  typography: {
    fontFamily: 'Roboto, Helvetica, Arial, sans-serif',
  },
});

export default theme;
