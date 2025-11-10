<%-- 
    Document   : ThreeParams
    Created on : 28-Feb-2023, 09:24:25
    Author     : mac
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Exercise1</title>
        <link href="style1.css" rel="stylesheet" type="text/css"/>
    </head>
<body>
    <h3>Conllect Three Parameters</h3>
    <form class="form"  method="post" action="./GetThreeParam"> 
	<div >
          <label for="name">First Parameter</label>
          <input id="name" name="name1" type="text" required>
        </div>
        <div class="group">
          <label for="name">Second Parameter</label>
          <input id="name" name="name2" type="text" required>
        </div>
        <div class="group">
          <label for="name">Third Parameter</label>
          <input id="name" name="name3" type="text" required>
        </div>
        <input class="button" type="Submit" value= Submit>
    </form>
</body>
</html>
