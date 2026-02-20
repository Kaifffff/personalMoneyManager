import React from "react";
import { useAuth } from "../context/AuthContext";
import { useNavigate } from "react-router-dom";

const Header: React.FC = () => {

  const { logout, email } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/");
  };

  return (
    <header className="w-full h-14 flex items-center justify-between px-6">

      {/* Left Side - Title */}
      <h1 className="text-lg font-semibold text-gray-800">
        Personal Money Manager
      </h1>

      {/* Right Side */}
      <div className="flex items-center gap-4">
        <span className="text-sm text-gray-600">
          {email || "User"}
        </span>

        <button
          onClick={handleLogout}
          className="px-3 py-1 border rounded hover:bg-gray-100"
        >
          Logout
        </button>
      </div>

    </header>
  );
};

export default Header;
