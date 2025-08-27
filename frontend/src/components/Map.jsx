import { MapContainer, TileLayer, Circle, Tooltip } from "react-leaflet";
import { useEffect, useState } from "react";

function PlantMap() {
  const [plants, setPlants] = useState([]);

  useEffect(() => {
    fetch("http://localhost:8080/api/plants/map")
      .then((res) => res.json())
      .then((data) => {
        console.log("Fetched plants:", data);
        setPlants(data);
      })
      .catch(console.error);
  }, []);

  const fuelColors = {
    Coal: "black",
    Gas: "orange",
    Oil: "brown",
    Hydro: "blue",
    Nuclear: "purple",
    Solar: "yellow",
    Wind: "green",
    Other: "gray",
  };

  const getRadiusMeters = (capacity) => {
    const scaleFactor = 200; // tweak
    return Math.sqrt(capacity) * scaleFactor;
  };
  
  

  return (
    <MapContainer
      center={[20, 0]}
      zoom={2}
      style={{ height: "70vh", width: "100%" }}
    >
      <TileLayer
        url="https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png"
        attribution="&copy; OpenStreetMap contributors"
      />

      {plants.map((plant) => (
        <Circle
        key={plant.key}
        center={[plant.latitude, plant.longitude]}
        radius={getRadiusMeters(plant.capacity)} // meters
        pathOptions={{
          fillColor: fuelColors[plant.primaryFuel] || "gray",
          fillOpacity: 0.6,
          color: fuelColors[plant.primaryFuel] || "gray",
        }}
      >
        <Tooltip>
          <div>
            <strong>{plant.name}</strong>
            <br />
            Country: {plant.country}
            <br />
            Fuel: {plant.primaryFuel}
            <br />
            Capacity: {plant.capacity} MW
          </div>
        </Tooltip>
      </Circle>
      
      ))}
    </MapContainer>
  );
}

export default PlantMap;
