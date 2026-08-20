import React, { useState } from 'react';
import { CartProvider, useCart } from './context/CartContext';
import { mockProducts } from './data/mockProducts';

function StoreFront() {
  const { cart, addToCart, removeFromCart, cartTotal } = useCart();
  const [activeTab, setActiveTab] = useState('shop');
  
  // Profile state with avatar photo
  const [userProfile, setUserProfile] = useState({
    name: 'Darshana',
    email: 'darshana@mca-cloudnative.dev',
    phone: '+91 98765 43210',
    address: '123 Cloud Native Lane, Tech Park, Pune',
    membership: 'Blush VIP Member ✨',
    avatar: '"C:/Users/Darshana/Downloads/WhatsApp Image 2026-08-20 at 9.40.59 PM.jpeg"'
  });
  
  const [isEditing, setIsEditing] = useState(false);
  const [orders, setOrders] = useState([
    { id: 'ORD-9841', date: '2026-08-15', total: 46.00, status: 'Delivered' },
    { id: 'ORD-7623', date: '2026-07-28', total: 32.50, status: 'Processing' }
  ]);

  const handleProfileChange = (e) => {
    setUserProfile({ ...userProfile, [e.target.name]: e.target.value });
  };

  // Handle local image file upload
  const handleImageUpload = (e) => {
    const file = e.target.files[0];
    if (file) {
      const imageUrl = URL.createObjectURL(file);
      setUserProfile({ ...userProfile, avatar: imageUrl });
    }
  };

  const handleCheckout = () => {
    if (cart.length === 0) return;
    const newOrder = {
      id: `ORD-${Math.floor(1000 + Math.random() * 9000)}`,
      date: new Date().toISOString().split('T')[0],
      total: cartTotal,
      status: 'Paid & Processing'
    };
    setOrders([newOrder, ...orders]);
    alert('Payment Successful! Order placed successfully 🎉');
    setActiveTab('profile');
  };

  return (
    <div style={{ backgroundColor: '#FFF8FA', minHeight: '100vh', fontFamily: 'Poppins, sans-serif', color: '#29232A' }}>
      {/* Header Navigation */}
      <header style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', padding: '20px 40px', background: '#FFFFFF', borderBottom: '1px solid #F7D6E0', position: 'sticky', top: 0, zIndex: 100 }}>
        <h2 style={{ color: '#E88BA7', cursor: 'pointer', margin: 0 }} onClick={() => setActiveTab('shop')}>BlushCart ♡</h2>
        <nav style={{ display: 'flex', gap: '30px', fontWeight: '500' }}>
          <button onClick={() => setActiveTab('shop')} style={{ background: 'none', border: 'none', cursor: 'pointer', fontSize: '1rem', color: activeTab === 'shop' ? '#E88BA7' : '#666' }}>Shop</button>
          <button onClick={() => setActiveTab('cart')} style={{ background: 'none', border: 'none', cursor: 'pointer', fontSize: '1rem', color: activeTab === 'cart' ? '#E88BA7' : '#666' }}>
            Cart ({cart.reduce((acc, item) => acc + item.quantity, 0)})
          </button>
          <button onClick={() => setActiveTab('profile')} style={{ background: 'none', border: 'none', cursor: 'pointer', fontSize: '1rem', color: activeTab === 'profile' ? '#E88BA7' : '#666' }}>Profile</button>
        </nav>
      </header>

      {/* Main Container */}
      <main style={{ padding: '40px 20px', maxWidth: '1200px', margin: '0 auto' }}>
        {/* SHOP TAB */}
        {activeTab === 'shop' && (
          <div>
            <h1 style={{ textAlign: 'center', color: '#E88BA7', marginBottom: '30px' }}>Curated Essentials</h1>
            <div style={{ display: 'grid', gridTemplateColumns: 'repeat(auto-fill, minmax(240px, 1fr))', gap: '25px' }}>
              {mockProducts.map((product) => (
                <div key={product.id} style={{ background: '#FFFFFF', borderRadius: '14px', padding: '16px', boxShadow: '0 4px 15px rgba(232, 139, 167, 0.1)', display: 'flex', flexDirection: 'column', justifyContent: 'space-between' }}>
                  <img src={product.image} alt={product.name} style={{ width: '100%', height: '180px', objectFit: 'cover', borderRadius: '10px' }} />
                  <h3 style={{ fontSize: '1rem', margin: '12px 0 6px' }}>{product.name}</h3>
                  <p style={{ color: '#E88BA7', fontWeight: '600', marginBottom: '12px' }}>${product.price.toFixed(2)}</p>
                  <button onClick={() => addToCart(product)} style={{ backgroundColor: '#E88BA7', color: '#FFF', border: 'none', padding: '10px', borderRadius: '8px', cursor: 'pointer', fontWeight: '600' }}>
                    Add to Cart 🛍️
                  </button>
                </div>
              ))}
            </div>
          </div>
        )}

        {/* CART TAB */}
        {activeTab === 'cart' && (
          <div style={{ maxWidth: '800px', margin: '0 auto', background: '#FFFFFF', padding: '35px', borderRadius: '14px', boxShadow: '0 4px 15px rgba(232, 139, 167, 0.1)' }}>
            <h2 style={{ color: '#E88BA7', marginBottom: '20px' }}>Your Shopping Cart</h2>
            {cart.length === 0 ? (
              <p style={{ color: '#666' }}>Your cart is empty. Pick something pretty!</p>
            ) : (
              <div>
                {cart.map((item) => (
                  <div key={item.id} style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', borderBottom: '1px solid #F7D6E0', padding: '15px 0' }}>
                    <div>
                      <h4 style={{ margin: 0 }}>{item.name}</h4>
                      <p style={{ margin: '5px 0 0', color: '#666' }}>Qty: {item.quantity} × ${item.price.toFixed(2)}</p>
                    </div>
                    <button onClick={() => removeFromCart(item.id)} style={{ backgroundColor: '#ffccd5', color: '#a01a30', border: 'none', padding: '6px 12px', borderRadius: '6px', cursor: 'pointer' }}>Remove</button>
                  </div>
                ))}
                <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginTop: '25px', fontSize: '1.2rem', fontWeight: '700' }}>
                  <span>Total: ${cartTotal.toFixed(2)}</span>
                  <button onClick={handleCheckout} style={{ backgroundColor: '#E88BA7', color: '#FFF', border: 'none', padding: '12px 24px', borderRadius: '8px', cursor: 'pointer', fontSize: '1rem', fontWeight: '600' }}>Proceed to Payment 💳</button>
                </div>
              </div>
            )}
          </div>
        )}

        {/* COMPLETE PROFILE TAB WITH FILE UPLOAD */}
        {activeTab === 'profile' && (
          <div style={{ maxWidth: '750px', margin: '0 auto', background: '#FFFFFF', padding: '35px', borderRadius: '14px', boxShadow: '0 4px 15px rgba(232, 139, 167, 0.1)' }}>
            
            {/* Profile Header & Avatar */}
            <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '30px', borderBottom: '1px solid #F7D6E0', paddingBottom: '20px' }}>
              <div style={{ display: 'flex', alignItems: 'center', gap: '20px' }}>
                <img 
                  src={userProfile.avatar} 
                  alt="Profile Avatar" 
                  style={{ width: '80px', height: '80px', borderRadius: '50%', objectFit: 'cover', border: '3px solid #E88BA7', boxShadow: '0 4px 10px rgba(232, 139, 167, 0.2)' }} 
                />
                <div>
                  <h2 style={{ color: '#E88BA7', margin: '0 0 5px 0' }}>{userProfile.name}</h2>
                  <p style={{ margin: 0, color: '#666', fontSize: '0.9rem' }}>{userProfile.membership}</p>
                </div>
              </div>
              <button onClick={() => setIsEditing(!isEditing)} style={{ backgroundColor: isEditing ? '#4CAF50' : '#E88BA7', color: '#FFF', border: 'none', padding: '10px 20px', borderRadius: '8px', cursor: 'pointer', fontWeight: '600' }}>
                {isEditing ? 'Save Profile' : 'Edit Profile'}
              </button>
            </div>

            {/* Profile Form Details */}
            <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr', gap: '20px', marginBottom: '30px' }}>
              {isEditing && (
                <div style={{ gridColumn: 'span 2', background: '#FFF8FA', padding: '15px', borderRadius: '8px', border: '1px solid #F7D6E0' }}>
                  <label style={{ fontSize: '0.85rem', color: '#E88BA7', display: 'block', marginBottom: '5px', fontWeight: '600' }}>Upload Profile Picture from Computer</label>
                  <input type="file" accept="image/*" onChange={handleImageUpload} style={{ width: '100%', fontSize: '0.9rem' }} />
                </div>
              )}

              <div>
                <label style={{ fontSize: '0.85rem', color: '#888', display: 'block', marginBottom: '5px' }}>Full Name</label>
                {isEditing ? (
                  <input type="text" name="name" value={userProfile.name} onChange={handleProfileChange} style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #F7D6E0' }} />
                ) : (
                  <p style={{ margin: 0, fontWeight: '600' }}>{userProfile.name}</p>
                )}
              </div>

              <div>
                <label style={{ fontSize: '0.85rem', color: '#888', display: 'block', marginBottom: '5px' }}>Email Address</label>
                {isEditing ? (
                  <input type="email" name="email" value={userProfile.email} onChange={handleProfileChange} style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #F7D6E0' }} />
                ) : (
                  <p style={{ margin: 0, fontWeight: '600' }}>{userProfile.email}</p>
                )}
              </div>

              <div>
                <label style={{ fontSize: '0.85rem', color: '#888', display: 'block', marginBottom: '5px' }}>Phone Number</label>
                {isEditing ? (
                  <input type="text" name="phone" value={userProfile.phone} onChange={handleProfileChange} style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #F7D6E0' }} />
                ) : (
                  <p style={{ margin: 0, fontWeight: '600' }}>{userProfile.phone}</p>
                )}
              </div>

              <div>
                <label style={{ fontSize: '0.85rem', color: '#888', display: 'block', marginBottom: '5px' }}>Membership Tier</label>
                <p style={{ margin: 0, fontWeight: '600', color: '#E88BA7' }}>{userProfile.membership}</p>
              </div>

              <div style={{ gridColumn: 'span 2' }}>
                <label style={{ fontSize: '0.85rem', color: '#888', display: 'block', marginBottom: '5px' }}>Shipping Address</label>
                {isEditing ? (
                  <input type="text" name="address" value={userProfile.address} onChange={handleProfileChange} style={{ width: '100%', padding: '10px', borderRadius: '6px', border: '1px solid #F7D6E0' }} />
                ) : (
                  <p style={{ margin: 0, fontWeight: '600' }}>{userProfile.address}</p>
                )}
              </div>
            </div>

            {/* Order History Section */}
            <h3 style={{ color: '#444', borderTop: '1px solid #F7D6E0', paddingTop: '20px', marginBottom: '15px' }}>Order History</h3>
            {orders.length === 0 ? (
              <p style={{ color: '#666', fontStyle: 'italic' }}>No past orders found.</p>
            ) : (
              <div style={{ display: 'flex', flexDirection: 'column', gap: '12px' }}>
                {orders.map((order) => (
                  <div key={order.id} style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', background: '#FFF8FA', padding: '15px', borderRadius: '10px', border: '1px solid #F7D6E0' }}>
                    <div>
                      <strong style={{ color: '#E88BA7' }}>{order.id}</strong>
                      <p style={{ margin: '4px 0 0', fontSize: '0.85rem', color: '#666' }}>Placed on: {order.date}</p>
                    </div>
                    <div style={{ textAlign: 'right' }}>
                      <p style={{ margin: 0, fontWeight: '600' }}>${order.total.toFixed(2)}</p>
                      <span style={{ fontSize: '0.8rem', background: '#F7D6E0', padding: '3px 8px', borderRadius: '12px', color: '#a01a30' }}>{order.status}</span>
                    </div>
                  </div>
                ))}
              </div>
            )}
          </div>
        )}
      </main>
    </div>
  );
}

export default function App() {
  return (
    <CartProvider>
      <StoreFront />
    </CartProvider>
  );
}