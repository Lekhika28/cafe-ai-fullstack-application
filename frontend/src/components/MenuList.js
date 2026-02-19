import React from 'react';
import { Grid, Card, CardContent, CardActions, Typography, Button, Chip, Box } from '@mui/material';
import { Add } from '@mui/icons-material';

const MenuList = ({ menuItems, onAddToCart }) => {
    return (
        <Grid container spacing={3}>
            {menuItems.map((item) => (
                <Grid item xs={12} sm={6} md={4} key={item.id}>
                    <Card sx={{ height: '100%', display: 'flex', flexDirection: 'column' }}>
                        <CardContent sx={{ flexGrow: 1 }}>
                            <Box display="flex" justifyContent="space-between" alignItems="center">
                                <Typography variant="h6" gutterBottom>
                                    {item.name}
                                </Typography>
                                {item.isAiGenerated && (
                                    <Chip label="AI" size="small" color="secondary" sx={{ ml: 1 }} />
                                )}
                            </Box>
                            <Typography variant="body2" color="text.secondary" paragraph>
                                {item.description}
                            </Typography>
                            <Typography variant="h6" color="primary">
                                ₹{item.price.toFixed(2)}
                            </Typography>
                        </CardContent>
                        <CardActions>
                            <Button
                                size="small"
                                startIcon={<Add />}
                                onClick={() => onAddToCart(item)}
                                fullWidth
                                variant="contained"
                            >
                                Add to Cart
                            </Button>
                        </CardActions>
                    </Card>
                </Grid>
            ))}
        </Grid>
    );
};

export default MenuList;