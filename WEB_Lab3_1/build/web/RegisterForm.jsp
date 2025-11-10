<%-- 
    Document   : RegisterForm
    Created on : 06-Mar-2023, 20:05:01
    Author     : mac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <link href="style3.css" rel="stylesheet" type="text/css"/>
    </head>
    <body>
        <h1>
            School of Computer Science & Engineering
        </h1>
        <hr>
        <h2> Register Form</h2>
        <div>
            <form class="form"  method="post" action="./RegisterCourse">
                <div>
                    <label class="form-label" for="name">FullName</label>
                    <input id="name" name="name" type="text" />
                </div>
                <div>
                    <label class="form-label" for="id">ID</label>
                    <input id="id" name="id" type="text" />
                </div>
                <div>
                    <label class="form-label" for="email">Email</label>
                    <input id="email" name="email" type="email" />
                </div>
                <div>
                    <label class="form-label" for="gender" >Gender</label>
                        <div class="gender-type">
                            
                            <input id="male" name="gender" value="Male" type="radio"/>
                            <label for="male" class="male">Male</label>
                            
                            <input id="female" name="gender" value="Female" type="radio"/>
                            <label for="female" class="female">Female</label>
                        </div>
                    
                </div>
                <div>
                    <label class="form-label" for="field">Field of study</label>
                    <select name="field">
                    <option value="CS">CS</option>
                    <option value="CS">CE</option>
                    <option value="NE">NE</option>
                    </select>
                </div>
                <div>
                    <label for="checkbox" class="form-label"><div>List of subjects</div></label>
                    <div class="subject">
                        <input type="checkbox" id="check1" name="check" value="Principle of EE1">
                        <label for="check"> Principle of EE1</label><br>
                        <input type="checkbox" id="check2" name="check" value="Computer Network">
                        <label for="check"> Computer Network</label><br>
                        <input type="checkbox" id="check3" name="check" value="Web Applocation Development">
                        <label for="check"> Web Applocation Development</label><br>
                        <input type="checkbox" id="check4" name="check" value="Object Oriented Programing">
                        <label for="check"> Object Oriented Programing</label><br>
                        <input type="checkbox" id="check5" name="check" value="Computer Graphics">
                        <label for="check"> Computer Graphics</label><br><br>
                    </div>                
                </div>
                <div>
                    <label class="form-label" for="textarea">Comments</label>
                    <textarea id="textarea" name="textarea" row="4" cols="50">
                    </textarea>
                </div>
            
            <button>Submit</button>
            <input class="button" type="reset" value= Reset>
            
            </form>
        </div>
    </body>
</html>
