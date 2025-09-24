import React, { useContext } from 'react';
import { AuthContext } from '../../context/AuthContext';

const Header = () => {
  const { auth, logout } = useContext(AuthContext);

  return (
    <header>
      <nav>
        {auth.role && (
          <>
            {auth.role === 'admin' && <a href="/admin">Admin Dashboard</a>}
            {auth.role === 'owner' && <a href="/owner">Owner Dashboard</a>}
            {auth.role === 'user' && <a href="/user">User Dashboard</a>}
            <button onClick={logout}>Logout</button>
          </>
        )}
        {!auth.role && <a href="/">Login</a>}
      </nav>
    </header>
  );
};

export default Header;
