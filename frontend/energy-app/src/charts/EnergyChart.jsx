import React, { useState, useEffect, forwardRef } from "react";
import DatePicker from "react-datepicker";
import "react-datepicker/dist/react-datepicker.css";
import { FiCalendar } from "react-icons/fi";

import {
    LineChart,
    Line,
    BarChart,
    Bar,
    XAxis,
    YAxis,
    CartesianGrid,
    Tooltip,
    Legend,
    ResponsiveContainer
} from "recharts";

const CustomDateInput = forwardRef(({ value, onClick, onChange }, ref) => (
    <div className="date-picker-wrapper">
        <input
            type="text"
            value={value}
            onClick={onClick}
            onChange={onChange}
            ref={ref}
            className="date-input"
            placeholder="yyyy-mm-dd"
        />
        <button className="calendar-btn" onClick={onClick}>
            <FiCalendar size={20} />
        </button>
    </div>
));

export default function EnergyChart({ deviceId }) {
    const [selectedDate, setSelectedDate] = useState(new Date());
    const [data, setData] = useState([]);
    const [view, setView] = useState("line");

    const baseHours = Array.from({ length: 24 }, (_, h) => ({
        hour: h,
        value: 0
    }));

    useEffect(() => {
        const fetchData = async () => {
            if (!deviceId) return;
            const dateString = selectedDate.toISOString().split("T")[0];

            const res = await fetch(
                `http://localhost/monitoring-microservices/monitoring/consumption/day?deviceId=${deviceId}&date=${dateString}`
            );

            if (!res.ok) {
                console.error("Error fetching data");
                return;
            }

            const json = await res.json();
            const normalized = json.map(item => ({
                hour: Number(item.hour),
                value: Number(item.value)
            }));

            const merged = baseHours.map(item => {
                const found = normalized.find(x => x.hour === item.hour);
                return found ? found : item;
            });

            setData(merged);
        };

        fetchData();
    }, [selectedDate, deviceId]);

    return (
        <div style={{ width: "800px", margin: "auto" }}>
            <div style={{marginBottom: "20px", display: "flex", justifyContent: "space-between"}}>
                <DatePicker
                    selected={selectedDate}
                    onChange={setSelectedDate}
                    dateFormat="yyyy-MM-dd"
                    customInput={<CustomDateInput />}
                    onChangeRaw={(e) => {
                        const val = e.target.value;
                        const parsed = new Date(val);
                        if (!isNaN(parsed)) setSelectedDate(parsed);
                    }}
                />

                <div className="chart-select-wrapper">
                    <select
                        value={view}
                        onChange={(e) => setView(e.target.value)}
                        className="chart-type-select"
                    >
                        <option value="line">Line Chart</option>
                        <option value="bar">Bar Chart</option>
                    </select>
                </div>
            </div>

            <ResponsiveContainer width="100%" height={400}>
                {view === "line" ? (
                    <LineChart data={data}>
                        <CartesianGrid strokeDasharray="3 3"/>
                        <XAxis dataKey="hour"/>
                        <YAxis />
                        <Tooltip />
                        <Legend />
                        <Line
                            type="monotone"
                            dataKey="value"
                            stroke="#6a4c93"
                            strokeWidth={3}
                            dot={{ r: 4 }}
                        />
                    </LineChart>
                ) : (
                    <BarChart data={data}>
                        <CartesianGrid strokeDasharray="3 3" />
                        <XAxis dataKey="hour" />
                        <YAxis />
                        <Tooltip />
                        <Legend />
                        <defs>
                            <linearGradient id="purpleWhiteGradient" x1="0" y1="0" x2="0" y2="1">
                                <stop offset="0%" stopColor="#9b5de5" />
                                <stop offset="100%" stopColor="#ffffff" />
                            </linearGradient>
                        </defs>
                        <Bar
                            dataKey="value"
                            fill="url(#purpleWhiteGradient)"
                            radius={[4, 4, 0, 0]}
                        />
                    </BarChart>
                )}
            </ResponsiveContainer>
        </div>
    );
}
