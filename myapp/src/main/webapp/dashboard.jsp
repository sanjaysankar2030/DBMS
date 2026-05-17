<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    // Guard: redirect to login if not logged in
    if (session.getAttribute("userId") == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
    String userName  = (String) session.getAttribute("userName");
    String userEmail = (String) session.getAttribute("userEmail");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f0f2f5; min-height: 100vh;
        }
        nav {
            background: #1976D2; color: white;
            padding: 16px 32px;
            display: flex; justify-content: space-between; align-items: center;
        }
        nav .brand { font-size: 20px; font-weight: 700; }
        nav a {
            color: white; text-decoration: none;
            background: rgba(255,255,255,0.15);
            padding: 8px 16px; border-radius: 6px; font-size: 14px;
            transition: background 0.2s;
        }
        nav a:hover { background: rgba(255,255,255,0.25); }
        .container {
            max-width: 700px; margin: 60px auto; padding: 0 16px;
        }
        .card {
            background: white; padding: 40px; border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.08); text-align: center;
        }
        .avatar {
            width: 72px; height: 72px; border-radius: 50%;
            background: #1976D2; color: white;
            font-size: 28px; font-weight: 700;
            display: flex; align-items: center; justify-content: center;
            margin: 0 auto 20px;
        }
        h2 { color: #333; margin-bottom: 8px; }
        .email { color: #888; font-size: 14px; margin-bottom: 24px; }
        .badge {
            display: inline-block;
            background: #E8F5E9; color: #2E7D32;
            padding: 6px 14px; border-radius: 20px; font-size: 13px; font-weight: 600;
        }
    </style>
</head>
<body>

<nav>
    <span class="brand">MyApp</span>
    <a href="${pageContext.request.contextPath}/logout">Log Out</a>
</nav>

<div class="container">
    <div class="card">
        <div class="avatar"><%= userName.substring(0,1).toUpperCase() %></div>
        <h2>Hello, <%= userName %>!</h2>
        <p class="email"><%= userEmail %></p>
        <span class="badge">✅ Logged in via OTP</span>
    </div>
</div>

</body>
</html>
