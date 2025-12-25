<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="card">
    <h2>Welcome Back</h2>

    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red; text-align:center;">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>


    <form action="login" method="post">

        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" required>
        </div>

        <button class="btn" type="submit">Login</button>

        <div class="link">
            <a href="signup.jsp">Create new account</a>
        </div>

    </form>
</div>

</body>
</html>
