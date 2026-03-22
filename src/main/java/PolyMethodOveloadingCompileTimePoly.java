public class PolyMethodOveloadingCompileTimePoly {

    //no arguments
    void add(){
        System.out.println("No argument method");
    }

    void add(int a ,int b ){
        System.out.println("Addition of two number : "+(a+b));
    }

    void add(int a,double b){
        System.out.println("Addition of two number : "+(a+b));
    }

    public static void main(String[] args) {
        PolyMethodOveloadingCompileTimePoly obj = new PolyMethodOveloadingCompileTimePoly();
        obj.add();
        obj.add(2,3);
        obj.add(3,3.3);
    }


}
