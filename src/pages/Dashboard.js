import { useEffect, useState, useContext } from "react";
import API from "../api/axios";
import { AuthContext } from "../auth/AuthContext";

export default function Dashboard() {
  const [products, setProducts] = useState([]);
  const { user } = useContext(AuthContext);

  useEffect(() => {
    API.get("/products").then(res => setProducts(res.data));
  }, []);

  return (
    <div>
      <h2>Dashboard</h2>

      {products.map(p => (
        <div key={p.id}>
          {p.name} - ₹{p.price}

          {user?.role === "ROLE_ADMIN" && (
            <>
              <button>Update</button>
              <button>Delete</button>
            </>
          )}
        </div>
      ))}
    </div>
  );
}