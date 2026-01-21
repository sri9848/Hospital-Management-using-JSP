<%@ page import="java.util.*,com.codegnan.model.Patient" %>
<!DOCTYPE html>
<html>
<head>
<title>My Patients</title>
</head>

<body style="
background:#e8f5e9;
font-family:Segoe UI;
padding:30px">

<!-- HEADER -->
<div style="
background:#2e7d32;
color:white;
padding:15px;
border-radius:10px;
box-shadow:0 8px 20px rgba(0,0,0,.3)">

<h2 style="margin:0">👨‍⚕️ Doctor Dashboard</h2>
<p style="margin:0">My Assigned Patients</p>
</div>

<!-- TABLE -->
<table border="1" width="100%"
style="
margin-top:25px;
background:white;
border-collapse:collapse;
box-shadow:0 15px 30px rgba(0,0,0,.2)">

<tr style="background:#1b5e20;color:white">
<th>ID</th>
<th>Name</th>
<th>Age</th>
<th>Gender</th>
<th>Disease</th>
</tr>

<%
List<Patient> list = (List<Patient>) request.getAttribute("patients");
if(list != null && !list.isEmpty()){
    for(Patient p : list){
%>
<tr align="center">
<td><%=p.getPatientId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getAge()%></td>
<td><%=p.getGender()%></td>
<td><%=p.getDisease()%></td>
</tr>
<%
    }
} else {
%>
<tr>
<td colspan="5" align="center" style="padding:20px;color:red">
No patients assigned yet
</td>
</tr>
<% } %>

</table>

<!-- FOOTER -->
<div style="margin-top:20px;text-align:right">
<a href="logout"
style="
background:#c62828;
color:white;
padding:10px 15px;
text-decoration:none;
border-radius:5px">
Logout
</a>
</div>

</body>
</html>
