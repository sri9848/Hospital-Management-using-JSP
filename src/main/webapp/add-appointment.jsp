<!DOCTYPE html>
<html>
<body style="
background:linear-gradient(120deg,#ce93d8,#8e24aa);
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

<h2 style="text-align:center;color:#6a1b9a">
Book Appointment
</h2>

<input name="patientName" placeholder="Patient Name" required
style="width:100%;padding:10px;margin:8px 0">

<input name="doctorName" placeholder="Doctor Name" required
style="width:100%;padding:10px;margin:8px 0">

<input type="date" name="date" required
style="width:100%;padding:10px;margin:8px 0">

<input type="time" name="time" required
style="width:100%;padding:10px;margin:8px 0">

<button style="
width:100%;
padding:10px;
background:#6a1b9a;
color:white;
border:none;
font-size:16px">
Book Appointment
</button>

</form>
</body>
</html>
