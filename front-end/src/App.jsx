
import { useState, useEffect } from "react";
import api from "./api/axiosConfig";

function App() {

    const [employees, setEmployees] = useState([]);
    const [loading, setLoading] = useState(true);

    const [employee, setEmployee] = useState({
        name: "",
        email: "",
        phoneno: "",
        salary: "",
        designation: "",
        departmentid: ""
    });

    const fetchEmployees = async () => {
        try {
            const response = await api.get("/employees");
            setEmployees(response.data);
        } catch (error) {
            console.log("Error fetching employees:", error);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        fetchEmployees();
    }, []);

    const handleChange = (e) => {
        setEmployee({
            ...employee,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const employeeData = {
                ...employee,
                salary: Number(employee.salary),
                departmentid: Number(employee.departmentid)
            };

            await api.post("/employees", employeeData);

            alert("Employee added successfully!");

            setEmployee({
                name: "",
                email: "",
                phoneno: "",
                salary: "",
                designation: "",
                departmentid: ""
            });

            fetchEmployees();

        } catch (error) {
            console.log(error);
            alert("Failed to add employee");
        }
    };

    return (
        <div style={{ padding: "30px" }}>

            <h1>Employee Management System</h1>

            <h2>Add Employee</h2>

            <form onSubmit={handleSubmit}>

                <input name="name" placeholder="Name"
                    value={employee.name} onChange={handleChange} required />
                <br /><br />

                <input name="email" type="email" placeholder="Email"
                    value={employee.email} onChange={handleChange} required />
                <br /><br />

                <input name="phoneno" placeholder="Phone"
                    value={employee.phoneno} onChange={handleChange} required />
                <br /><br />

                <input name="salary" type="number" placeholder="Salary"
                    value={employee.salary} onChange={handleChange} required />
                <br /><br />

                <input name="designation" placeholder="Designation"
                    value={employee.designation} onChange={handleChange} required />
                <br /><br />

                <input name="departmentid" type="number" placeholder="Department ID"
                    value={employee.departmentid} onChange={handleChange} required />
                <br /><br />

                <button type="submit">Add Employee</button>

            </form>

            <hr />

            <h2>Employee List</h2>

            {loading ? (
                <p>Loading...</p>
            ) : (
                <table border="1" cellPadding="10">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Name</th>
                            <th>Email</th>
                            <th>Phone</th>
                            <th>Salary</th>
                            <th>Designation</th>
                            <th>Department ID</th>
                        </tr>
                    </thead>

                    <tbody>
                        {employees.map(emp => (
                            <tr key={emp.employeeid}>
                                <td>{emp.employeeid}</td>
                                <td>{emp.name}</td>
                                <td>{emp.email}</td>
                                <td>{emp.phoneno}</td>
                                <td>{emp.salary}</td>
                                <td>{emp.designation}</td>
                                <td>{emp.departmentid}</td>
                            </tr>
                        ))}
                    </tbody>
                </table>
            )}

        </div>
    );
}

export default App;
