<!DOCTYPE html>
<html>
<head>
  <title>Login Page</title>
  <link rel="stylesheet" href="./css/style.css"/>
</head>
<body>
  <div class="login-container">
    <h2>Login</h2>
    <form action="LoginServlet" method="post">
      <label for="username">Username</label>
      <input type="text" id="username" name="username" placeholder="email" required>

      <label for="password">Password</label>
      <input type="password" id="password" name="password" placeholder="password" required>

      <input type="submit" value="Login">
    </form>
    <div class="signup-link">
      <p>Don't have an account? <a href="signup.jsp">Sign up here</a></p>
    </div>
  </div>
</body>
</html>