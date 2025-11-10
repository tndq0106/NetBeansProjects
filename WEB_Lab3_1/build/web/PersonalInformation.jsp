<%-- 
    Document   : PersonalInformation
    Created on : 04-Mar-2023, 15:25:30
    Author     : mac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="style2.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <h1>
            Personal Information
        </h1>
        <hr>
        <div>
            <form class="form"  method="post" action="./GetInfor">
                <div>
                    <label for="id">ID</label>
                    <input id="id" name="id" type="text" value="IT090078"/>
                </div>
                <div>
                    <label for="name">Name</label>
                    <input id="name" name="name" type="text" value="Nguyen Thi Kieu Linh" />
                </div>
                <div>
                    <label for="email">Email</label>
                    <input id="email" name="email" type="text" value="ntkl@yahoo.com.vn"/>
                </div>
                <div>
                    <label for="gender" class="gender">Gender</label>
                        <div class="gender-type">
                            <label for="male" class="male">Male</label>
                            <input id="male" name="gender" value="Male" type="radio"/>
                            <label for="female" class="female">Female</label>
                            <input id="female" name="gender" value="Female" type="radio"/>
                        </div>
                    
                </div>
                <div>
                    <label for="major">Major</label>
                    <select name="major">
                    <option value="BA">Business Administration</option>
                    
                    </select>
                </div>
                <div>
                    <label for="textarea">Interesting Field</label>
                    <textarea id="textarea" name="textarea" row="4" cols="50">
                    Reading books, Swimming, etc.</textarea>
                </div>
            <button>Insert</button>
            <input class="button" type="button" value= Cancel>
            
            
            </form>
        </div>
    </body>
</html>
