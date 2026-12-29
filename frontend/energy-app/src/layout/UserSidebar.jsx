import React from "react";
import { useNavigate } from "react-router-dom";
import "../styles/Sidebar.css";

const UserSidebar = ({ username, firstName, onDailyEnergyClick, onMyDevicesClick }) => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem("token");
        navigate("/");
    };

    return (
        <div className="sidebar">
            <div className="sidebar-header">
                <img src="/logo.png" alt="Logo" className="sidebar-logo"/>
                <h3>{firstName}</h3>
                <p>{username}</p>
            </div>

            <button onClick={onMyDevicesClick} className="sidebar-btn">
                <img src="/mydevices.png" className="sidebar-icon"/>
                <span>My Devices</span>
            </button>

            <button onClick={onDailyEnergyClick} className="sidebar-btn">
                <img src="/energy.png" className="sidebar-icon"/>
                <span>Daily Energy</span>
            </button>

            <div className="sidebar-footer">
                <button className="logout-btn" onClick={handleLogout}>Logout</button>
            </div>
        </div>
    );
};

export default UserSidebar;
