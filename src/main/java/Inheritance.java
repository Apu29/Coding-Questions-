
class Employee{
    int id;
    String name;

    public void show(){
        System.out.println("in show class");
    }
}

public class Inheritance extends  Employee{

    @Override

    public void show() {
        id=1;
        name="Apoorva";
        System.out.println("Employee ID is "+id+" and name "+name);
    }

    public static void main(String[] args) {
        Inheritance obj = new Inheritance();
        obj.show();
    }

}
//60. What does Java's inheritance mean?
//Inheritance in Java means a class can use the features of another class.
// This helps to reuse code and make things simpler.
//
//61. Can a class extend itself?
//No, a class in Java cannot extend itself. If it tries, it will cause an error.
//
//62. Why is multiple inheritance not possible in Java?
//Java avoids using multiple inheritance because it can make things complicated, such as when two parent classes have methods that conflict.
//
//63. What is the difference between inheritance and composition?
//- Inheritance: One class gets its features from another class.
//- Composition: A class is made using parts from other classes, which can be more flexible.
