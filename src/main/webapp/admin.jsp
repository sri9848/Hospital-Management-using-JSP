<%@ page contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Admin Dashboard</title>
</head>

<body style="
background:#fdecea;
font-family:Segoe UI;
padding:40px">

<h1 style="color:#c62828">ADMIN DASHBOARD</h1>

<div style="margin-top:30px">

<a href="<%=request.getContextPath()%>/admin/doctors"
style="
display:inline-block;
background:#2e7d32;
color:white;
padding:12px 20px;
margin-right:15px;
text-decoration:none;
border-radius:6px;
font-size:16px">
Manage Doctors
</a>

<a href="<%=request.getContextPath()%>/admin/patients"
style="
display:inline-block;
background:#1565c0;
color:white;
padding:12px 20px;
text-decoration:none;
border-radius:6px;
font-size:16px">
Manage Patients
</a>

</div>

<br><br>

<a href="<%=request.getContextPath()%>/logout"
style="
background:#c62828;
color:white;
padding:10px 18px;
text-decoration:none;
border-radius:5px">
Logout
</a>

</body>
</html>
