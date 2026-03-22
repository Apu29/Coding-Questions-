import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Person implements Comparable<Person>{

    private int age;
    private String name ;

    public Person(int age, String name) {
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
        return "Person{" +
                "age=" + age +
                ", name='" + name + '\'' +
                '}';
    }

    public static void main(String[] args) {


    List<Person> people = new ArrayList<>();
        people.add(new Person(30,"Apoorva"));
        people.add(new Person(2,"Geetika"));
        people.add(new Person(32,"Kaumudi"));
        people.add(new Person(28,"Mohit"));

        //normal output
      Collections.sort(people);
    for(Person prsn:people){
        System.out.println(prsn);
    }

    }

//    @Override
//    public int compareTo(Person o) {
//        return Integer.compare(this.age,o.age);
//    }

    //sort by one field only
    @Override
    public int compareTo(Person o) {
        return this.name.compareTo(o.name);
    }
}

//🔹 Comparable
//
//Package: java.lang
//
//Purpose: Defines natural sorting order of objects
//
//Method: compareTo(T o)
//
//Where implemented? Inside the class itself
//
//Modification: Requires modifying the original class
//
//Sorting logic: Only one default sorting logic

//🔹 Comparator
//
//Package: java.util
//
//Purpose: Defines custom sorting order
//
//Method: compare(T o1, T o2)
//
//Where implemented? Separate class or lambda
//
//Modification: No need to modify original class
//
//Sorting logic: Can have multiple sorting logics