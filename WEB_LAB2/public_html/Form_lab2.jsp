<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="./style.css" />
    <title>Document</title>
</head>
<body>
    <section class="form-web">
        <div class="form-web__title">
            <h2 class="form-web__title--big">
                School of Comouter Science & Engineering
            </h2>
        </div>
        <hr width="100%" size="1px"color="#777777" />
            <h3>Register Form</h3>
        <div class="form-web__details">
            <form class="form"  method="post" action="Result.jsp"> 
                <div class="form__group">
                    <label for="name" class="form__label">Full name</label>
                    <input id="name" name="name" type="text" class="form__input"  required>
                </div>
                <div class="form__group">
                    <label for="id" class="form__label">ID</label>
                    <input id="id" name="id" type="text" class="form__input" required>
                </div>
                <div class="form__group">
                    <label for="email" class="form__label">Email</label>
                    <input id="email" name="email" type="email" class="form__input" required>
                </div>
                <div class="form__group">
                    <div class="form__radio-group">
                        <label for="gender" class="form__radio-title">
                            Gender
                        </label>
                        <input type="radio" class="form__radio-input" id="male" name="gender" value="Male">
                        <label for="male" class="form__radio-label">
                            <span class="form__radio-button"></span>
                            Male
                        </label>
                        <input type="radio" class="form__radio-input" id="female" name="gender"value="Female" >
                        <label for="female" class="form__radio-label">
                            <span class="form__radio-button"></span>
                            Female
                        </label>
                    </div>
                </div>
                <div class="form__group">
                    <Label for="dropdown" class="form__label">Fiel of study</Label>
                    <SELECT class="dropdown-list" name="study">
                        <OPTION VALUE="DS">DS
                        <OPTION VALUE="CS">CS
                        <OPTION VALUE="CE">CE
                    </SELECT>
                </div>
                <div class="form__group">
                    <div class="form__group--title">
                        <Label for="checkbox" class="form__label">list of subjects</Label>
                    </div>
                    <div class="form__group--details">
                        <input type="checkbox" id="sub1" name="sub1" value="Principle of EE1">
                        <label for="sub1"> Principle of EE1</label><br>
                        <input type="checkbox" id="sub2" name="sub2" value="Computer Network">
                        <label for="sub2"> Computer Network</label><br>
                        <input type="checkbox" id="sub3" name="sub3" value="Web Applocation Development">
                        <label for="sub3"> Web Applocation Development</label><br>
                        <input type="checkbox" id="sub4" name="sub4" value="Object Oriented Programing">
                        <label for="sub4"> Object Oriented Programing</label><br>
                        <input type="checkbox" id="sub5" name="sub5" value="Computer Graphics">
                        <label for="sub5"> Computer Graphics</label><br><br>
                    </div>
                </div>
                <div class="form__group">
                    <div class="form__text2">
                        <label for="w3review">Comment</label>
                        <textarea id="w3review" name="w3review" rows="4" cols="50">
                        </textarea>
                    </div>
                </div>
                <div class="form__group">
                    <input type="Submit" value= Submit>
                    <button class="Cancel">Cancel</button>
                </div>
            </form>
        </div>
    </section>

</body>

</html>