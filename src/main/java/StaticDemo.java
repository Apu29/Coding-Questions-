public class StaticDemo {
    String studentName;
    //static varibale
    static String studentCollege ="MIT";


    StaticDemo(String studentName){
        this.studentName=studentName;
    }
    void display(){
        System.out.println(studentName+" - "+studentCollege
        );
    }


    //static method
    static void show(){
        System.out.println("Static method");
    }

    //static block
    //will execute first
    static{
        System.out.println("Static block ");
    }

    public static void main(String[] args) {
        StaticDemo obj = new StaticDemo("Apoorva");
        obj.display();
        StaticDemo.show();//no obj needed

    }

}

//static keyword in Java is used for memory management mainly.
//We can apply static keyword with variables, methods, blocks
//The static keyword means:
//
//👉 Belongs to the class, not to objects
//
//So you don’t need to create an object to use it.


//this keyword refers to the current object in Java.
//👉 It is used to differentiate instance variables from parameters.
//👉 It can also be used to call current class methods and constructors.