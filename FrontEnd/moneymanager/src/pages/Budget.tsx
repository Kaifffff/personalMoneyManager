import { useEffect, useState } from "react";
import axios from "axios";
import AddBudgetForm from "../component/AddBudgetForm";
import { toast } from "react-toastify";
import Swal from "sweetalert2";
import Modal from "../component/Modal";



interface BudgetUsage {
  id: number;
  category: string;
  budgetMonth: string;
  budget: number;
  spent: number;
  exceeded:boolean;
}

const Budgets = () => {
  const [budgetUsage , setBudgetUsage] = useState<BudgetUsage[]>([]);
  const [selectedMonth, setSelectedMonth] = useState(
    new Date().toISOString().slice(0, 7)
  );
  const [showForm, setShowForm] = useState(false);
  const fetchBudgetsUsage = async (month: string) => {
    try {
      const token = localStorage.getItem("token");

      const response = await axios.get(
        "http://localhost:8080/api/v1/budgets/usage",
        {
          params: { month },
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setBudgetUsage(response.data);
    } catch (error) {
      console.error("Error fetching budgets:", error);
    }
  };

const deleteBudget = async (id: number) => {

  const result = await Swal.fire({
    title: "Are you sure?",
    text: "This budget will be deleted permanently!",
    icon: "warning",
    showCancelButton: true,
    confirmButtonColor: "#d33",
    cancelButtonColor: "#3085d6",
    confirmButtonText: "Yes, delete it!",
  });

  if (!result.isConfirmed) return;

  try {
    const token = localStorage.getItem("token");

    await axios.delete(
      `http://localhost:8080/api/v1/budgets/${id}`,
      {
        headers: {
          Authorization: `Bearer${token}`,
        },
      }
    );

    Swal.fire("Deleted!", "Budget deleted successfully.", "success");

    fetchBudgetsUsage(selectedMonth);

  } catch (error) {
    Swal.fire("Error", "Failed to delete budget", "error");
  }
};


useEffect(() => {
  fetchBudgetsUsage(selectedMonth);
}, [selectedMonth]);


  return (
    <div>
      {/* Header */}
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-xl font-semibold">Budgets</h1>

        <button
          onClick={() => setShowForm(true)}
          className="bg-blue-600 text-white px-4 py-2 rounded"
        >
          Set Budget
        </button>
      </div>

      {/* Month Filter */}
      <div className="flex items-center gap-4 mb-6 bg-white p-4 rounded shadow">
        <div>
          <label className="block text-sm font-medium mb-1">
            Budget Month
          </label>

          <input
            type="month"
            value={selectedMonth}
            onChange={(e) => setSelectedMonth(e.target.value)}
            className="border p-2 rounded"
          />
        </div>

        <button
          onClick={() => fetchBudgetsUsage(selectedMonth)}
          className="mt-6 px-4 py-2 bg-gray-200 rounded"
        >
          View Month
        </button>
      </div>


      {/* Cards */}
      <div className="grid grid-cols-3 gap-6">
        {budgetUsage.map((budget) => {
          console.log(budget.id);
          const spent = budget.spent ?? 0;
          const percentage =
            budget.budget > 0 ? (spent / budget.budget) * 100 : 0;

          const remaining = budget.budget - spent;
          const isOver = remaining < 0;

          return (
            <div
              key={budget.id}
              className="bg-white p-5 rounded shadow"
            >
              <h2 className="font-semibold text-lg">
                {budget.category}
              </h2>

              <p className="text-sm text-gray-500 mb-2">
                {budget.budgetMonth}
              </p>

              <div className="flex justify-between text-sm mb-2">
                <span>Budget: ${budget.budget.toFixed(2)}</span>
                <span>Spent: ${spent.toFixed(2)}</span>
              </div>

              {/* Progress Bar */}
              <div className="w-full bg-gray-200 h-2 rounded mb-2">
                <div
                  className={`h-2 rounded ${
                    isOver
                      ? "bg-red-500"
                      : percentage > 80
                      ? "bg-yellow-500"
                      : "bg-green-500"
                  }`}
                  style={{ width: `${Math.min(percentage, 100)}%` }}
                />
              </div>

              {/* Status */}
              <p
                className={`text-sm mb-4 ${
                  isOver
                    ? "text-red-500"
                    : "text-green-600"
                }`}
              >
                {isOver
                  ? `Overspent by ₹${Math.abs(remaining).toFixed(2)}`
                  : `Remaining ₹${remaining.toFixed(2)}`}
              </p>

              <button
                onClick={() => deleteBudget(budget.id)}
                className="px-3 py-1 bg-red-100 text-red-600 rounded text-sm"
              >
                Delete
              </button>
            </div>
          );
        })}
      </div>

      {showForm && (
  <Modal onClose={() => setShowForm(false)}>
    <AddBudgetForm
      onClose={() => setShowForm(false)}
      onAdded={() => fetchBudgetsUsage(selectedMonth)}
    />
  </Modal>
)}

    </div>
  );
};

export default Budgets;

