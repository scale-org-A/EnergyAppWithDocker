import React from "react";

const UserForm = ({ user, setUser }) => (
    <>
        <label>Username</label>
        <input
            type="text"
            value={user.username}
            onChange={(e) => setUser({...user, username: e.target.value})}
            placeholder="Username"
        />
        <label>First Name</label>
        <input
            type="text"
            value={user.firstName}
            onChange={(e) => setUser({...user, firstName: e.target.value})}
            placeholder="First Name"
        />
        <label>Last Name</label>
        <input
            type="text"
            value={user.lastName}
            onChange={(e) => setUser({...user, lastName: e.target.value})}
            placeholder="Last Name"
        />
        <label>Email</label>
        <input
            type="email"
            value={user.email}
            onChange={(e) => setUser({...user, email: e.target.value})}
            placeholder="Email"
        />
        <label>Age</label>
        <input
            type="number"
            value={user.age}
            onChange={(e) => setUser({...user, age: e.target.value})}
            placeholder="Age"
        />
        <label>Role ID</label>
        <input
            type="number"
            value={user.roleId}
            onChange={(e) => setUser({...user, roleId: Number(e.target.value)})}
            placeholder="Role ID"
        />
    </>
);

export default UserForm;
