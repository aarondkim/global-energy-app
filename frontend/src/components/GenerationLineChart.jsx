import { useEffect, useState } from "react";
import {
  LineChart,
  Line,
  XAxis,
  YAxis,
  CartesianGrid,
  Tooltip,
  Legend,
  ResponsiveContainer,
  Label
} from "recharts";

function GenerationLineChart() {
  const [countries, setCountries] = useState([]);
  const [selectedCountries, setSelectedCountries] = useState([]);
  const [chartData, setChartData] = useState([]);

  // Years to plot
  const years = [2013, 2014, 2015, 2016, 2017, 2018, 2019];

  useEffect(() => {
    fetch("http://localhost:8080/api/countries/all") // endpoint returning all countries
      .then((res) => res.json())
      .then((data) => setCountries(data))
      .catch(console.error);
  }, []);

  useEffect(() => {
    if (selectedCountries.length === 0) {
      setChartData([]);
      return;
    }

    // Build chart data by year
    const data = years.map((year) => {
      const yearObj = { year: year.toString() };

      selectedCountries.forEach((country) => {
        // Use real generation if exists, else estimated, else null
        const gen =
          country[`generation${year}`] ??
          country[`estGeneration${year}`] ??
          null;
        yearObj[country.countryLong] = gen;
      });

      return yearObj;
    });

    setChartData(data);
  }, [selectedCountries]);

  const handleCountryChange = (e) => {
    const country = countries.find((c) => c.country === e.target.value);
    if (!country) return;

    setSelectedCountries((prev) => {
      if (prev.find((c) => c.country === country.country)) return prev; // already selected
      if (prev.length === 2) return [prev[1], country]; // replace oldest
      return [...prev, country];
    });
  };

  const colors = ["#8884d8", "#82ca9d"];

  return (
    <div style={{ padding: "20px" }}>
      <h2>Electricity Generation Over Time</h2>

      {/* Country selector */}
      <select onChange={handleCountryChange} value="">
        <option value="">Select country</option>
        {countries.map((c) => (
          <option key={c.country} value={c.country}>
            {c.countryLong}
          </option>
        ))}
      </select>

      {/* Line chart */}
      <ResponsiveContainer width="100%" height={400}>
        <LineChart data={chartData} margin={{ top: 20, right: 30, left: 20, bottom: 20 }}>
          <CartesianGrid strokeDasharray="3 3" />
          <XAxis dataKey="year" />
          <Label value="Year" offset={0} position="insideBottom" />
          <YAxis />
          <Label value="Gigawatt-Hours" angle={-90} position="insideLeft" />
          <Tooltip />
          <Legend />
          {selectedCountries.map((c, idx) => (
            <Line
              key={c.country}
              type="monotone"
              dataKey={c.countryLong}
              stroke={colors[idx % colors.length]}
              connectNulls={false}
            />
          ))}
        </LineChart>
      </ResponsiveContainer>
    </div>
  );
}

export default GenerationLineChart;
