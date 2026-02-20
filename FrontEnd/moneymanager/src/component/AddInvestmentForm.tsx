import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Props {
  onClose: () => void;
  onAdded: () => void;
}

const AddInvestmentForm: React.FC<Props> = ({
  onClose,
  onAdded,
}) => {
  const [formData, setFormData] = useState({
    type: "",
    investedAmount: "",
    currentValue: "",
    investmentDate: "",
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value,
    });
  };

  const handleSave = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.post(
        "http://localhost:8080/api/v1/investments",
        {
          type: formData.type,
          investedAmount: Number(formData.investedAmount),
          currentValue: Number(formData.currentValue),
          investmentDate: formData.investmentDate,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );
      toast.success("investment saved successfully");

      onAdded();
      onClose();
    } catch (error) {
      console.error("Error saving investment:", error);
      toast.error("Failed To Save Investment ")
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mt-6">
      <h2 className="font-semibold mb-4">Add Investment</h2>

      <select
        name="type"
        value={formData.type}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      >
        <option value="">Select Type</option>
        <option value="STOCK">Stocks</option>
        <option value="MUTUAL_FUND">Mutual Funds</option>
        <option value="FIXED_DEPOSIT">Fixed Deposit</option>
        <option value="CRYPTO">Crypto</option>
        <option value="GOLD">Gold</option>
      </select>

      <input
        type="number"
        name="investedAmount"
        placeholder="Invested Amount"
        value={formData.investedAmount}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="currentValue"
        placeholder="Current Value"
        value={formData.currentValue}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="date"
        name="investmentDate"
        value={formData.investmentDate}
        onChange={handleChange}
        className="border p-2 w-full mb-4 rounded"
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

export default AddInvestmentForm;
