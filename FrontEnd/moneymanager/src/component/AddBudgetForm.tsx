import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Props {
  onClose: () => void;
  onAdded: () => void;
}

const AddBudgetForm: React.FC<Props> = ({ onClose, onAdded }) => {
  const currentMonth = new Date().toISOString().slice(0, 7);

  const [formData, setFormData] = useState({
    category: "",
    amount: "",
    budgetMonth: currentMonth,
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSave = async () => {
  try {
    const token = localStorage.getItem("token");

    await axios.post(
      "http://localhost:8080/api/v1/budgets",
      {
        category: formData.category,
        amount: Number(formData.amount),
        budgetMonth: formData.budgetMonth,
      },
      {
        headers: {
          Authorization: `Bearer ${token}`,
        },
      }
    );
    toast.success("budget save successfully");

    onAdded();
    onClose();
  } catch (error) {
    console.error("Error saving budget:", error);
    toast.error("Failed to save budget");
  }
};


  return (
    <div className="bg-white p-4 rounded shadow w-96 mb-6">
      <h2 className="font-semibold mb-3">Set Budget</h2>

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
        type="number"
        name="amount"
        placeholder="Amount"
        value={formData.amount}
        onChange={handleChange}
        className="border p-2 w-full mb-2 rounded"
      />

      <input
        type="month"
        name="budgetMonth"
        value={formData.budgetMonth}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <div className="flex gap-3">
        <button
          onClick={handleSave}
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

export default AddBudgetForm;
