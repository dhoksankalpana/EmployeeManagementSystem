
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Employee</title>

<link rel="stylesheet" href="style.css">

</head>

<body>

<div class="container">

<h2>Add Employee</h2>

<form action="EmployeeServlet" method="post">

<input type="hidden" name="action" value="insert">

<label>Employee ID</label>

<input type="number" name="id" required>

<label>Employee Name</label>

<input type="text" name="name" required>

<label>Department</label>

<input type="text" name="department" required>

<label>Salary</label>

<input type="number" step="0.01" name="salary" required>

<input type="submit" value="Add Employee">

</form>

<br>

<a href="index.jsp">Back to Home</a>

</div>

</body>
</html>