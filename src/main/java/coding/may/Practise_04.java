package coding.may;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_04 {
    public static void main(String[] args) {
        // 1. Separate even and odd numbers
        // Twist: Store result in Map<Boolean, List<Integer>>
        List<Integer> q1_numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> collect = q1_numbers.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even Number : " + collect.get(true));
        System.out.println("Odd Number : " + collect.get(false));

        // 2. Check if all numbers are odd
        // Twist: Do without using allMatch()
        List<Integer> q2_numbers = Arrays.asList(1, 3, 5, 7, 9);
        boolean allMatch = q2_numbers.stream().noneMatch(i -> i % 2 == 0);
        if (allMatch) {
            System.out.println("Odd Number Only");
        } else {
            System.out.println("Even Odd Number ");
        }
        // 3. Remove duplicates
        // Twist: Maintain insertion order
        List<Integer> q3_duplicates = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
        List<Integer> integerList = q3_duplicates.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(integerList);

        // 4. Character frequency
        // Twist: Return top 2 frequent characters
        String q4_string = "programming";
        Map<Character, Long> objectLongMap = q4_string.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<Character, Long> collect1 = objectLongMap.entrySet().stream().sorted(Map.Entry.<Character, Long>comparingByValue().reversed())
                .limit(2)
                .collect(Collectors.toMap(
                        Map.Entry::getKey, Map.Entry::getValue
                ));
        System.out.println(objectLongMap);
        System.out.println(collect1);

        // 5. Element frequency
        // Twist: Sort by frequency descending
        List<Integer> q5_list = Arrays.asList(10, 20, 10, 30, 20, 10);
        List<Map.Entry<Integer, Long>> collect2 = q5_list.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream().sorted(Map.Entry.<Integer, Long>comparingByValue().reversed()).collect(Collectors.toList());
        System.out.println(collect2);

        // 6. Sort decimals
        // Twist: Round to 1 decimal before sorting reverse
        List<Double> q6_decimals = Arrays.asList(3.44, 1.27, 5.68, 2.19);
        List<Double> doubleList = q6_decimals.stream()
                .map(d -> Math.round(d * 10.0) / 10.0)
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());
        System.out.println(doubleList);

        // 7. Join strings
        // Twist: Skip words < 3 length
        List<String> q7_languages = Arrays.asList("Java", "Python", "C++", "Morning");
        String collect3 = q7_languages.stream()
                .filter(i -> i.length() > 3)
                .collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect3);

        // 8. Multiples of 5
        // Twist: Square them
        List<Integer> q8_numbers = Arrays.asList(3, 5, 10, 12, 15, 18, 20);
        List<Integer> collect4 = q8_numbers.stream()
                .filter(i -> i % 5 == 0)
                .map(i -> i * i)
                .collect(Collectors.toList());
        System.out.println(collect4);

        // 9. Vowel count
        // Twist: Count vowels & consonants separately
        String q9_string = "ChatGPT";
        List<Character> vowels = q9_string.toLowerCase().chars().mapToObj(i -> (char) i).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.toList());
        List<Character> consonants = q9_string.toLowerCase().chars().mapToObj(i -> (char) i).filter(i -> "aeiou".indexOf(i) == -1).collect(Collectors.toList());
        System.out.println(vowels);
        System.out.println(consonants);

        // 10. Min & Max
        // Twist: Single traversal
        List<Integer> q10_list = Arrays.asList(5, 2, 9, 1, 7);
        Integer mn = q10_list.stream().min(Comparator.naturalOrder()).get();
        System.out.println(mn);
        Integer mx = q10_list.stream().max(Comparator.naturalOrder()).get();
        System.out.println(mx);

        IntSummaryStatistics statistics = q10_list.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println("Min : " + statistics.getMin());
        System.out.println("Max : " + statistics.getMax());


        // 11. Merge arrays
        // Twist: Return sorted
        int[] q11_arr1 = {5, 2, 8};
        int[] q11_arr2 = {3, 7, 1};
        int[] array = IntStream.concat(Arrays.stream(q11_arr1), Arrays.stream(q11_arr2)).sorted().distinct().toArray();
        System.out.println(Arrays.toString(array));


        // 12. Merge without duplicates
        // Twist: Preserve first array order
        int[] q12_arr1 = {1, 2, 3, 4, 15};
        int[] q12_arr2 = {3, 4, 5, 6};
        int[] toArray = IntStream.concat(Arrays.stream(q12_arr1), Arrays.stream(q12_arr2)).distinct().toArray();
        System.out.println(Arrays.toString(toArray));


        // 13. Top 3 min & max
        // Twist: Single stream pipeline
        List<Integer> q13_numbers = Arrays.asList(10, 5, 8, 20, 3, 25, 1);
        List<Integer> threeMin = q13_numbers.stream().sorted().limit(3).collect(Collectors.toList());
        List<Integer> threeMax = q13_numbers.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println(threeMin);
        System.out.println(threeMax);

        // 14. Anagram
        // Twist: Ignore case & spaces
        String q14_s1 = "Listen";
        String q14_s2 = "Silent";
        q14_s1 = Stream.of(q14_s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        q14_s2 = Stream.of(q14_s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (q14_s1.equals(q14_s2)) {
            System.out.println("Words are anagram");
        } else {
            System.out.println("Words are not anagram");
        }

        // 15. Sum of digits
        // Twist: Handle negative numbers
        int q15_number = -12345;
        Integer collect5 = Stream.of(String.valueOf(Math.abs(q15_number)).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(collect5);

        // 16. Factorial
        // Twist: Use streams
        int q16_number = 5;
        int reduce = IntStream.rangeClosed(1, q16_number).reduce(1, (a, b) -> a * b);
        System.out.println(reduce);

        // 17. Second largest
        // Twist: Handle duplicates
        int[] q17_array = {10, 5, 20, 8, 15, 20};
        Integer secondLargest = Arrays.stream(q17_array).boxed().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
        System.out.println(secondLargest);

        // 18. Sort by length
        // Twist: If same length → lexicographically
        List<String> q18_words = Arrays.asList("Java", "Apoo", "C", "Python", "Go");
        List<String> lengthSort = q18_words.stream()
                .sorted(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()))
                .collect(Collectors.toList());
        System.out.println(lengthSort);

        // 19. Sum & Average
        // Twist: Use IntSummaryStatistics
        int[] q19_array = {10, 20, 30, 40};
        IntSummaryStatistics intSummaryStatistics = Arrays.stream(q19_array).summaryStatistics();
        System.out.println("Sum :" + intSummaryStatistics.getSum());
        System.out.println("Avaerage : " + intSummaryStatistics.getAverage());

        // 20. Common elements
        // Twist: No nested streams
        int[] q20_arr1 = {1, 2, 3, 4};
        int[] q20_arr2 = {3, 4, 5, 6};
        int[] toArray1 = Arrays.stream(q20_arr1).filter(i -> Arrays.stream(q20_arr2).anyMatch(j -> i == j)).toArray();
        System.out.println(Arrays.toString(toArray1));

        // 21. Reverse words
        // Twist: Keep spaces intact
        String q21_sentence = "Java   Stream   API".trim().replaceAll("\\s+", " ");
        String rev = new StringBuffer(q21_sentence).reverse().toString();
        System.out.println(rev);

        // 22. Reverse string
        // Twist: In-place
        String q22_string = "Hello";
        StringBuilder collect6 = Stream.of(q22_string.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append);
        System.out.println(collect6);

        // 23. Natural numbers
        // Twist: Skip multiples of 3
        int q23_limit = 10;
        IntStream.rangeClosed(1, q23_limit).filter(i -> i % 3 != 0).forEach(System.out::println);

        // 24. Reverse array
        // Twist: Streams only
        int[] q24_array = {1, 2, 3, 4, 5};
        int[] toArray2 = IntStream.range(0, q24_array.length).map(i -> q24_array[q24_array.length - 1 - i]).toArray();
        System.out.println(Arrays.toString(toArray2));

        // 25. Even numbers
        // Twist: Infinite stream
        int q25_limit = 10;
        IntStream.range(1, q25_limit).map(i -> i * 2).forEach(System.out::println);

        // 26. Most repeated element
        // Twist: If tie → smallest
        int[] q26_array = {1, 2, 3, 2, 4, 2, 5};
        Map<Integer, Long> collect7 = Arrays.stream(q26_array).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map.Entry<Integer, Long> mostRep = collect7.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(mostRep);

        // 27. Palindrome
        // Twist: Ignore special chars
        String q27_string = "madam";
        boolean palindrome = IntStream.rangeClosed(1, q27_string.length() / 2).allMatch(i -> q27_string.charAt(i) == q27_string.charAt(q27_string.length() - i - 1));
        if (palindrome) {
            System.out.println("palindrome");

        } else {
            System.out.println("not palindrome");
        }
        // 28. Prime number
        // Twist: Optimize
        int q28_number = 17;
        boolean isPrime = q28_number > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(q28_number)).noneMatch(i -> q28_number % i == 0);
        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number ");
        }

        // 29. Armstrong number
        // Twist: Generic for any digits
        int q29_number = 153;
        int len = String.valueOf(q29_number).length();
        int sumArm = Stream.of(String.valueOf(q29_number).split(""))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, len))
                .sum();
        if (q29_number == sumArm) {
            System.out.println("Number are armstrong");
        } else {
            System.out.println("Numbr not armSTrong");
        }

        // 30. Strings starting with number
        // Twist: Use regex
        List<String> q30_list = Arrays.asList("1apple", "banana", "3cat", "dog");
        List<String> collect8 = q30_list.stream().filter(i -> Character.isDigit(i.charAt(0))).collect(Collectors.toList());
        System.out.println(collect8);

        // 31. Extract duplicates
        // Twist: Return count also
        int[] q31_array = {1, 2, 3, 2, 4, 5, 1, 6};
        Set<Integer> uniqueSEt = new HashSet<>();
        Set<Integer> duplicateSet = Arrays.stream(q31_array).boxed().filter(i -> !uniqueSEt.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateSet);

        // 32. Duplicate characters
        // Twist: Case insensitive
        String q32_string = "Programming".toLowerCase();
        Set<String> uniquestring = new HashSet<>();
        Set<String> duplicateString = Stream.of(q32_string.split("")).filter(i -> !uniquestring.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateString);

        // 33. First repeated char
        String q33_string = "stress is not the enemy its and opportunity ".replaceAll("\\s+", "");
        LinkedHashMap<String, Long> hashMap = Stream.of(q33_string.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        String firstReoEle = hashMap.entrySet().stream().filter(i -> i.getValue() > 1).map(i -> i.getKey()).findFirst().get();
        // 34. First non-repeated char
        String firstNonReoEle = hashMap.entrySet().stream().filter(i -> i.getValue() == 1).map(i -> i.getKey()).findFirst().get();
        System.out.println(firstReoEle);
        System.out.println(firstNonReoEle);
        System.out.println(hashMap);


        // 35. Fibonacci
        // Twist: Stream.iterate()
        int q35_limit = 10;
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]}).limit(10).map(f -> f[0]).forEach(System.out::println);

        // 36. Odd numbers
        // Twist: Parallel stream
        int q36_limit = 10;
        IntStream.rangeClosed(0, q36_limit).map(i -> i * 2 + 1).forEach(System.out::println);

        // 37. Last element
        // Twist: Without index
        int[] q37_array = {10, 20, 30, 40, 50};
        Integer lastEle = Arrays.stream(q37_array).boxed().skip(q37_array.length - 1).findFirst().get();
        System.out.println(lastEle);

        // 38. Age calculation
        // Twist: Years, months, days
        LocalDate q38_dob = LocalDate.of(2000, 5, 15);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(q38_dob, today));

        // 39. Date formatting
        // Twist: Multiple formats
        DateTimeFormatter form = DateTimeFormatter.ofPattern("dd-YYYY-MMMM");
        System.out.println(q38_dob.format(form));

        // 40. String immutability
        // Twist: Show reference behavior
        String q40_string = "Hello";
        String q40 = q40_string.concat(" World ");
        System.out.println(q40_string);

        // 41. Move zeros
        // Twist: Maintain order
        int[] q41_array = {1, 0, 2, 0, 3, 4, 0, 5};
        int[] toArray3 = IntStream.concat(Arrays.stream(q41_array).filter(i -> i != 0), Arrays.stream(q41_array).filter(i -> i == 0)).toArray();
        System.out.println(Arrays.toString(toArray3));


        // 42. Sort map
        // Twist: Then sort by key
        Map<String, Integer> q42_map = new HashMap<>();
        q42_map.put("A", 5);
        q42_map.put("B", 2);
        q42_map.put("C", 8);
        q42_map.put("D", 1);
        q42_map.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByKey().reversed()).forEach(System.out::println);

        // 43. Special reduce
        // Twist: Explain identity
        int q43_a = 7;
        int q43_b = 11;


        // 44. String list → characters
        // Twist: Remove duplicates
        List<String> q44_list = Arrays.asList("Java", "Stream");
        List<Character> collect11 = q44_list.stream().flatMap(i -> i.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(collect11);

        // 45. Group by length
        // Twist: Sort groups by size
        List<String> q45_list = Arrays.asList("Java", "is", "fun", "Stream", "API");
        Map<Integer, List<String>> collect9 = q45_list.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect9);

        // 46. Missing number
        // Twist: XOR approach
        int[] q46_array = {1, 2, 3, 5, 6};
        int lengthh = q46_array.length+1;
        int missingNumber = IntStream.rangeClosed(1,lengthh).sum()-Arrays.stream(q46_array).sum();
        System.out.println(missingNumber);

        // 47. Camel case
        // Twist: Normalize casing
        String q47_input = "heLLOworLDfrOmjAVA";
        String s = Stream.of(q47_input.split("(?=[A-Z])"))
                .map(ii -> ii.substring(0, 1).toUpperCase() + ii.substring(1).toLowerCase())
                .collect(Collectors.joining());
        System.out.println(s);

        // 48. List to Map
        // Twist: Handle duplicates
        List<String> q48_list = Arrays.asList("A", "B", "C");
        Map<String,Integer> R = IntStream.range(0, q48_list.size()).boxed().collect(Collectors.toMap(q48_list::get, i -> i,(v1,v2)->v1));
        System.out.println(R);

        // 49. Stream to Array
        // Twist: Typed array
        List<Integer> q49_list = Arrays.asList(1, 2, 3, 4);
        Object[] objects = q49_list.stream().toArray();
        System.out.println(Arrays.toString(objects));

        // 50. Flatten nested list
        // Twist: Handle null safely
        List<List<Integer>> q50_nested = Arrays.asList(
                Arrays.asList(1, 2),
                null,
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        List<Integer> collect10 = q50_nested.stream().filter(Objects::nonNull).flatMap(List::stream).collect(Collectors.toList());
        System.out.println(collect10);

    }
}
