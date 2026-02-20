import { useEffect, useState } from "react";
import axios from "axios";
import AddSavingsGoalForm from "../component/AddSavingsGoalForm";
import UpdateSavingsGoalForm from "../component/UpdateSavingsGoalForm";
import { toast } from "react-toastify";
import Swal from "sweetalert2";
import Modal from "../component/Modal";

interface SavingsGoal {
  id: number;
  name: string;
  targetAmount: number;
  currentAmount: number;
  progress: number; // percentage from backend
  deadline: string;
  status: "ACTIVE" | "COMPLETED";
  createdAt: string;
}

const SavingsGoals = () => {
  const [goals, setGoals] = useState<SavingsGoal[]>([]);
  const [showForm, setShowForm] = useState(false);
  const [selectedGoal, setSelectedGoal] = useState<SavingsGoal | null>(null);



  const fetchGoals = async () => {
    try {
      const token = localStorage.getItem("token");

      const response = await axios.get(
        "http://localhost:8080/api/v1/savings-goals",
        {
          headers: {
            Authorization: `Bearer ${token}`,
          },
        }
      );

      setGoals(response.data);
    } catch (error) {
      console.error("Error fetching savings goals:", error);
      toast.error("Error Fetching Savings Goals")
    }
  };

  const deleteGoal = async (id: number) => {

  const result = await Swal.fire({
    title: "Delete goal?",
    text: "This savings goal will be permanently deleted.",
    icon: "warning",
    showCancelButton: true,
    confirmButtonColor: "#d33",
    cancelButtonColor: "#3085d6",
    confirmButtonText: "Yes, delete it",
  });

  if (!result.isConfirmed) return;

  try {
    const token = localStorage.getItem("token");

    await axios.delete(
      `http://localhost:8080/api/v1/savings-goals/${id}`,
      {
        headers: {
          Authorization: `Bearer ${token}`, // fixed
        },
      }
    );

    toast.success("Savings goal deleted successfully");

    // update UI
    setGoals((prev) => prev.filter((g) => g.id !== id));

  } catch (error) {
    console.error("Delete failed:", error);
    toast.error("Failed to delete savings goal");
  }
};

  useEffect(() => {
    fetchGoals();
  }, []);

  return (
    <div>
      {/* Header */}
      <div className="flex justify-between items-center mb-8">
        <h1 className="text-xl font-semibold">Savings Goals</h1>

        <button
        onClick={() => {
  setSelectedGoal(null);
  setShowForm(true);
}}

         className="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700"
          >
           Create Goal
        </button>

      </div>

   


      {/* Cards Grid */}
      <div className="grid grid-cols-3 gap-4">
        {goals.map((goal) => {
          const percentage = goal.progress ?? 0;
          const isCompleted = goal.status === "COMPLETED";

          return (
            <div
              key={goal.id}
              className={`p-5 rounded shadow border ${
                isCompleted
                  ? "bg-green-50 border-green-200"
                  : "bg-white"
              }`}
            >
              {/* Title */}
              <h2 className="font-semibold text-lg mb-1">
                {goal.name}
              </h2>

              {/* Deadline */}
              <p className="text-sm text-gray-500 mb-3">
                {isCompleted
                  ? `Completed: ${new Date(goal.deadline).toLocaleDateString()}`
                  : `Target: ${new Date(goal.deadline).toLocaleDateString()}`}
              </p>

              {/* Amount Info */}
              <div className="flex justify-between text-sm mb-2">
                <span>
                  Target: ${goal.targetAmount.toFixed(2)}
                </span>
                <span className="font-medium">
                  Current: ${goal.currentAmount.toFixed(2)}
                </span>
              </div>

              {/* Progress Bar */}
              <div className="w-full bg-gray-200 h-2 rounded mb-2">
                <div
                  className="h-2 rounded bg-blue-600"
                  style={{ width: `${Math.min(percentage, 100)}%` }}
                />
              </div>

              {/* Status */}
              <p
                className={`text-sm mb-4 ${
                  isCompleted
                    ? "text-green-600"
                    : "text-blue-600"
                }`}
              >
                {isCompleted
                  ? "Congratulations! Goal reached!"
                  : `${percentage.toFixed(0)}% Complete - Active`}
              </p>

              {/* Actions */}
              <div className="flex gap-2">
                {/* {!isCompleted && (
                  <button className="px-3 py-1 border rounded text-sm hover:bg-gray-100">
                    Update Progress
                  </button>
                )} */}

                <button
                     onClick={() => {
  setShowForm(false);
  setSelectedGoal(goal);
}}

                    className="px-3 py-1 border rounded text-sm hover:bg-gray-100"
                    >
                     Edit
                 </button>


                <button
                  onClick={() => deleteGoal(goal.id)}
                  className="px-3 py-1 bg-red-100 text-red-600 rounded text-sm hover:bg-red-200"
                >
                  Delete
                </button>
              </div>
            </div>
          );
        })}
      </div>

      {showForm && (
  <Modal onClose={() => setShowForm(false)}>
    <AddSavingsGoalForm
      onClose={() => setShowForm(false)}
      onAdded={fetchGoals}
    />
  </Modal>
)}

{selectedGoal && (
  <Modal onClose={() => setSelectedGoal(null)}>
    <UpdateSavingsGoalForm
      goal={selectedGoal}
      onClose={() => setSelectedGoal(null)}
      onUpdated={fetchGoals}
    />
  </Modal>
)}


    </div>
  );
};

export default SavingsGoals;
