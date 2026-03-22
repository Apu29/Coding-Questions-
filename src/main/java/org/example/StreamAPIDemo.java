package org.example;

import java.util.ArrayList;
import java.util.List;

public class StreamAPIDemo {
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>();
        integerList.add(11);
        integerList.add(14);
        integerList.add(18);

        integerList.stream().filter(i->i%3==0).forEach(System.out::println);




    }

}


//👉 Stream API is used to process collections (like List, Map) in a clean and functional way.
//✔ Uses lambda expressions
//👉 It supports operations like filter, map, and reduce.
//👉 It makes code concise and improves readability.