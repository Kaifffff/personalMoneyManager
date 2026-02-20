import { useState } from "react";
import axios from "axios";
import { toast } from "react-toastify";

interface SavingsGoal {
  id: number;
  name: string;
  targetAmount: number;
  currentAmount: number;
  deadline: string;
}

interface Props {
  goal: SavingsGoal;
  onClose: () => void;
  onUpdated: () => void;
}

const UpdateSavingsGoalForm: React.FC<Props> = ({
  goal,
  onClose,
  onUpdated,
}) => {
  const [formData, setFormData] = useState({
    name: goal.name,
    targetAmount: goal.targetAmount,
    currentAmount: goal.currentAmount,
    deadline: goal.deadline,
  });

  const handleChange = (e: React.ChangeEvent<HTMLInputElement>) => {
    setFormData({
      ...formData,
      [e.target.name]:
        e.target.name === "targetAmount" ||
        e.target.name === "currentAmount"
          ? Number(e.target.value)
          : e.target.value,
    });
  };

  const handleUpdate = async () => {
    try {
      const token = localStorage.getItem("token");

      await axios.put(
        `http://localhost:8080/api/v1/savings-goals/${goal.id}`,
        formData,
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      toast.success("Goal Updated Successfully");
      onUpdated();
      onClose();
    } catch (error) {
      console.error("Error updating goal:", error);
      toast.error("Failed To Update Goal");
    }
  };

  return (
    <div className="bg-white p-5 rounded shadow w-96 mb-6">
      <h2 className="font-semibold mb-4">Edit Savings Goal</h2>

      <input
        type="text"
        name="name"
        value={formData.name}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="targetAmount"
        value={formData.targetAmount}
        onChange={handleChange}
        className="border p-2 w-full mb-3 rounded"
      />

      <input
        type="number"
        name="currentAmount"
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

export default UpdateSavingsGoalForm;
