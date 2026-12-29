import React from "react";

const DeviceForm = ({ device, setDevice }) => (
    <>
        <label>Device Name</label>
        <input
            type="text"
            value={device.deviceName}
            onChange={(e) => setDevice({ ...device, deviceName: e.target.value })}
            placeholder="eq. sensor"
        />
        <label>Maximum Consumption</label>
        <input
            type="text"
            value={device.maxConsumption}
            onChange={(e) => setDevice({ ...device, maxConsumption: e.target.value })}
            placeholder="eq. 120"
        />
        <label>User Id</label>
        <input
            type="text"
            value={device.userId}
            onChange={(e) => setDevice({ ...device, userId: e.target.value })}
            placeholder="eq. 3"
        />
    </>
);

export default DeviceForm;
