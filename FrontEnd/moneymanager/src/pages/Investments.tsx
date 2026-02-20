import { useEffect, useState } from "react";
import axios from "axios";
import AddInvestmentForm from "../component/AddInvestmentForm";
import { toast } from "react-toastify";
import UpdateInvestmentForm from "../component/UpdateInvestmentForm";
import Modal from "../component/Modal";

interface Investment {
  id: number;
  type: string;
  investedAmount: number;
  currentValue: number;
  investmentDate: string;
  gainOrLoss: number;
}

const Investments = () => {
  const [investments, setInvestments] = useState<Investment[]>([]);
  const [showForm, setShowForm] = useState(false);
  const [editingInvestment, setEditingInvestment] = useState<Investment | null>(null);


  const fetchInvestments = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await axios.get(
        "http://localhost:8080/api/v1/investments",
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setInvestments(response.data);
    } catch (error) {
      console.error("Error fetching investments:", error);
      toast.error("Error Fetching Investment");
    }
  };

  useEffect(() => {
    fetchInvestments();
  }, []);

  // Summary calculations
  const totalInvested = investments.reduce(
    (sum, inv) => sum + (inv.investedAmount || 0),
    0
  );

  const totalCurrent = investments.reduce(
    (sum, inv) => sum + (inv.currentValue || 0),
    0
  );

  const totalGainLoss = totalCurrent - totalInvested;
  const gainPercent =
    totalInvested > 0 ? (totalGainLoss / totalInvested) * 100 : 0;

  return (
    <div>

      {/* Header */}
      <div className="flex justify-between items-center mb-6">
        <h1 className="text-xl font-semibold">Investments</h1>

        <button
          onClick={() => {
  setEditingInvestment(null);
  setShowForm(true);
}}

          className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
        >
          Add Investment
        </button>
      </div>

      {/* Summary Cards */}
      <div className="grid grid-cols-3 gap-6 mb-6">
        <div className="bg-white p-5 rounded shadow">
          <p className="text-gray-500 text-sm">Total Invested</p>
          <h2 className="text-xl font-bold">
            ₹{totalInvested.toFixed(2)}
          </h2>
        </div>

        <div className="bg-white p-5 rounded shadow">
          <p className="text-gray-500 text-sm">Current Value</p>
          <h2 className="text-xl font-bold">
            ₹{totalCurrent.toFixed(2)}
          </h2>
        </div>

        <div className="bg-white p-5 rounded shadow">
          <p className="text-gray-500 text-sm">Total Gain/Loss</p>
          <h2
            className={`text-xl font-bold ${
              totalGainLoss >= 0 ? "text-green-600" : "text-red-600"
            }`}
          >
            {totalGainLoss >= 0 ? "+" : "-"}₹
            {Math.abs(totalGainLoss).toFixed(2)} (
            {gainPercent.toFixed(1)}%)
          </h2>
        </div>
      </div>

      {/* Table */}
      <div className="bg-white rounded shadow overflow-x-auto">
        <table className="w-full text-sm">

          <thead className="bg-gray-100 text-gray-600">
            <tr>
              <th className="p-3 text-left">INVESTMENT TYPE</th>
              <th className="p-3 text-left">INVESTED AMOUNT</th>
              <th className="p-3 text-left">CURRENT VALUE</th>
              <th className="p-3 text-left">GAIN / LOSS</th>
              <th className="p-3 text-left">INVESTMENT DATE</th>
              <th className="p-3 text-left">ACTIONS</th>
            </tr>
          </thead>

          <tbody>
            {investments.map((inv) => {
              const gain = inv.gainOrLoss ?? 0;
              const percent =
                inv.investedAmount > 0
                  ? (gain / inv.investedAmount) * 100
                  : 0;

              return (
                <tr key={inv.id} className="border-t hover:bg-gray-50">

                  <td className="p-3">{inv.type}</td>

                  <td className="p-3">
                    ₹{inv.investedAmount.toFixed(2)}
                  </td>

                  <td className="p-3">
                    ₹{inv.currentValue.toFixed(2)}
                  </td>

                  <td
                    className={`p-3 font-medium ${
                      gain >= 0
                        ? "text-green-600"
                        : "text-red-600"
                    }`}
                  >
                    {gain >= 0 ? "+" : "-"}₹
                    {Math.abs(gain).toFixed(2)} (
                    {percent.toFixed(1)}%)
                  </td>

                  <td className="p-3">
                    {new Date(inv.investmentDate).toLocaleDateString()}
                  </td>

                  <td className="p-3">
                    <button
                      onClick={() => {
  setShowForm(false);
  setEditingInvestment(inv);
}}

                      className="px-3 py-1 border rounded text-sm hover:bg-gray-100"
                     >
                     Edit
                    </button>

                  </td>

                </tr>
              );
            })}
          </tbody>

        </table>
      </div>

      {/* Add Form */}
     {showForm && (
  <Modal onClose={() => setShowForm(false)}>
    <AddInvestmentForm
      onClose={() => setShowForm(false)}
      onAdded={fetchInvestments}
    />
  </Modal>
)}

{editingInvestment && (
  <Modal onClose={() => setEditingInvestment(null)}>
    <UpdateInvestmentForm
      investment={editingInvestment}
      onClose={() => setEditingInvestment(null)}
      onUpdated={fetchInvestments}
    />
  </Modal>
)}


    </div>
  );
};

export default Investments;
