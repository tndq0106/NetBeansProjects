<%-- 
    Document   : login
    Created on : 16-Mar-2023, 21:10:57
    Author     : mac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register Account</title>
        <link href="https://fonts.googleapis.com/css?family=ZCOOL+XiaoWei" rel="stylesheet">
        <link href="style.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <div class="container">
            <div class="regbox box">
                <h1>Login Account</h1>
                <form action="./login" method="post">
                    <label for="user">Username</label>
                    <input type="text" placeholder="Username" name="username" required>
                    
                    <label for="password">Password</label>
                    <input type="password" placeholder="Password" name="password" required>
                    <input type="submit" value="Login">
                    
                </form>
            </div>
        </div>
    </body>
</html>