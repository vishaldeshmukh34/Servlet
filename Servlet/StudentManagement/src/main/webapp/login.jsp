<!DOCTYPE html>
<html>
<head>
<title>Login</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
body{
 background:#0B0F1A;
 color:white;
 font-family:Poppins;
}
.card{
 background:#111B2E;
 border-radius:20px;
 padding:25px;
}
</style>

</head>

<body>
<div class="container mt-5">
 <div class="row justify-content-center">
  <div class="col-md-5">
   <div class="card">
     <h3 class="text-center mb-3">Login</h3>

     <form action="login" method="post">
        <input class="form-control mb-3" type="email" name="email" placeholder="Enter Email">
        <input class="form-control mb-3" type="password" name="password" placeholder="Enter Password">

        <button class="btn btn-success w-100">Login</button>
     </form>

     <p class="mt-3 text-center">
       New user?
       <a href="register.jsp">Create Account</a>
     </p>

   </div>
  </div>
 </div>
</div>
</body>
</html>
