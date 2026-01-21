<%@ page import="com.codegnan.model.Patient" %>
<%
Patient p = (Patient) request.getAttribute("patient");
%>

<!DOCTYPE html>
<html>
<head>
<title>Edit Patient</title>
</head>

<body style="
background:linear-gradient(120deg,#64b5f6,#1976d2);
font-family:Segoe UI;
display:flex;
justify-content:center;
align-items:center;
height:100vh">

<form method="post"
style="
background:white;
padding:35px;
width:350px;
border-radius:15px;
box-shadow:0 20px 40px rgba(0,0,0,.3)">

<h2 style="text-align:center;color:#1565c0">
Edit Patient
</h2>

<input type="hidden" name="id" value="<%=p.getPatientId()%>">

<input name="name" value="<%=p.getName()%>" required
style="width:100%;padding:10px;margin:8px 0">

<input type="number" name="age" value="<%=p.getAge()%>" required
style="width:100%;padding:10px;margin:8px 0">

<select name="gender"
style="width:100%;padding:10px;margin:8px 0">
<option <%=p.getGender().equals("Male")?"selected":""%>>Male</option>
<option <%=p.getGender().equals("Female")?"selected":""%>>Female</option>
</select>

<input name="disease" value="<%=p.getDisease()%>" required
style="width:100%;padding:10px;margin:8px 0">

<input type="number" name="doctorId"
value="<%=p.getDoctorId()%>" required
style="width:100%;padding:10px;margin:8px 0">

<button style="
width:100%;
padding:10px;
background:#1565c0;
color:white;
border:none;
font-size:16px">
Update Patient
</button>

</form>
</body>
</html>
