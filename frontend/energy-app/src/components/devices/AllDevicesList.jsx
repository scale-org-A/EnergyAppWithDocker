import React from "react";
import "../../styles/AllDevicesList.css";
import { FaEdit, FaTrash } from "react-icons/fa";

const AllDevicesList = ({ devices, onEdit, onDelete }) => {
    if (!devices || devices.length === 0) return <p>No devices found.</p>;

    return (
        <table className="devices-table">
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Max Consumption</th>
                <th>User ID</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            {devices.map((device) => (
                <tr key={device.id}>
                    <td>{device.id}</td>
                    <td>{device.deviceName}</td>
                    <td>{device.maxConsumption}</td>
                    <td>{device.userId || "-"}</td>
                    <td>
                        <FaEdit
                            style={{cursor: "pointer", marginRight: "10px"}}
                            onClick={() => onEdit(device)}
                        />
                        <FaTrash
                            style={{cursor: "pointer", color: "purple"}}
                            onClick={() => onDelete(device)}
                        />
                    </td>
                </tr>
            ))}
            </tbody>
        </table>
    );
};

export default AllDevicesList;
