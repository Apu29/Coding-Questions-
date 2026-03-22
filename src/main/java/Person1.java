import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Person1 implements Comparator<Person1> {
    private int age;
    private String name ;

    public Person1(int age, String name) {
        this.age = age;
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person1{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args) {




        List<Person1> people1 = new ArrayList<>();
        people1.add(new Person1(30, "Apoorva"));
        people1.add(new Person1(2, "Geetika"));
        people1.add(new Person1(32, "Kaumudi"));
        people1.add(new Person1(28, "Mohit"));

        people1.sort(Comparator.comparing(Person1::getAge).reversed());
        for (Person1 prsn1 : people1) {
            System.out.println(prsn1);
        }

        people1.sort(Comparator.comparing(Person1::getName).reversed());
        for (Person1 prsn1 : people1) {
            System.out.println(prsn1);
        }
    }


    @Override
    public int compare(Person1 o1, Person1 o2) {
        return o1.getName().compareTo(o2.getName());
    }
}
