import React from 'react';
import {
    Drawer, Box, Typography, List, ListItem,
    IconButton, Chip, Divider, TextField, Button
} from '@mui/material';
import { Delete, Add, Remove } from '@mui/icons-material';

const CartDrawer = ({
                        open,
                        onClose,
                        cart,
                        customerName,
                        customerEmail,
                        onNameChange,
                        onEmailChange,
                        onUpdateQuantity,
                        onRemoveItem,
                        onPlaceOrder
                    }) => {
    const getCartTotal = () => {
        return cart.reduce((total, item) => total + (item.price * item.quantity), 0).toFixed(2);
    };

    return (
        <Drawer anchor="right" open={open} onClose={onClose}>
            <Box sx={{ width: 350, p: 2 }}>
                <Typography variant="h6" gutterBottom>
                    Your Cart ({cart.length} items)
                </Typography>
                <Divider />

                <List>
                    {cart.map((item) => (
                        <ListItem key={item.id} sx={{ display: 'block', py: 2 }}>
                            <Box display="flex" justifyContent="space-between" alignItems="center">
                                <Typography variant="subtitle1">{item.name}</Typography>
                                <Typography variant="body2">₹{(item.price * item.quantity).toFixed(2)}</Typography>
                            </Box>
                            <Box display="flex" alignItems="center" justifyContent="space-between" mt={1}>
                                <Box>
                                    <IconButton size="small" onClick={() => onUpdateQuantity(item.id, -1)}>
                                        <Remove />
                                    </IconButton>
                                    <Chip label={item.quantity} size="small" sx={{ mx: 1 }} />
                                    <IconButton size="small" onClick={() => onUpdateQuantity(item.id, 1)}>
                                        <Add />
                                    </IconButton>
                                </Box>
                                <IconButton edge="end" onClick={() => onRemoveItem(item.id)}>
                                    <Delete />
                                </IconButton>
                            </Box>
                        </ListItem>
                    ))}
                </List>

                <Divider />

                <Box sx={{ mt: 2 }}>
                    <Typography variant="h6">Total: ₹{getCartTotal()}</Typography>

                    <TextField
                        fullWidth
                        label="Name"
                        value={customerName}
                        onChange={onNameChange}
                        margin="normal"
                        size="small"
                        required
                    />
                    <TextField
                        fullWidth
                        label="Email"
                        value={customerEmail}
                        onChange={onEmailChange}
                        margin="normal"
                        size="small"
                        required
                        type="email"
                    />

                    <Button
                        fullWidth
                        variant="contained"
                        color="primary"
                        onClick={onPlaceOrder}
                        sx={{ mt: 2 }}
                        disabled={cart.length === 0 || !customerName || !customerEmail}
                    >
                        Place Order
                    </Button>
                </Box>
            </Box>
        </Drawer>
    );
};

export default CartDrawer;