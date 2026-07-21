package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Employee;
import util.DBConnection;

public class EmployeeDAO {

    Connection con = null;

    // Insert Employee
    public boolean insertEmployee(Employee emp) {

        boolean status = false;

        try {

            con = DBConnection.getConnection();

            String sql = "INSERT INTO employee123456(id,name,department,salary) VALUES(?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, emp.getId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            int row = ps.executeUpdate();

            if (row > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // View All Employees
    public ArrayList<Employee> getAllEmployees() {

        ArrayList<Employee> list = new ArrayList<>();

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee123456";

            PreparedStatement ps = con.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Employee emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));

                list.add(emp);
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    // Search Employee
    public Employee searchEmployee(int id) {

        Employee emp = null;

        try {

            con = DBConnection.getConnection();

            String sql = "SELECT * FROM employee123456 WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                emp = new Employee();

                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDepartment(rs.getString("department"));
                emp.setSalary(rs.getDouble("salary"));
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return emp;
    }

    // Update Employee
    public boolean updateEmployee(Employee emp) {

        boolean status = false;

        try {

            con = DBConnection.getConnection();

            String sql = "UPDATE employee123456 SET name=?, department=?, salary=? WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDepartment());
            ps.setDouble(3, emp.getSalary());
            ps.setInt(4, emp.getId());

            int row = ps.executeUpdate();

            if (row > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // Delete Employee
    public boolean deleteEmployee(int id) {

        boolean status = false;

        try {

            con = DBConnection.getConnection();

            String sql = "DELETE FROM employee123456 WHERE id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int row = ps.executeUpdate();

            if (row > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}