import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

export interface Income {
  id: number;
  amount: number;
  source: string;
  incomeDate: string;   // yyyy-MM-dd
  createdAt?: string;
}

interface Props {
  income: Income;
  onClose: () => void;
  onUpdated: () => void; // parent will refresh list
}

const UpdateIncomeForm: React.FC<Props> = ({ income, onClose, onUpdated }) => {
  const [formData, setFormData] = useState<Income>(income);
  const [saving, setSaving] = useState(false);

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement>
  ) => {
    const { name, value } = e.target;
    setFormData(prev => ({
      ...prev,
      [name]: name === "amount" ? Number(value) : value,
    }));
  };

  const handleUpdate = async () => {
    try {
      setSaving(true);
      const token = localStorage.getItem("token");

      await axios.put(
        `http://localhost:8080/api/v1/income/${formData.id}`,
        {
          amount: formData.amount,
          source: formData.source,
          incomeDate: formData.incomeDate,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`, // NOTE the space
          },
        }
      );

      toast.success("Income Updated Successfully");
      onUpdated(); // refresh table
      onClose();   // close form
    } catch (err) {
      console.error("Error updating income:", err);
      toast.error("Failed To Update Income");
    } finally {
      setSaving(false);
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mt-6">
      <h2 className="font-semibold mb-4">Update Income</h2>

      <input
        type="number"
        name="amount"
        value={formData.amount}
        onChange={handleChange}
        placeholder="Amount"
        className="border p-2 w-full mb-2 rounded"
      />

      <input
        type="text"
        name="source"
        value={formData.source}
        onChange={handleChange}
        placeholder="Source"
        className="border p-2 w-full mb-2 rounded"
      />

      <input
        type="date"
        name="incomeDate"
        value={formData.incomeDate}
        onChange={handleChange}
        className="border p-2 w-full mb-4 rounded"
      />

      <div className="flex gap-3">
        <button
          onClick={handleUpdate}
          disabled={saving}
          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 disabled:opacity-60"
        >
          {saving ? "Updating..." : "Update"}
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

export default UpdateIncomeForm;
