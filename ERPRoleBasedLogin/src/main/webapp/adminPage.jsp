<%
if (session.getAttribute("user") == null)
    {
        response.sendRedirect("index.jsp");
    }

%>


<!DOCTYPE html>
<html>
<head>
  <title>Admin Page</title>
     <link rel="stylesheet" href="./css/style.css"/>
</head>
<body>
  <div class="container">
    <div class="header">
      <h1>Admin Page</h1>
    </div>
    <div class="main">
        <h1>Welcome, <%= session.getAttribute("user") %></h1>
    </div>
  </div>
</body>
</html>