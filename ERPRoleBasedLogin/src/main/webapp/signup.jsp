<!DOCTYPE html>
<html>
<head>
  <title>Signup Page</title>
  <link rel="stylesheet" href="./css/style.css"/>

</head>
<body>
  <div class="login-container">
    <h2>Sign Up</h2>
    <form action="SignupServlet" method="post">
      <label for="name">Name</label>
      <input type="text" id="name" name="name" required>

      <label for="email">Email</label>
      <input type="email" id="email" name="email" required>

      <label for="password">Password</label>
      <input type="password" id="password" name="password" required>

      <input type="submit" value="Sign Up">
    </form>
    <div class="signup-link">
      <p>Already have an account? <a href="index.jsp">Login here</a></p>
    </div>
  </div>
</body>
</html>