class Shape{
    void draw(){
        System.out.println("No shape ");
    }
}

class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Circle shape");
    }
}

class Triangle extends  Shape{
    @Override
    void draw(){
        System.out.println("Trainagle Shape");
    }
}



public class PolyMethodOverridingRuntimePloy {
    public static void main(String[] args) {
        Shape obj ;
        obj = new Circle();
        obj.draw();

        obj=new Triangle();
        obj.draw();
    }
}
