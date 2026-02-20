import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Expense {
  id: number;
  amount: number;
  category: string;
  expenseDate: string;   // LocalDate comes as string in JSON
  paymentMethod: string;
  description: string;
}

interface Props {
  expense: Expense;
  onClose: () => void;
  onUpdated: () => void;
}

const UpdateExpenseForm: React.FC<Props> = ({
  expense,
  onClose,
  onUpdated,
}) => {
  const [formData, setFormData] = useState<Expense>(expense);

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>
  ) => {
    const { name, value } = e.target;

    setFormData({
      ...formData,
      [name]: name === "amount" ? Number(value) : value,
    });
  };

  const handleUpdate = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.put(
        `http://localhost:8080/api/v1/expenses/${formData.id}`,
        formData,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      toast.success("Expense Updated Successfully");
      onUpdated();  // refresh expenses list
      onClose();    // close form
    } catch (error) {
      console.error("Error updating expense:", error);
      toast.error("Failed To Update Expense")
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mt-6">
      <h2 className="font-semibold mb-4">Update Expense</h2>

      {/* Amount */}
      <input
        type="number"
        name="amount"
        value={formData.amount}
        onChange={handleChange}
        placeholder="Amount"
        className="border p-2 w-full mb-3 rounded"
      />

      {/* Category */}
      <input
        type="text"
        name="category"
        value={formData.category}
        onChange={handleChange}
        placeholder="Category"
        className="border p-2 w-full mb-3 rounded"
      />

      {/* Expense Date */}
      <input
        type="date"
        name="expenseDate"
        value={formData.expenseDate}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      {/* Payment Method */}
      <input
        type="text"
        name="paymentMethod"
        value={formData.paymentMethod}
        onChange={handleChange}
        placeholder="Payment Method"
        className="border p-2 w-full mb-3 rounded"
      />

      {/* Description */}
      <input
        type="text"
        name="description"
        value={formData.description}
        onChange={handleChange}
        placeholder="Description"
        className="border p-2 w-full mb-3 rounded"
      />

      <div className="flex gap-3 mt-4">
        <button
          onClick={handleUpdate}
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          Update
        </button>

        <button
          onClick={onClose}
          className="border px-4 py-2 rounded hover:bg-gray-100"
        >
          Cancel
        </button>
      </div>
    </div>
  );
};

export default UpdateExpenseForm;
