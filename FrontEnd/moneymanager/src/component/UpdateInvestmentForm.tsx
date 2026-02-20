import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Investment {
  id: number;
  type: string;
  investedAmount: number;
  currentValue: number;
  investmentDate: string;
}

interface Props {
  investment: Investment;
  onClose: () => void;
  onUpdated: () => void;
}

const UpdateInvestmentForm: React.FC<Props> = ({
  investment,
  onClose,
  onUpdated,
}) => {
  const [formData, setFormData] = useState({
    type: investment.type,
    investedAmount: investment.investedAmount,
    currentValue: investment.currentValue,
    investmentDate: investment.investmentDate,
  });

  const handleChange = (
    e: React.ChangeEvent<HTMLInputElement | HTMLSelectElement>
  ) => {
    setFormData({
      ...formData,
      [e.target.name]:
        e.target.name === "investedAmount" ||
        e.target.name === "currentValue"
          ? Number(e.target.value)
          : e.target.value,
    });
  };

  const handleUpdate = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.put(
        `http://localhost:8080/api/v1/investments/${investment.id}`,
        formData,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );
      toast.success("Investment Updated Successfully");
      onUpdated();
      onClose();
    } catch (error) {
      console.error("Error updating investment:", error);
      toast.error("Update Failed");
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mt-6">
      <h2 className="font-semibold mb-4">Edit Investment</h2>

      <select
        name="type"
        value={formData.type}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      >
        <option value="STOCK">Stocks</option>
        <option value="MUTUAL_FUND">Mutual Fund</option>
        <option value="FIXED_DEPOSIT">Fixed Deposit</option>
        <option value="CRYPTO">Crypto</option>
        <option value="GOLD">Gold</option>
      </select>

      <input
        type="number"
        name="investedAmount"
        value={formData.investedAmount}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="currentValue"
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
          onClick={handleUpdate}
          className="bg-blue-600 text-white px-4 py-2 rounded"
        >
          Update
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

export default UpdateInvestmentForm;
