import { useEffect, useState } from "react";
import axios from "axios";
import UpdateIncomeForm from "../component/UpdateIncomeForm";
import AddIncomeForm from "../component/AddIncomeForm";
import { toast } from "react-toastify";
import Swal from "sweetalert2";
import Modal from "../component/Modal";


interface Income {
  id: number;
  amount: number;
  source: string;
  incomeDate: string;
  createdAt: string;
}

const Income = () => {
  const [incomeList, setIncomeList] = useState<Income[]>([]);
  const [showForm, setShowForm] = useState(false);
  const [editingIncome, setEditingIncome] = useState<Income | null>(null);


  const [formData, setFormData] = useState({
    amount: "",
    source: "",
    incomeDate: "",
  });

  // Fetch Income
  const fetchIncome = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await axios.get(
        "http://localhost:8080/api/v1/income/userId",
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setIncomeList(response.data);
    } catch (error) {
      console.error("Error fetching income:", error);
      toast.error("Error Fetching Expenses");
    }
  };

  // Delete Income
  const deleteIncome = async (id: number) => {

  const result = await Swal.fire({
    title: "Are you sure?",
    text: "This income will be deleted permanently!",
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
      `http://localhost:8080/api/v1/income/${id}`,
      {
        headers: {
          Authorization: `Bearer ${token}`, // fixed
        },
      }
    );

    setIncomeList((prev) => prev.filter((inc) => inc.id !== id));

    toast.success("Income deleted successfully");

  } catch (error) {
    console.error("Error deleting income:", error);
    toast.error("Failed to delete income");
  }
};

  // Handle Form Change
  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  // Add Income
  const handleAddIncome = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.post(
        "http://localhost:8080/api/v1/income",
        {
          amount: Number(formData.amount),
          source: formData.source,
          incomeDate: formData.incomeDate,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setShowForm(false);
      setFormData({ amount: "", source: "", incomeDate: "" });
      fetchIncome();
    } catch (error) {
      console.error("Error adding income:", error);
      toast.error("Failed To Add Income");
    }
  };


  const handleUpdateIncome = async () => {
  if (!editingIncome) return;

  try {
    const token = localStorage.getItem("token");

    await axios.put(
      `http://localhost:8080/api/v1/income/${editingIncome.id}`,
      editingIncome,
      {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    );

    setEditingIncome(null);
    fetchIncome();

  } catch (error) {
    console.error("Error updating income:", error);
    toast.error("Failed To update Income");
  }
};


  useEffect(() => {
    fetchIncome();
  }, []);

  return (
    <div>

      {/* Header */}
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-xl font-semibold">Income</h1>

        <button
          onClick={() => {
  setEditingIncome(null);
  setShowForm(true);
}}

          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          Add Income
        </button>
      </div>

     


      {/* Table */}
      <div className="bg-white rounded shadow overflow-x-auto">
        <table className="w-full text-sm">

          <thead className="bg-gray-100 text-gray-600">
            <tr>
              <th className="p-3 text-left">DATE</th>
              <th className="p-3 text-left">SOURCE</th>
              <th className="p-3 text-left">AMOUNT</th>
              <th className="p-3 text-left">ACTIONS</th>
            </tr>
          </thead>

          <tbody>
            {incomeList.map((inc) => (
              <tr key={inc.id} className="border-t hover:bg-gray-50">

                <td className="p-3">
                  {new Date(inc.incomeDate).toLocaleDateString()}
                </td>

                <td className="p-3">{inc.source}</td>

                <td className="p-3 font-semibold text-green-600">
                  ${inc.amount.toFixed(2)}
                </td>

                <td className="p-3 space-x-2">
                  <button
  onClick={() => {
  setShowForm(false);
  setEditingIncome(inc);
}}

  className="px-3 py-1 border rounded"
>
  Edit
</button>


                  <button
                    onClick={() => deleteIncome(inc.id)}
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

       {/* Add Form */}
      {showForm && (
  <Modal onClose={() => setShowForm(false)}>
    <AddIncomeForm
      onClose={() => setShowForm(false)}
      onAdded={fetchIncome}
    />
  </Modal>
)}


      {editingIncome && (
  <Modal onClose={() => setEditingIncome(null)}>
    <UpdateIncomeForm
      income={editingIncome}
      onClose={() => setEditingIncome(null)}
      onUpdated={fetchIncome}
    />
  </Modal>
)}



    </div>
  );
};

export default Income;
