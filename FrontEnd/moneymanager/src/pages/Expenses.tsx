import { useEffect, useState } from "react";
import axios from "axios";
import UpdateExpenseForm from "../component/UpdateExpenseForm";
import AddExpenseForm from "../component/AddExpenseForm";
import { toast } from "react-toastify";
import Swal from "sweetalert2";
import Modal from "../component/Modal";


interface Expense {
  id: number;
  expenseDate: string;
  category: string;
  description: string;
  paymentMethod: string;
  amount: number;
}
const Expenses = () => {
  const [expenses, setExpenses] = useState<Expense[]>([]);
  const [selectedExpense, setSelectedExpense] = useState<Expense | null>(null); 
  const [showAddForm, setShowAddForm] = useState(false);


  const fetchExpenses = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await axios.get(
        "http://localhost:8080/api/v1/expenses",
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setExpenses(response.data);
      console.log(response.data);
    } catch (error) {
      console.error("Error fetching expenses:", error);
      toast.error("Error fetching expenses")
    }
  };
  useEffect(() => {
  fetchExpenses();
}, []);


  const deleteExpense = async (id: number) => {

  const result = await Swal.fire({
    title: "Are you sure?",
    text: "This expense will be deleted permanently!",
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
      `http://localhost:8080/api/v1/expenses/${id}`,
      {
        headers: {
          Authorization: `Bearer ${token}`, // fixed
        },
      }
    );

    toast.success("Expense deleted successfully");

    // update UI
    setExpenses((prev) => prev.filter((exp) => exp.id !== id));

  } catch (error) {
    console.error("Error deleting expense:", error);
    toast.error("Failed to delete expense");
  }
};


  return (
    <div>
      <div className="flex justify-between mb-6">
        <h1 className="text-xl font-semibold">Expenses</h1>

        <button
  onClick={() => {
  setSelectedExpense(null);
  setShowAddForm(true);
}}

  className="bg-blue-600 text-white px-4 py-2 rounded"
>
  Add Expense
</button>


      </div>

      <div className="bg-white rounded shadow overflow-x-auto">
        <table className="w-full text-sm">
          <thead className="bg-gray-100 text-gray-600">
            <tr>
              <th className="p-3 text-left">DATE</th>
              <th className="p-3 text-left">CATEGORY</th>
              <th className="p-3 text-left">DESCRIPTION</th>
              <th className="p-3 text-left">PAYMENT</th>
              <th className="p-3 text-left">AMOUNT</th>
              <th className="p-3 text-left">ACTIONS</th>
            </tr>
          </thead>

          <tbody>
            {expenses.map((exp) => (
              <tr key={exp.id} className="border-t">
                <td className="p-3">
                  {exp.expenseDate}
                </td>
                <td className="p-3">{exp.category}</td>
                <td className="p-3">{exp.description}</td>
                <td className="p-3">{exp.paymentMethod}</td>
                <td className="p-3 font-semibold">
                  ₹{exp.amount.toFixed(2)}
                </td>
                <td className="p-3 space-x-2">
                  <button
                    onClick={() => {
  setShowAddForm(false);
  setSelectedExpense(exp);
}}

                    className="px-3 py-1 border rounded"
                   >
                       Edit
                  </button>

                  <button
                    onClick={() => deleteExpense(exp.id)}
                    className="px-3 py-1 bg-red-100 text-red-600 rounded hover:bg-red-200"
                   >
                     Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>


      {showAddForm && (
  <Modal onClose={() => setShowAddForm(false)}>
    <AddExpenseForm
      onClose={() => setShowAddForm(false)}
      onAdded={fetchExpenses}
    />
  </Modal>
)}


      {selectedExpense && (
  <Modal onClose={() => setSelectedExpense(null)}>
    <UpdateExpenseForm
      expense={selectedExpense}
      onClose={() => setSelectedExpense(null)}
      onUpdated={fetchExpenses}
    />
  </Modal>
)}

    </div>
  );
};

export default Expenses;

