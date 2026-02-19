import React, { useState, useEffect } from 'react';
import { Container, Snackbar, Alert } from '@mui/material';
import Header from './components/Header';
import MenuList from './components/MenuList';
import AIRecommendation from './components/AIRecommendation';
import CartDrawer from './components/CartDrawer';
import { menuAPI, aiAPI, orderAPI } from './services/api';
import './App.css';

function App() {
  const [menuItems, setMenuItems] = useState([]);
  const [cart, setCart] = useState([]);
  const [cartOpen, setCartOpen] = useState(false);
  const [customerName, setCustomerName] = useState('');
  const [customerEmail, setCustomerEmail] = useState('');
  const [aiRecommendation, setAiRecommendation] = useState(null);
  const [mood, setMood] = useState('ENERGETIC');
  const [time, setTime] = useState('MORNING');
  const [snackbar, setSnackbar] = useState({ open: false, message: '', severity: 'success' });

  useEffect(() => {
    fetchMenu();
  }, []);

  useEffect(() => {
    fetchAIRecommendation();
  }, [mood, time]);

  const fetchMenu = async () => {
    try {
      const response = await menuAPI.getAll();
      setMenuItems(response.data);
    } catch (error) {
      showSnackbar('Error fetching menu', 'error');
    }
  };

  const fetchAIRecommendation = async () => {
    try {
      const response = await aiAPI.getRecommendation(mood, time);
      setAiRecommendation(response.data);
    } catch (error) {
      console.error('AI recommendation error:', error);
    }
  };

  const handleAddToCart = (item) => {
    const existingItem = cart.find(cartItem => cartItem.id === item.id);
    if (existingItem) {
      setCart(cart.map(cartItem =>
          cartItem.id === item.id
              ? { ...cartItem, quantity: cartItem.quantity + 1 }
              : cartItem
      ));
    } else {
      setCart([...cart, { ...item, quantity: 1 }]);
    }
    showSnackbar(`${item.name} added to cart`, 'success');
  };

  const handleUpdateQuantity = (itemId, delta) => {
    setCart(cart.map(item => {
      if (item.id === itemId) {
        const newQuantity = item.quantity + delta;
        return newQuantity > 0 ? { ...item, quantity: newQuantity } : null;
      }
      return item;
    }).filter(item => item !== null));
  };

  const handleRemoveItem = (itemId) => {
    setCart(cart.filter(item => item.id !== itemId));
  };

  const handlePlaceOrder = async () => {
    if (!customerName || !customerEmail) {
      showSnackbar('Please enter name and email', 'error');
      return;
    }

    if (cart.length === 0) {
      showSnackbar('Cart is empty', 'error');
      return;
    }

    try {
      const orderData = {
        customerName,
        customerEmail,
        items: cart.map(item => ({
          id: item.id,
          quantity: item.quantity
        }))
      };

      const response = await orderAPI.placeOrder(orderData);

      if (response.data.success) {
        showSnackbar(`Order placed! Order #: ${response.data.orderNumber}`, 'success');
        setCart([]);
        setCartOpen(false);
        setCustomerName('');
        setCustomerEmail('');
      }
    } catch (error) {
      showSnackbar('Error placing order', 'error');
    }
  };

  const showSnackbar = (message, severity) => {
    setSnackbar({ open: true, message, severity });
  };

  const cartCount = cart.reduce((total, item) => total + item.quantity, 0);

  return (
      <>
        <Header cartCount={cartCount} onCartClick={() => setCartOpen(true)} />

        <Container maxWidth="lg" sx={{ mt: 4, mb: 4 }}>
          <AIRecommendation
              recommendation={aiRecommendation}
              mood={mood}
              time={time}
              onMoodChange={(e) => setMood(e.target.value)}
              onTimeChange={(e) => setTime(e.target.value)}
          />

          <MenuList menuItems={menuItems} onAddToCart={handleAddToCart} />
        </Container>

        <CartDrawer
            open={cartOpen}
            onClose={() => setCartOpen(false)}
            cart={cart}
            customerName={customerName}
            customerEmail={customerEmail}
            onNameChange={(e) => setCustomerName(e.target.value)}
            onEmailChange={(e) => setCustomerEmail(e.target.value)}
            onUpdateQuantity={handleUpdateQuantity}
            onRemoveItem={handleRemoveItem}
            onPlaceOrder={handlePlaceOrder}
        />

        <Snackbar
            open={snackbar.open}
            autoHideDuration={3000}
            onClose={() => setSnackbar({ ...snackbar, open: false })}
        >
          <Alert severity={snackbar.severity} sx={{ width: '100%' }}>
            {snackbar.message}
          </Alert>
        </Snackbar>
      </>
  );
}

export default App;