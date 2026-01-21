<!DOCTYPE html>
<html>
<head>
<title>Add Patient</title>
</head>

<body style="
background:linear-gradient(120deg,#81c784,#388e3c);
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

<h2 style="text-align:center;color:#2e7d32">
Add Patient
</h2>

<input name="name" placeholder="Patient Name" required
style="width:100%;padding:10px;margin:8px 0">

<input type="number" name="age" placeholder="Age" required
style="width:100%;padding:10px;margin:8px 0">

<select name="gender"
style="width:100%;padding:10px;margin:8px 0">
<option>Male</option>
<option>Female</option>
</select>

<input name="disease" placeholder="Disease" required
style="width:100%;padding:10px;margin:8px 0">

<input type="number" name="doctorId" placeholder="Doctor ID" required
style="width:100%;padding:10px;margin:8px 0">

<button style="
width:100%;
padding:10px;
background:#2e7d32;
color:white;
border:none;
font-size:16px">
Add Patient
</button>

</form>
</body>
</html>
