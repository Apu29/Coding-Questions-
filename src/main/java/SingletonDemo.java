public class SingletonDemo {

    //static variable
    private static SingletonDemo instance;

    //private constructor
    private SingletonDemo(){

    }
    //public method
    public static SingletonDemo getInstance(){
        if(instance==null){
            instance= new SingletonDemo();
             }
        return instance;
    }

    public static void main(String[] args) {
        SingletonDemo s1 = SingletonDemo.getInstance();
        SingletonDemo s2 = SingletonDemo.getInstance();
        System.out.println(s1==s2);
    }

}
//A Singleton is a design pattern where:
//👉 Only ONE object of a class is created
//👉 That same object is used everywhere in the program
//Constructor → private
//✔ Static instance variable
//✔ Public method → getInstance()

//1. Bank Server
//👉 Only one central server handles all requests
//👉 Everyone connects to the same server
//
//One CEO in a company
//Everyone refers to the same person
//You don’t create multiple CEOs