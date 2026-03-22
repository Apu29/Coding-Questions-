import java.lang.reflect.Constructor;
// we cannot create object of abstract class in main method
// Both non abstract method and abstract method can be use in abstract class
abstract  class animal{
    abstract void walk();

     animal(){
        System.out.println("In animal Class");
    }
}

class tiger extends animal{


//    tiger(){
//        super();
//    }
    @Override
    void walk() {
        System.out.println("Tiger walk");
    }
}

class elephant extends animal{

    @Override
    void walk() {
        System.out.println("Elephant Walk");
    }
}

public class AbstractClass {

    public static void main(String[] args) {

//we can create reference of class animal but not able to
//		create the object the class in abstract method.
    animal a = new tiger() ;
    animal a1= new elephant();

    a.walk();
    a1.walk();

    }
}
