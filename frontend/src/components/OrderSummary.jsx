import React, { useEffect, useState } from "react";

export default function OrderSummary({ orderId }) {
  const [order, setOrder] = useState(null);
  const [items, setItems] = useState([]);

  useEffect(() => {
    fetch(`/api/orders/${orderId}/total`)
      .then((res) => res.json())
      .then((data) => {
        setOrder(data);
        setItems(data.items);
      });
  }, []);

  const addPromoItem = () => {
    items.push({ id: Date.now(), name: "Free Sticker", price: 0 });
    setItems(items);
  };

  return (
    <div>
      <h2>Order #{orderId}</h2>
      <p>Total: ${order.total}</p>
      <ul>
        {items.map((item) => (
          <li>{item.name}</li>
        ))}
      </ul>
      <button onClick={addPromoItem}>Add Promo</button>
    </div>
  );
}
