import { StrictMode } from 'react'
import { createRoot } from 'react-dom/client'
import './index.css'
import Login from './component/Login.tsx';
import { createBrowserRouter, RouterProvider } from 'react-router-dom';
import PageNotFound from './component/PageNotFound.tsx';
import Signup from './component/Signup.tsx';
import Dashboard from './pages/Dashboard.tsx';
import MainLayout from './pages/MainLayout.tsx';
import Income from './pages/Income.tsx';
import Budget from './pages/Budget.tsx';
import Investments from './pages/Investments.tsx';
import Expenses from './pages/Expenses.tsx';
import SavingsGoals from './pages/SavingsGoals.tsx';
import { AuthProvider } from './context/AuthContext.tsx';
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";


const router = createBrowserRouter([
  {
    path: "/",
    element: <Login />,
    errorElement: <PageNotFound />,
  },
  {
    path: "/signup",
    element: <Signup/>,
  },
  {
    path: "/app",
    element: <MainLayout/>,
    children: [
      {
        path: "dashboard",
        element: <Dashboard />,
      },
      {
        path: "expenses",
        element: <Expenses/>,
      },
      {
        path: "income",
        element:<Income/>
      },
      {
        path: "budget",
        element:<Budget/>
      },
      {
        path: "savingsGoals",
        element:<SavingsGoals/>
      },
      {
        path: "investments",
        element:<Investments/>
      }
    ],
  },
]);

createRoot(document.getElementById('root')!).render(
  <StrictMode>
    <AuthProvider>
      <RouterProvider router={router}/>
      <ToastContainer position="top-right" autoClose={3000} />
    </AuthProvider>
     
  </StrictMode>,
)
