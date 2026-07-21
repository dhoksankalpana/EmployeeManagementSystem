<%@ page import="model.Employee"%>

<%
Employee emp = (Employee) request.getAttribute("employee");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Employee</title>
<link rel="stylesheet" href="style.css">
</head>

<body>

<div class="container">

<h2>Update Employee</h2>

<form action="EmployeeServlet" method="post">

<input type="hidden" name="action" value="update">

<label>Employee ID</label>

<input type="number" name="id"
value="<%=emp.getId()%>" readonly>

<label>Name</label>

<input type="text" name="name"
value="<%=emp.getName()%>">

<label>Department</label>

<input type="text" name="department"
value="<%=emp.getDepartment()%>">

<label>Salary</label>

<input type="number" step="0.01"
name="salary"
value="<%=emp.getSalary()%>">

<input type="submit" value="Update Employee">

</form>

<br>

<a href="index.jsp">Home</a>

</div>

</body>
</html>