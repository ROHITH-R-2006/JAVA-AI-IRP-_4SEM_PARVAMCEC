// Syntax:

// class ClassName {

// data members

// member_functions();

// }

// Class is a blueprint

// Object is an instance of class or real-world entity



class Student {

    String name;

    String usn;

    String branch;

    int semester;



    void addInfo(String Name, String USN, String Branch, int sem){

        name = Name;

        usn = USN;

        branch = Branch;

        semester = sem;

    }



    void showInfo(){

        System.out.println("Student Details are as follows:");

        System.out.println("Name: " + name);

        System.out.println("USN: " + usn);

        System.out.println("Branch: " + branch);

        System.out.println("Semester: " + semester);

    }

}



public class ClassAndObject {

    public static void main(String[] args){

        // Object(stu1) is created for the Student Class

        Student stu1 = new Student();

        stu1.addInfo("Akshay Rao", "1RI18IS100", "ISE", 9);

        stu1.showInfo();



        // stu2 object is initialed here

        // ClassName ObjName = new ClassName();

        Student stu2 = new Student();

        // Directly assigning the values for the data members

        // 2nd way of assigning the values without setter

        stu2.name = "Ajay Rao";

        stu2.usn = "1CE20CS001";

        stu2.branch = "CSE";

        stu2.semester = 5;  



        stu2.showInfo();

    }

}