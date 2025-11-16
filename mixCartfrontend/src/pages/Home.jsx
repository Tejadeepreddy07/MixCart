import React, { useEffect, useState } from 'react';
import Header from '../components/Header';
import Footer from '../components/Footer';
import ProductList from '../components/ProductList';
import CategoryNavigation from '../components/CategoryNavigation';
import axios from 'axios';
import { useNavigate } from "react-router-dom";
import { useLocation } from "react-router-dom";

export default function Home() {
  const [products, setProducts] = useState([]);
  const [cartCount, setCartCount] = useState(0);
  const [username, setUsername] = useState('');
  const navigator=useNavigate();

  const location= useLocation();
  useEffect(() => {
    fetchProducts();
    // handleAddToCart();
    console.log(location.state?.username)
    setUsername(location.state?.username)
  }, []);

  const fetchProducts = async () => {
    const res = await axios.get('http://localhost:9090/api/products',{ withCredentials: true });
    setProducts(res.data.data.products);
    const res1 = await axios.get(`http://localhost:9090/api/cart/items`, { withCredentials: true });
    setCartCount(res1.data.items.length);
  };

  const handleAddToCart = async (productId) => {
    console.log('Added product ID:', productId);
    try {
      const res = await axios.post(`http://localhost:9090/api/cart/add/${productId}`, {}, { withCredentials: true });
      console.log(res.data.items.length)
      setCartCount(res.data.items.length);
      // setCart();
    } catch (err) {
      console.log(err);
      navigator("/")
    }
  };

  const handleCategoryClick = (category) => {
    axios.get(`http://localhost:9090/api/products?category=${category}`,{ withCredentials: true })
    .then(response=>{
        if(response.data.data!=null)
            setProducts(response.data.data.products);
        else
            setProducts([]);
        console.log('Selected category:', category);
    })
    .catch(error=>{
        // setProducts([]);
        console.log('Error of Product:',error)
    });
  };

  return (
    <>
      <Header cartCount={cartCount} username={username} />
      <CategoryNavigation onCategoryClick={handleCategoryClick} />
      <ProductList products={products} onAddToCart={handleAddToCart} />
      <Footer />
    </>
  );
}
