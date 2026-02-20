import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Props {
  onClose: () => void;
  onAdded: () => void;
}

const AddIncomeForm: React.FC<Props> = ({ onClose, onAdded }) => {
  const [formData, setFormData] = useState({
    amount: "",
    source: "",
    incomeDate: "",
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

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
            Authorization: `Bearer ${token}`, // space important
          },
        }
      );

      toast.success("Income Added Successfully");

      onAdded();  // refresh list
      onClose();  // close form
    } catch (error) {
      console.error("Error adding income:", error);
      toast.error("Failed To add Income");
    }
  };

  return (
    <div className="bg-white p-4 rounded shadow w-96 mb-6">
      <h2 className="font-semibold mb-3">Add Income</h2>

      <input
        type="number"
        name="amount"
        placeholder="Amount"
        value={formData.amount}
        onChange={handleChange}
        className="border p-2 w-full mb-2 rounded"
      />

      <input
        type="text"
        name="source"
        placeholder="Source"
        value={formData.source}
        onChange={handleChange}
        className="border p-2 w-full mb-2 rounded"
      />

      <input
        type="date"
        name="incomeDate"
        value={formData.incomeDate}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <div className="flex gap-3">
        <button
          onClick={handleAddIncome}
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

export default AddIncomeForm;
