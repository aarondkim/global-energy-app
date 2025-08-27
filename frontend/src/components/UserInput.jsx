import { useState, useEffect } from "react";

function UserInput() {
  const [countries, setCountries] = useState([]);
  const [country, setCountry] = useState("");
  const [updateType, setUpdateType] = useState("capacity");
  const [newCapacity, setNewCapacity] = useState("");
  const [year, setYear] = useState("");
  const [newGeneration, setNewGeneration] = useState("");
  const [message, setMessage] = useState("");

  // Fetch country list from backend
  useEffect(() => {
    const fetchCountries = async () => {
      try {
        const res = await fetch("http://localhost:8080/api/countries/all");
        if (!res.ok) throw new Error("Failed to fetch countries");
        const data = await res.json();
        setCountries(data);
      } catch (err) {
        console.error("Error fetching countries:", err);
      }
    };
    fetchCountries();
  }, []);

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      let url = "";

      if (updateType === "capacity") {
        url = `http://localhost:8080/api/countries/${country}/capacity/${newCapacity}`;
      } else {
        url = `http://localhost:8080/api/countries/${country}/generation/${year}/${newGeneration}`;
      }

      const res = await fetch(url, {
        method: "PUT",
      });

      if (!res.ok) {
        throw new Error(`Update failed with status ${res.status}`);
      }

      const data = await res.json();
      setMessage("Update successful");
    } catch (err) {
      console.error(err);
      setMessage("Update failed. See console for details.");
    }
  };

  return (  
    <form onSubmit={handleSubmit} className="p-4 space-y-4">
      <div>
      <h2>Update Country Feature</h2>
        <label className="block">Country:</label>
        <select
          value={country}
          onChange={(e) => setCountry(e.target.value)}
          className="border p-1 w-full"
          required
        >
          <option value="">-- Select a country --</option>
          {countries.map((c) => (
            <option key={c.country} value={c.countryLong}>
              {c.countryLong}
            </option>
          ))}
        </select>
      </div>

      <div>
        <label className="block">Update Type:</label>
        <select
          value={updateType}
          onChange={(e) => setUpdateType(e.target.value)}
          className="border p-1 w-full"
        >
          <option value="capacity">Capacity</option>
          <option value="generation">Generation</option>
        </select>
      </div>

      {updateType === "capacity" && (
        <div>
          <label className="block">New Capacity (MW):</label>
          <input
            type="number"
            value={newCapacity}
            onChange={(e) => setNewCapacity(e.target.value)}
            className="border p-1 w-full"
            required
          />
        </div>
      )}

      {updateType === "generation" && (
        <>
          <div>
            <label className="block">Year:</label>
            <input
              type="number"
              value={year}
              onChange={(e) => setYear(e.target.value)}
              className="border p-1 w-full"
              required
            />
          </div>
          <div>
            <label className="block">New Generation (GWH):</label>
            <input
              type="number"
              value={newGeneration}
              onChange={(e) => setNewGeneration(e.target.value)}
              className="border p-1 w-full"
              required
            />
          </div>
        </>
      )}

      <button
        type="submit"
        className="bg-blue-500 text-white px-4 py-2 rounded hover:bg-blue-600"
      >
        Submit
      </button>

      {message && <p className="mt-2">{message}</p>}
    </form>
  );
}

export default UserInput;