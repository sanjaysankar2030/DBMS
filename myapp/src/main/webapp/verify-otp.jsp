<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Enter OTP</title>
    <style>
        * { box-sizing: border-box; margin: 0; padding: 0; }
        body {
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            background: #f0f2f5;
            display: flex; justify-content: center; align-items: center;
            min-height: 100vh;
        }
        .card {
            background: white; padding: 40px; border-radius: 12px;
            box-shadow: 0 4px 20px rgba(0,0,0,0.1);
            width: 100%; max-width: 420px; text-align: center;
        }
        .icon { font-size: 52px; margin-bottom: 16px; }
        h2 { color: #333; margin-bottom: 8px; }
        .subtitle { color: #666; margin-bottom: 28px; font-size: 14px; line-height: 1.5; }
        .otp-display {
            background: #E3F2FD; color: #1565C0;
            padding: 16px; border-radius: 8px;
            font-size: 28px; font-weight: 700;
            letter-spacing: 10px; margin-bottom: 20px;
        }
        input[name="otp"] {
            width: 100%; padding: 16px; border: 1.5px solid #ddd;
            border-radius: 8px; font-size: 28px; text-align: center;
            letter-spacing: 14px; margin-bottom: 16px;
            transition: border-color 0.2s;
        }
        input[name="otp"]:focus { outline: none; border-color: #1976D2; }
        button {
            width: 100%; padding: 12px; background: #1976D2; color: white;
            border: none; border-radius: 8px; font-size: 16px;
            cursor: pointer; font-weight: 600; transition: background 0.2s;
        }
        button:hover { background: #1565C0; }
        .alert { padding: 10px 14px; border-radius: 8px; font-size: 14px; margin-bottom: 16px; }
        .error { background: #FFEBEE; color: #C62828; border-left: 4px solid #C62828; }
        .back { margin-top: 20px; font-size: 14px; }
        .back a { color: #1976D2; text-decoration: none; font-weight: 500; }
        .back a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="card">
    <div class="icon">🔐</div>
    <h2>Enter Your OTP</h2>
    <p class="subtitle">
        Use the OTP below to complete your login.<br>
        It is valid for one use only.
    </p>

    <%-- Display generated OTP on screen --%>
    <% String generatedOTP = (String) session.getAttribute("generatedOTP"); %>
    <% if (generatedOTP != null) { %>
        <div class="otp-display">Your OTP: <%= generatedOTP %></div>
    <% } %>

    <%-- Display error if OTP was wrong --%>
    <% String error = (String) request.getAttribute("error"); %>
    <% if (error != null) { %>
        <div class="alert error"><%= error %></div>
    <% } %>

    <form action="${pageContext.request.contextPath}/verify-otp" method="post">
        <input type="text" name="otp" maxlength="6"
               placeholder="000000" pattern="\d{6}" required autofocus>
        <button type="submit">Verify OTP</button>
    </form>

    <div class="back">
        <a href="${pageContext.request.contextPath}/login">← Back to Login</a>
    </div>
</div>
</body>
</html>
<!--
 mvn clean package
cp target/myapp.war apache-tomcat-10.1.55/webapps/
./apache-tomcat-10.1.55/bin/shutdown.sh
./apache-tomcat-10.1.55/bin/startup.sh
-->