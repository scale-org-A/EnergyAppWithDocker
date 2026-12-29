import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import Login from "./components/login/Login";
import AdminDashboard from "./components/admin/AdminDashboard";
import UserDashboard from "./components/user/UserDashboard";
import DailyEnergyPage from "./components/energy/DailyEnergyPage";
import MyDevicesList from "./components/devices/MyDevicesList";

function App() {
    return (
        <Router>
            <Routes>
                <Route path="/" element={<Login />} />
                <Route path="/admin" element={<AdminDashboard />} />
                <Route path="/user" element={<UserDashboard />} />
                <Route path="/dashboard/daily-energy" element={<DailyEnergyPage />} />
            </Routes>
        </Router>
    );
}

export default App;
