import React from "react";
import "../../styles/MyDevicesList.css";

const MyDevicesList = ({ devices }) => {
    if (!devices || devices.length === 0) return <p className="no-devices">No devices assigned.</p>;

    return (
        <div className="device-grid">
            {devices.map((device) => (
                <div className="device-card" key={device.id}>
                    <h3>{device.deviceName || device.device_name}</h3>
                    <p><strong>Maximum Consumption:</strong> {device.maxConsumption || device.max_consumption} W</p>
                    <p><strong>Status:</strong> {device.status || "Active"}</p>
                </div>
            ))}
        </div>
    );
};

export default MyDevicesList;
