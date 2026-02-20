import React, { useEffect, useState } from "react";
import axios from "axios";
import SummaryCard from "../component/SummaryCard";

interface BudgetUsage {
  id: number;
  category: string;
  budget: number;
  spent: number;
  exceeded: boolean;
}

interface SavingsGoal {
  id: number;
  name: string;
  progress: number;
  targetAmount: number;
  currentAmount: number;
  deadline: string;
  status: "ACTIVE" | "COMPLETED";
}

interface RecentActivity {
  type: "INCOME" | "EXPENSE";
  title: string;
  amount: number;
  date: string;
}

interface DashboardData {
  totalIncome: number;
  totalExpenses: number;
  netSavings: number;
  budgets: BudgetUsage[];
  savingsGoals: SavingsGoal[];
  recentActivities: RecentActivity[];
}

const Dashboard: React.FC = () => {
  const [data, setData] = useState<DashboardData | null>(null);

  useEffect(() => {
    const token = localStorage.getItem("token");

    axios
      .get("http://localhost:8080/api/v1/dashboard", {
        headers: { Authorization: `Bearer ${token}` },
      })
      .then((res) => setData(res.data))
      .catch((err) => console.error(err));
  }, []);

  if (!data) return <div className="p-6">Loading...</div>;

  return (
    <div className="space-y-6">

      {/* Summary Cards */}
      <div className="grid grid-cols-3 gap-6">
        <SummaryCard
          title="Total Income"
          value={`₹${data.totalIncome.toFixed(2)}`}
          color="text-green-600"
        />

        <SummaryCard
          title="Total Expenses"
          value={`₹${data.totalExpenses.toFixed(2)}`}
          color="text-red-600"
        />

        <SummaryCard
          title="Net Savings"
          value={`₹${data.netSavings.toFixed(2)}`}
          color="text-green-600"
        />
      </div>

      {/* Budget + Savings */}
      <div className="grid grid-cols-2 gap-6">

        {/* Budget Overview */}
        <div className="bg-white p-5 rounded shadow">
          <h2 className="font-semibold mb-4">Budget Overview</h2>

          {data.budgets.map((budget) => {
            const percentage =
              budget.budget > 0
                ? (budget.spent / budget.budget) * 100
                : 0;

            return (
              <div key={budget.id} className="mb-4">
                <div className="flex justify-between text-sm">
                  <span>{budget.category}</span>
                  <span>
                    ₹{budget.spent} / ₹{budget.budget}
                  </span>
                </div>

                <div className="w-full bg-gray-200 h-2 rounded mt-1">
                  <div
                    className={`h-2 rounded ${
                      budget.exceeded
                        ? "bg-red-500"
                        : "bg-green-500"
                    }`}
                    style={{
                      width: `${Math.min(percentage, 100)}%`,
                    }}
                  />
                </div>

                <p
                  className={`text-xs mt-1 ${
                    budget.exceeded
                      ? "text-red-500"
                      : "text-green-600"
                  }`}
                >
                  {budget.exceeded
                    ? "Overspent"
                    : "Within budget"}
                </p>
              </div>
            );
          })}
        </div>

        {/* Savings Goals */}
        <div className="bg-white p-5 rounded shadow">
          <h2 className="font-semibold mb-4">Savings Goals</h2>

          {data.savingsGoals.map((goal) => (
            <div key={goal.id} className="mb-4">

              <div className="flex justify-between text-sm">
                <span>{goal.name}</span>
                <span>{goal.progress}%</span>
              </div>

              <div className="w-full bg-gray-200 h-2 rounded mt-1">
                <div
                  className="bg-blue-600 h-2 rounded"
                  style={{ width: `${goal.progress}%` }}
                />
              </div>

              <p className="text-xs text-gray-500 mt-1">
                ₹{goal.currentAmount} / ₹{goal.targetAmount}
              </p>

            </div>
          ))}
        </div>
      </div>

      {/* Recent Activity */}
      <div className="bg-white p-5 rounded shadow">
        <h2 className="font-semibold mb-4">Recent Activity</h2>

        {data.recentActivities.map((activity, index) => (
          <div
            key={index}
            className="flex justify-between border-b py-2 text-sm"
          >
            <div>
              <p className="font-medium">{activity.title}</p>
              <p className="text-gray-500">
                {new Date(activity.date).toLocaleDateString()}
              </p>
            </div>

            <span
              className={
                activity.type === "EXPENSE"
                  ? "text-red-500"
                  : "text-green-600"
              }
            >
              {activity.type === "EXPENSE" ? "-" : "+"}₹
              {activity.amount.toFixed(2)}
            </span>
          </div>
        ))}
      </div>
    </div>
  );
};

export default Dashboard;



