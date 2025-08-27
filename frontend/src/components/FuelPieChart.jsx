import { useEffect, useState } from "react";
import { PieChart, Pie, Cell, Tooltip, Legend } from "recharts";

function FuelPieChart() {
  const [fuelData, setFuelData] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/plants/fuel-share")
      .then((res) => res.json())
      .then((data) => {
        // Combine fuels with <3% into "Other"
        const majorFuels = [];
        let otherPercentage = 0;
        let otherCapacity = 0;

        data.forEach((entry) => {
          if (entry.percentage < 3) {
            otherPercentage += entry.percentage;
            otherCapacity += entry.totalCapacity;
          } else {
            majorFuels.push(entry);
          }
        });

        if (otherPercentage > 0) {
          majorFuels.push({
            primaryFuel: "Other",
            percentage: otherPercentage,
            totalCapacity: otherCapacity,
          });
        }

        setFuelData(majorFuels);
      })
      .catch(console.error);
  }, []);

  const fuelColors = {
    Coal: "#000000",
    Gas: "#FFA500",
    Oil: "#8B4513",
    Hydro: "#1E90FF",
    Nuclear: "#800080",
    Solar: "#FFD700",
    Wind: "#32CD32",
    Other: "#808080",
  };

  return (
    <div style={{ textAlign: "center" }}>
      <h2>Global Generating Capacity by Primary Fuel</h2>
      <PieChart width={500} height={400}>
        <Pie
          data={fuelData}
          dataKey="percentage"
          nameKey="primaryFuel"
          cx="50%"
          cy="50%"
          outerRadius={120}
          fill="#8884d8"
          label={(entry) => `${entry.primaryFuel} (${entry.percentage.toFixed(1)}%)`}
        >
          {fuelData.map((entry) => (
            <Cell
              key={entry.primaryFuel}
              fill={fuelColors[entry.primaryFuel] || "#888888"}
            />
          ))}
        </Pie>
        <Tooltip
          formatter={(value, name, props) =>
            [`${value.toFixed(1)}%`, props.payload.primaryFuel]
          }
        />
        <Legend />
      </PieChart>
    </div>
  );
}

export default FuelPieChart;
