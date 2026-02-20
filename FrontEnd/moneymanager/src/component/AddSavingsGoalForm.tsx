import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface Props {
  onClose: () => void;
  onAdded: () => void;
}

const AddSavingsGoalForm: React.FC<Props> = ({ onClose, onAdded }) => {
  const [formData, setFormData] = useState({
    name: "",
    targetAmount: "",
    currentAmount: "",
    deadline: "",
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
        "http://localhost:8080/api/v1/savings-goals",
        {
          name: formData.name,
          targetAmount: Number(formData.targetAmount),
          currentAmount: Number(formData.currentAmount || 0),
          deadline: formData.deadline,
        },
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      toast.success("Goal Saved Successfully");
      onAdded();   // refresh list
      onClose();   // close form
    } catch (error) {
      console.error("Error creating goal:", error);
      toast.error("Failed To Create Goal");
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mb-6">
      <h2 className="font-semibold mb-4">Create Savings Goal</h2>

      <input
        type="text"
        name="name"
        placeholder="Goal Name"
        value={formData.name}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="targetAmount"
        placeholder="Target Amount"
        value={formData.targetAmount}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="currentAmount"
        placeholder="Current Amount"
        value={formData.currentAmount}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="date"
        name="deadline"
        value={formData.deadline}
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

export default AddSavingsGoalForm;
