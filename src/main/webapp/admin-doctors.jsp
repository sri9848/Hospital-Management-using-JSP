<%@ page import="java.util.*,com.codegnan.model.Doctor" %>
<!DOCTYPE html>
<html>
<body style="
background:#f4f6f9;
font-family:Segoe UI">

<h1 style="text-align:center;color:#b71c1c">
Doctor Management
</h1>

<center>
<a href="add-doctor"
style="
background:#2e7d32;
color:white;
padding:10px;
text-decoration:none;
border-radius:5px">
 Add Doctor
</a>
</center>

<table border="1" width="80%" align="center"
style="
margin-top:20px;
background:white;
border-collapse:collapse;
box-shadow:0 15px 30px rgba(0,0,0,.2)">

<tr style="background:#263238;color:white">
<th>ID</th>
<th>Name</th>
<th>Specialization</th>
<th>Actions</th>
</tr>

<%
List<Doctor> list = (List<Doctor>) request.getAttribute("doctors");
for(Doctor d : list){
%>
<tr align="center">
<td><%=d.getDoctorId()%></td>
<td><%=d.getName()%></td>
<td><%=d.getSpecialization()%></td>
<td>
<form action="edit-doctor" method="get" style="display:inline">
<input type="hidden" name="id" value="<%=d.getDoctorId()%>">
<button style="background:#fbc02d">Edit</button>
</form>

<form action="delete-doctor" method="post" style="display:inline">
<input type="hidden" name="id" value="<%=d.getDoctorId()%>">
<button style="background:#d32f2f;color:white">Delete</button>
</form>
</td>
</tr>
<% } %>

</table>
</body>
</html>
