<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String name = (String) session.getAttribute("name");

    if(name == null){
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<title>Student Dashboard</title>

<style>

body{
    font-family: Arial;
    margin:0;
    background: linear-gradient(to right,#4b6cb7,#182848);
}

.navbar{
    background:#00000070;
    padding:18px;
    color:white;
    display:flex;
    justify-content:space-between;
    align-items:center;
}

.navbar h2{
    margin:0;
    font-size:22px;
}

.container{
    width:60%;
    margin:80px auto;
    background:white;
    padding:30px;
    border-radius:12px;
    box-shadow:0 0 20px black;
    text-align:center;
}

h1{
    color:#333;
}

.btn{
    padding:10px 18px;
    border:no
