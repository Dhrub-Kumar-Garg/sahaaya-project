import { useState, useEffect } from "react";

export default function Products() {
  const [products, setProducts] = useState([]);
  const [newProduct, setNewProduct] = useState({ name: "", price: "" });

  // Fetch all products
  useEffect(() => {
    fetch("http://localhost:8080/products/all")
      .then((res) => res.json())
      .then((data) => setProducts(data))
      .catch((err) => console.error("Error fetching products:", err));
  }, []);

  // Handle form input
  const handleChange = (e) => {
    const { name, value } = e.target;
    setNewProduct({ ...newProduct, [name]: value });
  };

  // Add product
  const handleSubmit = (e) => {
    e.preventDefault();
    fetch("http://localhost:8080/products/add", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(newProduct),
    })
      .then(() => {
        setProducts([...products, newProduct]);
        setNewProduct({ name: "", price: "" });
      })
      .catch((err) => console.error("Error adding product:", err));
  };

  return (
    <div style={{ padding: "20px" }}>
      <h1>Products</h1>

      <form onSubmit={handleSubmit} style={{ marginBottom: "20px" }}>
        <input
          type="text"
          name="name"
          placeholder="Product Name"
          value={newProduct.name}
          onChange={handleChange}
          required
        />
        <input
          type="number"
          name="price"
          placeholder="Product Price"
          value={newProduct.price}
          onChange={handleChange}
          required
        />
        <button type="submit">Add Product</button>
      </form>

      <ul>
        {products.map((p, index) => (
          <li key={index}>
            {p.name} - ₹{p.price}
          </li>
        ))}
      </ul>
    </div>
  );
}
