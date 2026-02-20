/* Summary Card Component */
interface CardProps {
  title: string;
  value: string;
  color: string;
}

const SummaryCard: React.FC<CardProps> = ({ title, value, color }) => {
  return (
    <div className="bg-white rounded shadow p-5">
      <p className="text-sm text-gray-500">{title}</p>
      <h2 className={`text-xl font-bold mt-1 ${color}`}>
        {value}
      </h2>
    </div>
  );
};

export default SummaryCard;