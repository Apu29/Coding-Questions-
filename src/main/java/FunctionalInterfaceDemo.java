@FunctionalInterface
interface myInterface{
    //only one abstract method
    void show();

    //default method
    default void greet(){
        System.out.println("In Default method");
    }

    //static method
    static void info(){
        System.out.println("In Static method");
    }

}


public class FunctionalInterfaceDemo {

    public static void main(String[] args) {

//    myInterface obj = new myInterface() {
//        @Override
//        public void show() {
//            System.out.println("Hello from Abstract method");
//        }
//        };

        //lambda expression
        myInterface obj = ()->System.out.println("Hello from Abstract method");

            //calling abstract
            obj.show();
            //calling default
            obj.greet();
            //calling static //cannot create object of static method belong to class
            myInterface.info();


}
}
