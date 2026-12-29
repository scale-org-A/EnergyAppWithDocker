import React from "react";
import { useNavigate } from "react-router-dom";
import "../styles/Sidebar.css";
const Sidebar = ({ username, name, onUsersClick, onDevicesClick, onMyDevicesClick, onDailyEnergyClick }) => {
    const navigate = useNavigate();

    const handleLogout = () => {
        localStorage.removeItem("token");
        navigate("/");
    };

    return (
        <div className="sidebar">
            <div className="sidebar-header">
                <img src="/logo.png" alt="Logo" className="sidebar-logo"/>
                <h3>{name}</h3>
                <p>@{username}</p>
            </div>

            <div className="sidebar-menu">
                <button onClick={onUsersClick} className="sidebar-btn">
                    <img src="/users.png" alt="Users" className="sidebar-icon"/>
                    <span>Users</span>
                </button>
                <button onClick={onDevicesClick} className="sidebar-btn">
                    <img src="/device.png" alt="Devices" className="sidebar-icon"/>
                    <span>Devices</span>
                </button>
                <button onClick={onMyDevicesClick} className="sidebar-btn">
                    <img src="/mydevices.png" alt="Devices" className="sidebar-icon"/>
                    <span>My Devices</span>
                </button>
                <button onClick={onDailyEnergyClick} className="sidebar-btn">
                    <img src="/energy.png" alt="Energy" className="sidebar-icon"/>
                    <span>Daily Energy</span>
                </button>
            </div>
            <div className="sidebar-footer">
                <button className="logout-btn" onClick={handleLogout}>Logout</button>
            </div>
        </div>
    );
};

export default Sidebar;
