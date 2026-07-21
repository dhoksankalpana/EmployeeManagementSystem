<%@page import="java.util.ArrayList"%>
<%@page import="model.Employee"%>

<%
ArrayList<Employee> list =
(ArrayList<Employee>)request.getAttribute("list");
%>

<!DOCTYPE html>

<html>
<head>

<meta charset="UTF-8">

<title>View Employees</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<div class="container">

<h2>Employee List</h2>

<table border="1" width="100%">

<tr>

<th>ID</th>
<th>Name</th>
<th>Department</th>
<th>Salary</th>
<th>Edit</th>
<th>Delete</th>

</tr>

<%
if(list!=null){

for(Employee e:list){
%>

<tr>

<td><%=e.getId()%></td>

<td><%=e.getName()%></td>

<td><%=e.getDepartment()%></td>

<td><%=e.getSalary()%></td>

<td>

<a href="EmployeeServlet?action=search&id=<%=e.getId()%>">
Edit
</a>

</td>

<td>

<a href="EmployeeServlet?action=delete&id=<%=e.getId()%>">
Delete
</a>

</td>

</tr>

<%
}
}
%>

</table>

<br>

<a href="index.jsp">Home</a>

</div>

</body>

</html>