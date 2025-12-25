<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head>
    <title>Signup</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="card">
    <h2>Create Account</h2>
    <% if (request.getAttribute("error") != null) { %>
        <p style="color:red; text-align:center;">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>


    <form action="signup" method="post">

        <div class="input-group">
            <label>Name</label>
            <input type="text" name="name" required>
        </div>

        <div class="input-group">
            <label>Email</label>
            <input type="email" name="email" required>
        </div>

        <div class="input-group">
            <label>Password</label>
            <input type="password" name="password" required>
        </div>

        <button class="btn" type="submit">Signup</button>

        <div class="link">
            <a href="login.jsp">Already have an account?</a>
        </div>

    </form>
</div>

</body>
</html>
