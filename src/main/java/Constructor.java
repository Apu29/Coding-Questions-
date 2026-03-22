class Student{
    String name;
    int age;

    Student(String n,int a) {
        name=n;
        age=a;
    }
    void display(){
            System.out.println("name :"+name+" age "+age);
        }

    }

public class Constructor {
    public static void main(String[] args) {

        Student s = new Student("Apoorva",30);
        s.display();
    }
}
////constructor is special type of method having same name as class name
////main purpose is to initialize the object
////constructor automatically called at the time of object creation