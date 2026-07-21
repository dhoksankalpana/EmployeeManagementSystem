package controller;

import java.io.IOException;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import model.Employee;
import dao.EmployeeDAO;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    EmployeeDAO dao = new EmployeeDAO();

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null) {
            response.sendRedirect("index.jsp");
            return;
        }

        switch (action) {

        case "view":
            viewEmployees(request, response);
            break;

        case "search":
            searchEmployee(request, response);
            break;

        case "delete":
            deleteEmployee(request, response);
            break;

        default:
            response.sendRedirect("index.jsp");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action.equals("insert")) {

            insertEmployee(request, response);

        } else if (action.equals("update")) {

            updateEmployee(request, response);

        }
    }

    private void insertEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Employee emp = new Employee();

        emp.setId(Integer.parseInt(request.getParameter("id")));
        emp.setName(request.getParameter("name"));
        emp.setDepartment(request.getParameter("department"));
        emp.setSalary(Double.parseDouble(request.getParameter("salary")));

        boolean status = dao.insertEmployee(emp);

        if (status) {
            response.sendRedirect("EmployeeServlet?action=view");
        } else {
            response.getWriter().println("<h2>Employee Not Added!</h2>");
        }
    }

    private void updateEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Employee emp = new Employee();

        emp.setId(Integer.parseInt(request.getParameter("id")));
        emp.setName(request.getParameter("name"));
        emp.setDepartment(request.getParameter("department"));
        emp.setSalary(Double.parseDouble(request.getParameter("salary")));

        boolean status = dao.updateEmployee(emp);

        if (status) {
            response.sendRedirect("EmployeeServlet?action=view");
        } else {
            response.getWriter().println("<h2>Employee Update Failed!</h2>");
        }
    }

    private void deleteEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        boolean status = dao.deleteEmployee(id);

        if (status) {
            response.sendRedirect("EmployeeServlet?action=view");
        } else {
            response.getWriter().println("<h2>Employee Delete Failed!</h2>");
        }
    }

    private void searchEmployee(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	   int id = Integer.parseInt(request.getParameter("id"));

    	    Employee emp = dao.searchEmployee(id);

    	    request.setAttribute("employee", emp);

    	    request.getRequestDispatcher("editEmployee.jsp").forward(request, response);
    }

    private void viewEmployees(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
    	   ArrayList<Employee> list = dao.getAllEmployees();

    	    request.setAttribute("list", list);

    	    request.getRequestDispatcher("viewEmployees.jsp").forward(request, response);
    }

}