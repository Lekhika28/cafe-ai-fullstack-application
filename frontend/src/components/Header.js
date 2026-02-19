import React from 'react';
import { AppBar, Toolbar, Typography, IconButton, Badge } from '@mui/material';
import { LocalCafe, ShoppingCart } from '@mui/icons-material';

const Header = ({ cartCount, onCartClick }) => {
    return (
        <AppBar position="static" sx={{ background: 'linear-gradient(45deg, #6A11CB 0%, #2575FC 100%)' }}>
            <Toolbar>
                <LocalCafe sx={{ mr: 2, fontSize: 30 }} />
                <Typography variant="h4" sx={{ flexGrow: 1, fontWeight: 'bold' }}>
                    Cafe AI 2026
                </Typography>
                <IconButton color="inherit" onClick={onCartClick}>
                    <Badge badgeContent={cartCount} color="error">
                        <ShoppingCart />
                    </Badge>
                </IconButton>
            </Toolbar>
        </AppBar>
    );
};

export default Header;