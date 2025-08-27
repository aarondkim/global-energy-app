import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import Map from './components/Map'
import FuelPieChart from "./components/FuelPieChart";
import CountriesTable from './components/CountriesTable';
import GenerationLineChart from './components/GenerationLineChart';
import UserInput from './components/UserInput';

import './App.css'

function App() {
  const [count, setCount] = useState(0)

  return (
    <div>
    <h1>Global Energy Plants</h1>
    <Map />
    <CountriesTable />
    <GenerationLineChart />
    <FuelPieChart />
    <UserInput />
  </div>
  );
}
export default App
