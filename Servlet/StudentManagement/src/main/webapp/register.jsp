<!DOCTYPE html>
<html>
<head>
<title>Student Registration</title>
<style>
body{
    background:#0a0a0a;
    font-family:Arial;
    color:white;
}
.container{
    width:400px;
    margin:80px auto;
    padding:20px;
    background:#111;
    border-radius:10px;
}
input{
    width:100%;
    padding:10px;
    margin:8px 0;
    border-radius:5px;
    border:none;
}
button{
    width:100%;
    padding:10px;
    background:#00ffff;
    color:black;
    border:none;
    border-radius:5px;
    font-weight:bold;
}
</style>
</head>

<body>
<div class="container">
<h2>Student Registration</h2>

<form action="register" method="post">
    Name: <input type="text" name="name"><br>
    Email: <input type="text" name="email"><br>
    Password: <input type="password" name="password"><br>
    <button type="submit">Register</button>
</form>


<br>
<a href="login.jsp" style="color:#00ffff">Already Registered? Login</a>

</div>
</body>
</html>
