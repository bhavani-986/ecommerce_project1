import { useContext } from "react";
import { AuthContext } from "../auth/AuthContext";

export default function Profile() {
  const { user } = useContext(AuthContext);

  return (
    <div>
      <h2>Profile</h2>
      <p>Username: {user?.username}</p>
      <p>Role: {user?.role}</p>
    </div>
  );
}