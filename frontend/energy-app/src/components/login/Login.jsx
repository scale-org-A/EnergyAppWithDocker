import React, { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import "../../styles/Login.css";

const Login = () => {
    const navigate = useNavigate();

    const [action, setAction] = useState("Login");
    const [formData, setFormData] = useState({
        username: "",
        password: "",
        roleName: "",
        firstName: "",
        lastName: "",
        age: "",
        email: ""
    });
    const [message, setMessage] = useState("");

    useEffect(() => {
        if (message) {
            const timer = setTimeout(() => setMessage(""), 3000);
            return () => clearTimeout(timer);
        }
    }, [message]);

    const handleChange = (e) => {
        setFormData({ ...formData, [e.target.name]: e.target.value });
    };

    const handleSubmit = async () => {
        if (!formData.username || !formData.password) {
            setMessage("Username or password cannot be empty");
            return;
        }

        try {
            const url =
                action === "Login"
                    ? "http://localhost/auth-microservices/api/auth/login"
                    : "http://localhost/auth-microservices/api/auth/register";

            const payload =
                action === "Login"
                    ? { username: formData.username, password: formData.password }
                    : { ...formData };

            const response = await fetch(url, {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(payload)
            });

            if (!response.ok) {
                setMessage("Invalid username or password");
                return;
            }

            const data = await response.text();

            if (action === "Login") {
                localStorage.setItem("token", data);

                const payload = JSON.parse(atob(data.split(".")[1]));
                const userRole = payload.userRole;

                setMessage("Login successful!");

                if (userRole === "ADMIN") {
                    navigate("/admin");
                } else {
                    navigate("/user");
                }
            } else {
                setMessage(`Register successful: ${data}`);
            }
        } catch (error) {
            setMessage(`Error: ${error.message}`);
        }
    };

    return (
        <div className="container">
            <div className="header">
                <img className="logo" src="/logo.png" alt="Logo" />
                <div className="text">{action}</div>
                <div className="underline"></div>
            </div>

            {message && <p className="error-message">{message}</p>}

            <div className="inputs">
                <div className="input">
                    <input
                        type="text"
                        placeholder="Username"
                        name="username"
                        value={formData.username}
                        onChange={handleChange}
                    />
                </div>

                <div className="input">
                    <input
                        type="password"
                        placeholder="Password"
                        name="password"
                        value={formData.password}
                        onChange={handleChange}
                    />
                </div>

                {action === "Register" && (
                    <>
                        <div className="input">
                            <input
                                type="text"
                                placeholder="Role Name (e.g. USER)"
                                name="roleName"
                                value={formData.roleName}
                                onChange={handleChange}
                            />
                        </div>
                        <div className="input">
                            <input
                                type="text"
                                placeholder="First Name"
                                name="firstName"
                                value={formData.firstName}
                                onChange={handleChange}
                            />
                        </div>
                        <div className="input">
                            <input
                                type="text"
                                placeholder="Last Name"
                                name="lastName"
                                value={formData.lastName}
                                onChange={handleChange}
                            />
                        </div>
                        <div className="input">
                            <input
                                type="number"
                                placeholder="Age"
                                name="age"
                                value={formData.age}
                                onChange={handleChange}
                            />
                        </div>
                        <div className="input">
                            <input
                                type="email"
                                placeholder="Email"
                                name="email"
                                value={formData.email}
                                onChange={handleChange}
                            />
                        </div>
                    </>
                )}

                <div
                    className="submit"
                    style={{ width: "480px", margin: "20px auto", fontSize: "22px" }}
                    onClick={handleSubmit}
                >
                    Submit
                </div>

                <div className="submit-container">
                    <div
                        className={action === "Login" ? "submit gray" : "submit"}
                        onClick={() => setAction("Register")}
                    >
                        Register
                    </div>
                    <div
                        className={action === "Register" ? "submit gray" : "submit"}
                        onClick={() => setAction("Login")}
                    >
                        Login
                    </div>
                </div>
            </div>
        </div>
    );
};

export default Login;
