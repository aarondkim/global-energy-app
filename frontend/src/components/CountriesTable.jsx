import { useEffect, useState } from "react";

function CountriesTable() {
  const [countries, setCountries] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/countries/top25")
      .then((res) => res.json())
      .then((data) => setCountries(data))
      .catch(console.error);
  }, []);

  return (
    <div style={{ padding: "20px" }}>
      <h2>Top 25 Countries by Generating Capacity</h2>
      <table style={{ borderCollapse: "collapse", width: "100%" }}>
        <thead>
          <tr>
            <th style={{ border: "1px solid #ddd", padding: "8px" }}>#</th>
            <th style={{ border: "1px solid #ddd", padding: "8px" }}>Country</th>
            <th style={{ border: "1px solid #ddd", padding: "8px" }}>Capacity (MW)</th>
          </tr>
        </thead>
        <tbody>
          {countries.map((country, index) => (
            <tr key={country.country}>
              <td style={{ border: "1px solid #ddd", padding: "8px" }}>{index + 1}</td>
              <td style={{ border: "1px solid #ddd", padding: "8px" }}>{country.countryLong}</td>
              <td style={{ border: "1px solid #ddd", padding: "8px" }}>{country.capacity.toLocaleString()}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default CountriesTable;
