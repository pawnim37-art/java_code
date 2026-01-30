
class Student {
    String name;
    int age;

    public void printinfo() {
        System.out.println(this.name);
        System.out.println(this.age);
    }

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

public class Oops {
    public static void main(String[] args) {
       // pen pen1 = new pen();
       // pen1.color= "blue";
       // pen1.type=  "gel";

      // pen pen2 = new pen();
     //pen2.color = "black";
    // pen2.type = "gel";

       // pen1.printColor();
       // pen2.printColor();

       Student s1 = new Student("pawni",19);
       

       s1.printinfo();

        

    }
    
}
