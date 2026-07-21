
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Search Employee</title>
<link rel="stylesheet" href="style.css">
</head>
<body>

<div class="container">

<h2>Search Employee</h2>

<form action="EmployeeServlet" method="get">

<input type="hidden" name="action" value="search">

<label>Employee ID</label>

<input type="number" name="id" required>

<input type="submit" value="Search">

</form>

<br>

<a href="index.jsp">Home</a>

</div>

</body>
</html>