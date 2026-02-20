import { NavLink } from "react-router-dom";

const Sidebar = () => {
  const menus = [
    { name: "Dashboard", path: "/app/dashboard" },
    { name: "Expenses", path: "/app/expenses" },
    { name: "Income", path: "/app/income" },
    { name: "Budgets", path: "/app/budget" },
    { name: "Savings Goals", path: "/app/savingsGoals" },
    { name: "Investments", path: "/app/investments" },
  ];

  return (
    <aside className="w-64 h-screen border-r fixed left-0 bg-gray-100">
      <nav className="mt-2">
        {menus.map((menu) => (
          <NavLink
            key={menu.name}
            to={menu.path}
            className={({ isActive }) =>
              `block px-6 py-3 text-sm cursor-pointer transition-all
              ${
                isActive
                  ? "bg-blue-100 border-l-4 border-blue-600 text-blue-700 font-medium"
                  : "text-gray-700 hover:bg-gray-200"
              }`
            }
          >
            {menu.name}
          </NavLink>
        ))}
      </nav>
    </aside>
  );
};

export default Sidebar;
