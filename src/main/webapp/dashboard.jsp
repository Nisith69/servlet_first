<%@ page contentType="text/html;charset=UTF-8" %>
<%
    String userEmail = (String) session.getAttribute("userEmail");
    if (userEmail == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>
<html>
<head>
    <title>Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

<div class="card">
    <h2>Welcome 🎉</h2>

    <p style="text-align:center; margin-bottom:20px;">
        Logged in as <b><%= userEmail %></b>
    </p>

    <form action="logout" method="post">
        <button class="btn">Logout</button>
    </form>
</div>

</body>
</html>
