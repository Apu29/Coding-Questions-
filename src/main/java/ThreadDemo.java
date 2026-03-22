//class MyClass extends Thread{
//    public void run(){
//        System.out.println("Thread is running");
//    }
//}
//
//public class ThreadDemo {
//    public static void main(String[] args) {
//        MyClass obj = new MyClass();
//        obj.start();
//    }
//}

class MyClass implements Runnable{

    @Override
    public void run() {
        System.out.println("Thread is running");
    }
}
public class ThreadDemo {
    public static void main(String[] args) {
        Thread obj = new Thread(new MyClass());
        obj.start();
    }
}

//Thread is a lightweight process that allows concurrent execution.
//👉 It is used to perform multiple tasks simultaneously.
//👉 It can be created using Thread class or Runnable interface.