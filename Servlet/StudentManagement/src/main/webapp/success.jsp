<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%
    // getting name from RegisterServlet
    String uname = (String) request.getAttribute("uname");
%>

<!DOCTYPE html>
<html>
<head>
<title>Registration Successful</title>

<style>
body{
    font-family: Arial;
    background: linear-gradient(to right,#11998e,#38ef7d);
    margin:0;
}

.box{
    width:450px;
    margin:120px auto;
    background:white;
    padding:30px;
    border-radius:10px;
    text-align:center;
    box-shadow:0 0 25px black;
}

h2{
    color:green;
}

.btn{
    padding:10px 20px;
    background:#007bff;
    color:white;
    text-decoration:none;
    border-radius:5px;
}

.btn:hover{
    background:#0056b3;
}
</style>

</head>
<body>

<div class="box">
   <h2>Registration Successful 🎉</h2>

   <h3>Welcome, <%= uname %> 👋</h3>

   <p>Your account has been created successfully.</p>

   <a href="login.jsp" class="btn">Go to Login</a>
</div>

</body>
</html>
