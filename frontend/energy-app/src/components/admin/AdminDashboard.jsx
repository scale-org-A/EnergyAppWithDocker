import React, { useEffect, useState } from "react";
import Sidebar from "../../layout/Sidebar";
import UserList from "../users/UserList";
import AllDevicesList from "../devices/AllDevicesList";
import MyDevicesList from "../devices/MyDevicesList";
import "../../styles/AdminDashboard.css";
import DeviceForm from "../forms/DeviceForm";
import UserForm from "../forms/UserForm";
import DailyEnergyPage from "../energy/DailyEnergyPage";

const AdminDashboard = () => {
    const [view, setView] = useState("users");
    const [users, setUsers] = useState([]);
    const [devices, setDevices] = useState([]);
    const [myDevices, setMyDevices] = useState([]);
    const [adminInfo, setAdminInfo] = useState({ username: "", name: "" });
    const [selectedUser, setSelectedUser] = useState(null);
    const [selectedDevice, setSelectedDevice] = useState(null);
    const [isModalOpen, setIsModalOpen] = useState(false);
    const [isAddModalOpen, setIsAddModalOpen] = useState(false);

    useEffect(() => {
        const token = localStorage.getItem("token");
        if (token) {
            const payload = JSON.parse(atob(token.split(".")[1]));
            setAdminInfo({ username: payload.sub, name: payload.name || "Admin" });
        }
    }, []);

    const fetchUsers = async () => {
        const token = localStorage.getItem("token");
        console.log(token);
        const res = await fetch("http://localhost/user-microservices/api/users", {
            headers: {
                "Authorization": `Bearer ${token}`,
                "Content-Type": "application/json"
            }
        });
        if (!res.ok) {
            const text = await res.text();
            console.error("Fetch failed:", text);
            return;
        }
        const data = await res.json();
        setUsers(data);
    };

    const fetchDevices = async () => {
        const token = localStorage.getItem("token");
        const res = await fetch("http://localhost/device-microservices/api/devices", {
            headers: { Authorization: `Bearer ${token}` },
        });
        if (!res.ok) {
            const text = await res.text();
            console.error("Fetch failed:", text);
            return;
        }
        const data = await res.json();
        setDevices(data);
    };

    const fetchMyDevices = async () => {
        const token = localStorage.getItem("token");
        const res = await fetch("http://localhost/device-microservices/api/devices/my", {
            headers: { Authorization: `Bearer ${token}` },
        });
        if (!res.ok) {
            const text = await res.text();
            console.error("Fetch failed:", text);
            return;
        }
        const data = await res.json();
        setMyDevices(data);
    };

    useEffect(() => {
        if (view === "users") fetchUsers();
        if (view === "devices") fetchDevices();
        if (view === "myDevices") fetchMyDevices();
    }, [view]);

    const handleEditUser = (user) => {
        setSelectedUser(user);
        setIsModalOpen(true);
    };

    const handleEditDevice = (device) => {
        setSelectedDevice(device);
        setIsModalOpen(true);
    };

    const handleDeleteUser = async (user) => {
        if (window.confirm(`Are you sure you want to delete ${user.username}?`)) {
            const token = localStorage.getItem("token");
            await fetch(`http://localhost/user-microservices/api/users/${user.id}`, {
                method: "DELETE",
                headers: { Authorization: `Bearer ${token}` },
            });
            await fetchUsers();
        }
    };

    const handleDeleteDevice = async (device) => {
        if (window.confirm(`Are you sure you want to delete ${device.deviceName}?`)) {
            const token = localStorage.getItem("token");
            await fetch(`http://localhost/device-microservices/api/devices/${device.id}`, {
                method: "DELETE",
                headers: { Authorization: `Bearer ${token}` },
            });
            await fetchDevices();
        }
    };

    const handleSaveUser = async () => {
        const token = localStorage.getItem("token");
        const updateDTO = {
            username: selectedUser.username,
            firstName: selectedUser.firstName,
            lastName: selectedUser.lastName,
            email: selectedUser.email,
            age: selectedUser.age,
            roleId: selectedUser.roleId
        };

        await fetch(`http://localhost/user-microservices/api/users/${selectedUser.id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(updateDTO)
        });

        setIsModalOpen(false);
        await fetchUsers();
    };


    const handleSaveDevice = async () => {
        const token = localStorage.getItem("token");
        const updateDTO  = {
            deviceName: selectedDevice.deviceName,
            maxConsumption: selectedDevice.maxConsumption,
            userId: selectedDevice.userId
        };

        await fetch(`http://localhost/device-microservices/api/devices/${selectedDevice.id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(updateDTO)
        });

        setIsModalOpen(false);
        await fetchDevices();
    };

    const handleAddUser = () => {
        setSelectedUser({ username: "", firstName: "", lastName: "", email: "", age: "", roleId: 2 });
        setIsAddModalOpen(true);
    };

    const handleAddDevice = () => {
        setSelectedDevice({ deviceName: "", maxConsumption: "", userId: null });
        setIsAddModalOpen(true);
    };

    const handleCreateUser = async () => {
        const token = localStorage.getItem("token");
        const createDTO = {
            username: selectedUser.username,
            firstName: selectedUser.firstName,
            lastName: selectedUser.lastName,
            email: selectedUser.email,
            age: selectedUser.age,
            roleId: selectedUser.roleId
        };

        await fetch(`http://localhost/user-microservices/api/users`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(createDTO)
        });

        setIsAddModalOpen(false);
        await fetchUsers();
    };

    const handleCreateDevice = async () => {
        const token = localStorage.getItem("token");
        const createDTO = {
            deviceName: selectedDevice.deviceName,
            maxConsumption: selectedDevice.maxConsumption,
            userId: selectedDevice.userId
        };

        await fetch(`http://localhost/device-microservices/api/devices`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json",
                Authorization: `Bearer ${token}`
            },
            body: JSON.stringify(createDTO)
        });

        setIsAddModalOpen(false);
        await fetchDevices();
    };

    return (
        <div className="admin-dashboard">
            <Sidebar
                username={adminInfo.username}
                name={adminInfo.name}
                onUsersClick={() => setView("users")}
                onDevicesClick={() => setView("devices")}
                onMyDevicesClick={() => setView("myDevices")}
                onDailyEnergyClick={() => setView("dailyEnergy")}
            />

            <div className="admin-content">
                {view === "users" && (
                    <>
                        <div className="header-with-add">
                            <h2>All Users</h2>
                            <button className="add-btn" onClick={handleAddUser}>+ Add New User</button>
                        </div>

                        <UserList
                            users={users}
                            onEdit={handleEditUser}
                            onDelete={handleDeleteUser}
                        />

                        {isModalOpen && (
                            <div className="modal-overlay" onClick={() => setIsModalOpen(false)}>
                                <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                                    <h3>Update the User</h3>
                                    <UserForm user={selectedUser} setUser={setSelectedUser} />
                                    <div className="modal-buttons">
                                        <button onClick={handleSaveUser} className="save-btn">Save</button>
                                        <button onClick={() => setIsModalOpen(false)} className="cancel-btn">Cancel</button>
                                    </div>
                                </div>
                            </div>
                        )}

                        {isAddModalOpen && (
                            <div className="modal-overlay" onClick={() => setIsAddModalOpen(false)}>
                                <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                                    <h3>Create New User</h3>
                                    <UserForm user={selectedUser} setUser={setSelectedUser} />
                                    <div className="modal-buttons">
                                        <button onClick={handleCreateUser} className="save-btn">Create</button>
                                        <button onClick={() => setIsAddModalOpen(false)} className="cancel-btn">Cancel</button>
                                    </div>
                                </div>
                            </div>
                        )}
                    </>
                )}

                {view === "devices" && (
                    <>
                        <div className="header-with-add">
                            <h2>All Devices</h2>
                            <button className="add-btn" onClick={handleAddDevice}>+ Add New Device</button>
                        </div>

                        <AllDevicesList
                            devices={devices}
                            onEdit={handleEditDevice}
                            onDelete={handleDeleteDevice}
                        />

                        {isModalOpen && (
                            <div className="modal-overlay" onClick={() => setIsModalOpen(false)}>
                                <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                                    <h3>Update the Device</h3>
                                    <DeviceForm device={selectedDevice} setDevice={setSelectedDevice}/>
                                    <div className="modal-buttons">
                                        <button onClick={handleSaveDevice} className="save-btn">Save</button>
                                        <button onClick={() => setIsModalOpen(false)} className="cancel-btn">Cancel
                                        </button>
                                    </div>
                                </div>
                            </div>
                        )}

                        {isAddModalOpen && (
                            <div className="modal-overlay" onClick={() => setIsAddModalOpen(false)}>
                                <div className="modal-content" onClick={(e) => e.stopPropagation()}>
                                    <h3>Create New Device</h3>
                                    <DeviceForm device={selectedDevice} setDevice={setSelectedDevice}/>
                                    <div className="modal-buttons">
                                        <button onClick={handleCreateDevice} className="save-btn">Create</button>
                                        <button onClick={() => setIsAddModalOpen(false)} className="cancel-btn">Cancel
                                        </button>
                                    </div>
                                </div>
                            </div>
                        )}
                    </>
                )}

                {view === "myDevices" && (
                    <>
                        <h2>My Devices</h2>
                        <MyDevicesList devices={myDevices} />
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
export default AdminDashboard;
