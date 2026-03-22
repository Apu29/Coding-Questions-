interface Animal{
    void sound();
}

class DOg implements Animal{

    @Override
    public void sound() {
        System.out.println("Dog bark ");
    }
}


public class InterfaceDemo {

    public static void main(String[] args) {
        Animal animal = new DOg();

        animal.sound();
    }
}
