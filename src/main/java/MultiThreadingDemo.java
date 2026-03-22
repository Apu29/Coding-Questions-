class MyClasss implements Runnable{

    @Override
    public void run() {
        for(int n=1;n<=5;n++){
            System.out.println("Child Thread");
            try{
                Thread.sleep(500);
            }catch(InterruptedException e){
                e.printStackTrace();

            }
        }
    }
}

public class MultiThreadingDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread obj = new Thread(new MyClasss());
        obj.start();
        for(int w=1;w<=5;w++){
            System.out.println("Main Thread");
            Thread.sleep(500);
        }
    }
}
