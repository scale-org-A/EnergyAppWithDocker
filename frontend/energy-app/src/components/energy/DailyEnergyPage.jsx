import { useEffect, useState } from "react";
import EnergyChart from "../../charts/EnergyChart";
import "../../styles/UserSidebar.css";
import "../../styles/DailyEnergyPage.css";

const DailyEnergyPage = () => {
    const [devices, setDevices] = useState([]);
    const [selectedDevice, setSelectedDevice] = useState("");

    useEffect(() => {
        const token = localStorage.getItem("token");

        fetch("http://localhost/device-microservices/api/devices/my", {
            headers: { Authorization: `Bearer ${token}` },
        })
            .then((res) => res.json())
            .then((data) => {
                setDevices(data);
            });
    }, []);

    return (
        <div className="user-dashboard">
            <div className="user-content">

                {devices.length > 0 && (
                    <div className="device-select-wrapper">
                        <label htmlFor="device-select" className="device-label">
                        </label>
                        <select
                            id="device-select"
                            value={selectedDevice}
                            onChange={(e) => setSelectedDevice(Number(e.target.value))}
                            className="device-select"
                        >
                            <option value="" disabled hidden>
                                Select device for daily analysis
                            </option>
                            {devices.map((d) => (
                                <option key={d.id} value={d.id}>
                                    {d.deviceName}
                                </option>
                            ))}
                        </select>
                    </div>
                )}

                {selectedDevice && <EnergyChart deviceId={selectedDevice} />}
            </div>
        </div>
    );
};

export default DailyEnergyPage;
