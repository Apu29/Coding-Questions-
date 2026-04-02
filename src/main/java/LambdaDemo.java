import org.w3c.dom.ls.LSOutput;

interface Add{
    int add(int a,int b);
}


public class LambdaDemo {
    public static void main(String[] args) {

        //lambda expression without return type
        Add obj = (a,b)->(a*b);
        System.out.println(obj.add(10,4));


    //lambda expression with return type

    Add obj1 = (a,b)->{return (a+b);};
        System.out.println(obj1.add(10,5));

        Add obj2 = (a,b)->(a%b);
        System.out.println(obj2.add(10,3));
}
}
