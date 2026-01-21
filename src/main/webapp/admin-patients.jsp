<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.codegnan.model.Patient" %>

<!DOCTYPE html>
<html>
<head>
<title>Patient Management</title>
</head>

<body style="background:#f4f6f9;font-family:Segoe UI">

<h1 style="text-align:center;color:#0d47a1">
ADMIN – PATIENT MANAGEMENT
</h1>

<center>
<a href="<%=request.getContextPath()%>/admin/add-patient"
style="
background:#2e7d32;
color:white;
padding:10px 15px;
text-decoration:none;
border-radius:5px">
➕ Add Patient
</a>
</center>

<table border="1" width="90%" align="center"
style="
margin-top:20px;
background:white;
border-collapse:collapse;
box-shadow:0 15px 30px rgba(0,0,0,.2)">

<tr style="background:#263238;color:white">
<th>ID</th>
<th>Name</th>
<th>Age</th>
<th>Gender</th>
<th>Disease</th>
<th>Doctor ID</th>
<th>Actions</th>
</tr>

<%
List<Patient> list =
    (List<Patient>) request.getAttribute("patients");

if(list != null && !list.isEmpty()){
    for(Patient p : list){
%>
<tr align="center">
<td><%=p.getPatientId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getAge()%></td>
<td><%=p.getGender()%></td>
<td><%=p.getDisease()%></td>
<td><%=p.getDoctorId()%></td>

<td>
<form action="<%=request.getContextPath()%>/admin/edit-patient"
      method="get" style="display:inline">
<input type="hidden" name="id" value="<%=p.getPatientId()%>">
<button style="background:#fbc02d;padding:5px 10px">
Edit
</button>
</form>

<form action="<%=request.getContextPath()%>/admin/delete-patient"
      method="post" style="display:inline">
<input type="hidden" name="id" value="<%=p.getPatientId()%>">
<button style="background:#d32f2f;color:white;padding:5px 10px">
Delete
</button>
</form>
</td>
</tr>
<%
    }
} else {
%>
<tr>
<td colspan="7" align="center" style="padding:20px;color:red">
No patients found
</td>
</tr>
<%
}
%>

</table>

</body>
</html>
