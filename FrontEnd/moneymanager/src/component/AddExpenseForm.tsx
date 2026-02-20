import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Props {
  onClose: () => void;
  onAdded: () => void;
}

const AddExpenseForm: React.FC<Props> = ({ onClose, onAdded }) => {
  const [formData, setFormData] = useState({
    amount: "",
    category: "",
    expenseDate: "",
    paymentMethod: "",
    description: "",
  });

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement>
  ) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.post(
        "http://localhost:8080/api/v1/expenses",
        {
          ...formData,
          amount: Number(formData.amount),
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      toast.success("Expense Added Successfully");

      onAdded();   // refresh list
      onClose();   // close form

    } catch (error) {
      console.error("Error adding expense:", error);
      toast.error("Failed To Add Expense");
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mt-6">
      <h2 className="font-semibold mb-4">Add Expense</h2>

      <input
        type="number"
        name="amount"
        placeholder="Amount"
        value={formData.amount}
        onChange={handleChange}
        className="border p-2 w-full mb-2 rounded"
      />

      <select
  name="category"
  value={formData.category}
  onChange={(e) =>
    setFormData({ ...formData, category: e.target.value })
  }
  className="border p-2 w-full mb-2 rounded"
>
  <option value="">Select Category</option>
  <option value="FOOD_AND_DINING">Food & Dining</option>
  <option value="TRANSPORTATION">Transportation</option>
  <option value="ENTERTAINMENT">Entertainment</option>
  <option value="UTILITIES">Utilities</option>
</select>


      <input
        type="date"
        name="expenseDate"
        value={formData.expenseDate}
        onChange={handleChange}
        className="border p-2 w-full mb-2 rounded"
      />

<select
  name="paymentMethod"
  value={formData.paymentMethod}
  onChange={handleChange}
  className="border p-2 w-full mb-2 rounded"
>
  <option value="">Select Payment Method</option>
  <option value="CASH">Cash</option>
  <option value="UPI">UPI</option>
  <option value="CREDIT_CARD">Credit Card</option>
  <option value="DEBIT_CARD">Debit Card</option>
  <option value="NET_BANKING">Net Banking</option>
  <option value="WALLET">Wallet</option>
</select>


      <input
        type="text"
        name="description"
        placeholder="Description"
        value={formData.description}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <div className="flex gap-3">
        <button
          onClick={handleSubmit}
          className="bg-blue-600 text-white px-4 py-2 rounded"
        >
          Save
        </button>

        <button
          onClick={onClose}
          className="border px-4 py-2 rounded"
        >
          Cancel
        </button>
      </div>
    </div>
  );
};

export default AddExpenseForm;
