import React from "react";
import { FaEdit, FaTrash } from "react-icons/fa";

const UserList = ({ users, onEdit, onDelete }) => {
    if (!users || users.length === 0) return <p>No users found.</p>;

    return (
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Username</th>
                <th>First Name</th>
                <th>Last Name</th>
                <th>Email</th>
                <th>Role</th>
                <th>Actions</th>
            </tr>
            </thead>
            <tbody>
            {users.map((user) => (
                <tr key={user.id}>
                    <td>{user.credentialId}</td>
                    <td>{user.username}</td>
                    <td>{user.firstName}</td>
                    <td>{user.lastName}</td>
                    <td>{user.email}</td>
                    <td>{user.roleId}</td>
                    <td>
                        <FaEdit
                            style={{ cursor: "pointer", marginRight: "10px" }}
                            onClick={() => onEdit(user)}
                        />
                        <FaTrash
                            style={{ cursor: "pointer", color: "purple" }}
                            onClick={() => onDelete(user)}
                        />
                    </td>
                </tr>
            ))}
            </tbody>
        </table>
    );
};

export default UserList;
