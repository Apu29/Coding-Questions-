package coding;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Instagram_Questions {
    public static void main(String[] args) {
        //Reverse a string using stream
        String str = "Happy Weekend ";
        String revStr = new StringBuffer(str).reverse().toString();
        String revStr1 = Stream.of(str.split("")).reduce("", (a, b) -> b + a);
        System.out.println(revStr);
        System.out.println(revStr1);

        //merge List remove duplicate
        List<Integer> l1 = Arrays.asList(1, 2, 3, 4, 5, 6);
        List<Integer> l2 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        List<Integer> integerList = Stream.concat(l1.stream(), l2.stream()).sorted().distinct().toList();
        System.out.println(integerList);

        //find largest and second largest
        int largest = l2.stream().sorted(Comparator.reverseOrder()).findFirst().get();
        int secondLargest = l2.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(largest);
        System.out.println(secondLargest);

        //find all the missing number
        int[] arr1 = {1, 2, 1, 2, 5, 8};
        int min = Arrays.stream(arr1).min().getAsInt();
        int max = Arrays.stream(arr1).max().getAsInt();

        Set<Integer> uniqueInt = Arrays.stream(arr1)
                .boxed()
                .collect(Collectors.toSet());

        List<Integer> missingNum = IntStream.rangeClosed(min, max)
                .boxed()
                .filter(i -> !uniqueInt.contains(i))
                .toList();
        System.out.println(missingNum);

        //find the character occurs only once
        String strr = "programming";
        Map<Character, Long> strrMap = strr.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
        List<Character> uniqueStr = strrMap.entrySet().stream()
                .filter(i -> i.getValue() == 1)
                .map(Map.Entry::getKey)
                .toList();
        System.out.println(uniqueStr);

        //find first repeating chara

        Character firstChar = strrMap.entrySet().stream().filter(i -> i.getValue() > 1).map(Map.Entry::getKey).findFirst().get();
        System.out.println(firstChar);

        Character firstNonRepChar = strrMap.entrySet().stream().filter(i -> i.getValue() == 1).map(Map.Entry::getKey).findFirst().get();
        System.out.println(firstNonRepChar);


        List<String> newList = Arrays.asList("cat","cat","dog");//2
        List<String> newList1 = Arrays.asList("dog","dog","lion","tiger","tiger");//4

        Map<String, Long> newList12 = newList1.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(newList12);
        Map<String, Long> stringLongEntry1 = newList12.entrySet().stream().filter(i->i.getValue()>1).collect(Collectors.toMap(
                Map.Entry::getKey,
                Map.Entry::getValue
        ));
        System.out.println(stringLongEntry1);
        long count = stringLongEntry1.values().stream().mapToLong(Long::longValue).sum();
        System.out.println(count);


    }
}
