import React, { useEffect, useState } from "react";
import MyDevicesList from "../devices/MyDevicesList";
import UserSidebar from "../../layout/UserSidebar";
import "../../styles/UserDashboard.css";
import DailyEnergyPage from "../energy/DailyEnergyPage";

const UserDashboard = () => {
    const [devices, setDevices] = useState([]);
    const [selectedDevice, setSelectedDevice] = useState(null);
    const [userInfo, setUserInfo] = useState({ username: "", name: "" });
    const [view, setView] = useState("myDevices");

    useEffect(() => {
        const token = localStorage.getItem("token");

        if (token) {
            const payload = JSON.parse(atob(token.split(".")[1]));
            console.log("Decoded token:", payload);

            const firstName = payload.firstName || payload.name?.split(" ")[0] || "User";
            setUserInfo({ username: payload.sub, firstName });
        }

        fetch("http://localhost/device-microservices/api/devices/my", {
            headers: { Authorization: `Bearer ${token}` },
        })
            .then((res) => res.json())
            .then((data) => {
                setDevices(data);
                if (data.length > 0) {
                    setSelectedDevice(data[0].id);
                }
            });
    }, []);

    return (
        <div className="user-dashboard">
            <UserSidebar
                username={userInfo.username}
                firstName={userInfo.firstName}
                onMyDevicesClick={() => setView("myDevices")}
                onDailyEnergyClick={() => setView("dailyEnergy")}
            />

            <div className="user-content">
                {view === "myDevices" && (
                    <>
                        <h2>My Devices</h2>
                        <MyDevicesList devices={devices} />
                    </>
                )}

                {view === "dailyEnergy" && (
                    <>
                        <h2>Daily Energy</h2>
                        <DailyEnergyPage />
                    </>
                )}
            </div>
        </div>
    );
};

export default UserDashboard;