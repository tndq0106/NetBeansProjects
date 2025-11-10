/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package lab3.PersonStudentStaff;

/**
 *
 * @author mac
 */
public class Main {
    public static void main(String[] args) {
        Staff staff1 = new Staff("Quyen", "BienHoa", "IU",20 );
        Student student1 = new Student("Hoa","DakNong","IT",2001,40);
        System.out.println(staff1.toString());
        System.out.println(student1.toString());
    }
}

