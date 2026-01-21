<%@ page import="com.codegnan.model.Doctor" %>
<%
Doctor d = (Doctor) request.getAttribute("doctor");
%>

<!DOCTYPE html>
<html>
<body style="
background:linear-gradient(120deg,#ffb347,#ffcc33);
font-family:Segoe UI;
display:flex;
justify-content:center;
align-items:center;
height:100vh">

<form method="post"
style="
background:white;
padding:30px;
width:300px;
border-radius:15px">

<h2 style="text-align:center;color:#ef6c00">
Edit Doctor
</h2>

<input type="hidden" name="id" value="<%=d.getDoctorId()%>">

<input name="name" value="<%=d.getName()%>" required
style="width:100%;padding:10px;margin:10px 0">

<input name="specialization"
value="<%=d.getSpecialization()%>" required
style="width:100%;padding:10px;margin:10px 0">

<button style="
width:100%;
padding:10px;
background:#ef6c00;
color:white">
Update
</button>

</form>
</body>
</html>
