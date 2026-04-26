package coding;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_04_19 {

    public static void main(String[] args) {

        // Q1: First non-repeated character
        String q1 = "Do it scared.\n" +
                "Do it tired.\n" +
                "Do it without applause.\n" +
                "Do it anyway.".replaceAll("\\s+", "");
        Map<String, Long> stringMap = Stream.of(q1.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        String firstNonRepChar = stringMap
                .entrySet()
                .stream()
                .filter(i -> i.getValue() == 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firstNonRepChar);

        // Q2: Merge arrays without duplicates
        int[] q2_arr1 = {1, 2, 3, 4};
        int[] q2_arr2 = {3, 4, 5, 6};

        int[] arrMerged = IntStream.concat(Arrays.stream(q2_arr1), Arrays.stream(q2_arr2)).distinct().toArray();
        System.out.println(Arrays.toString(arrMerged));

        // Q3: Numbers divisible by 5
        List<Integer> q3 = Arrays.asList(3, 5, 10, 12, 15, 18, 20);
        List<Integer> divisibleBy5 = q3.stream().filter(i -> i % 5 == 0).toList();
        System.out.println(divisibleBy5);

        // Q4: Reverse each word
        String q4 = "Java Stream API";
        String revSentence = new StringBuffer(q4)
                .reverse()
                .toString();
        System.out.println(revSentence);

        // Q5: Prime number check
        int q5 = 17;
        boolean isPrime = q5 > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(q5))
                .noneMatch(i -> q5 % i == 0);
        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime");
        }

        // Q6: Frequency of elements
        List<Integer> q6 = Arrays.asList(10, 20, 10, 30, 20, 10);
        Map<Integer, Long> q6Frequency = q6.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(q6Frequency);

        // Q7: Remove duplicates
        List<Integer> q7 = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
        List<Integer> distinctList = q7.stream()
                .distinct()
                .toList();
        System.out.println(distinctList);

        // Q8: Max and Min
        List<Integer> q8 = Arrays.asList(5, 2, 9, 1, 7);
        int q8Max = q8.stream().max(Comparator.naturalOrder()).get();
        int q8Min = q8.stream().min(Comparator.naturalOrder()).get();
        System.out.println(q8Max);
        System.out.println(q8Min);

        // Q9: Stream to Array
        List<Integer> q9 = Arrays.asList(1, 2, 3, 4);
        Object[] q9Array = q9.stream().toArray();
        System.out.println(Arrays.toString(q9Array));
        // Q10: Flatten nested list
        List<List<Integer>> q10 = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        List<Integer> integerList = q10.stream()
                .flatMap(List::stream)
                .toList();
        System.out.println(integerList);

        // Q11: Palindrome
        String q11 = "madam";
        boolean isPalindrome = IntStream.rangeClosed(1, q11.length() / 2).allMatch(i -> q11.charAt(i) == q11.charAt(q11.length() - i - 1));
        if (isPalindrome) {
            System.out.println("is Palindrome");
        } else {
            System.out.println("is not Palindrome");
        }

        // Q12: Second largest
        int[] q12 = {10, 5, 20, 8, 15};
        Integer secondLargest = Arrays.stream(q12)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondLargest);

        // Q13: Vowels & consonants
        String q13 = "ChatGPT";
        List<Character> collectVowels = q13.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.toList());
        List<Character> collectConstsnts = q13.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) == -1).collect(Collectors.toList());
        System.out.println(collectVowels);
        System.out.println(collectConstsnts);

        // Q14: Sort map by value
        Map<String, Integer> q14 = new HashMap<>();
        q14.put("A", 5);
        q14.put("B", 2);
        q14.put("C", 8);
        q14.put("D", 1);
        q14.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);
        // Q15: Reverse array
        int[] q15 = {1, 2, 3, 4, 5};

        // Q16: Sum & average
        int[] q16 = {10, 20, 30, 40};

        int q16Sum = Arrays.stream(q16).sum();
        double q16Avergae = Arrays.stream(q16).average().orElse(0);
        System.out.println(q16Sum);
        System.out.println(q16Avergae);

        // Q17: Last element
        List<Integer> q17 = Arrays.asList(10, 20, 30, 40, 50);
        Integer lastEle = q17.stream().skip(q17.size() - 1).findFirst().get();
        System.out.println(lastEle);

        // Q18: Missing number
        int[] q18 = {1, 2, 3, 5, 6};
        int lenthQ18 = q18.length + 1;
        int missingNum = IntStream.rangeClosed(1, lenthQ18).sum() - Arrays.stream(q18).sum();
        System.out.println(missingNum);
        System.out.println();

        // Q19: Even/Odd separation
        List<Integer> q19 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
        Map<Boolean, List<Integer>> oddEvenMap = q19.stream()
                .collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even Number " + oddEvenMap.get(true));
        System.out.println("Odd Number " + oddEvenMap.get(false));

        // Q20: Only odd check
        List<Integer> q20 = Arrays.asList(1, 3, 5, 7, 9);
        boolean isAllOdd = q20.stream()
                .allMatch(i -> i % 2 != 0);
        if (isAllOdd) {
            System.out.println("All Odd Number");
        } else {
            System.out.println("Even Odd Number ");
        }
        // Q21: Factorial
        int q21 = 5;
        int factorial = IntStream.rangeClosed(1, q21).reduce(1, (a, b) -> a * b);
        System.out.println(factorial);

        // Q22: Sum of digits
        int q22 = 12345;
        Integer summOfDigits = Stream.of(String.valueOf(q22).split(""))
                .collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(summOfDigits);

        // Q23: First repeated char
        String q23 = "Small consistent steps build the strongest foundations".replaceAll("\\s+", "");
        Map<String, Long> q23Map = Stream.of(q23.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        String firstRepChar = q23Map.entrySet().stream().filter(i -> i.getValue() > 1).map(i -> i.getKey()).findFirst().get();
        System.out.println(firstRepChar);
        // Q24: Duplicate characters
        String q24 = "programming";

        // Q25: Duplicate elements
        int[] q25 = {1, 2, 3, 2, 4, 5, 1, 6};
        Set<Integer> uniqueInteger = new HashSet<>();
        Set<Integer> duplicateInteger = Arrays.stream(q25).boxed().filter(i -> !uniqueInteger.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateInteger);

        // Q26: Most frequent element
        int[] q26 = {1, 2, 3, 2, 4, 2, 5};
        Map<Integer, Long> q26Mao = Arrays.stream(q26)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map.Entry<Integer, Long> mostRepELe = q26Mao.entrySet().stream().max(Map.Entry.comparingByValue()).get();

        System.out.println(mostRepELe);

        // Q27: Fibonacci
        int q27 = 10;
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).forEach(System.out::println);

        // Q28: First 10 even
        int q28 = 10;
        IntStream.rangeClosed(1, q28).map(i -> i * 2).forEach(System.out::println);

        // Q29: First 10 odd
        int q29 = 10;
        IntStream.rangeClosed(0, q29).map(i -> i * 2 + 1).forEach(System.out::println);


        // Q30: Reverse sentence
        String q30 = "  Java   Stream   API  ".trim().replaceAll("\\s+", " ");
        String q30Rev = new StringBuffer(q30).reverse().toString();
        System.out.println(q30Rev);

        // Q31: Reverse word
        String q31 = "Hello";
        String q31Rev = Stream.of(q31.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append).toString();
        System.out.println(q31Rev);

        // Q32: Join strings
        List<String> q32 = Arrays.asList("Java", "Python", "C++");
        String q32Joined = q32.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(q32Joined);

        // Q33: Sort decimals
        List<Double> q33 = Arrays.asList(3.4, 1.2, 5.6, 2.1);
        List<Double> decimalSorted = q33.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(decimalSorted);
        // Q34: Common elements
        int[] q34_a = {1, 2, 3, 4};
        int[] q34_b = {3, 4, 5, 6};
        int[] commonArray = Arrays.stream(q34_a).filter(i -> Arrays.stream(q34_b).anyMatch(j -> j == i)).toArray();
        System.out.println(Arrays.toString(commonArray));

        // Q35: Merge unsorted arrays
        int[] q35_a = {5, 2, 8};
        int[] q35_b = {3, 7, 1};
        int[] mergedArray = IntStream.concat(Arrays.stream(q35_a), Arrays.stream(q35_b)).sorted().distinct().toArray();
        System.out.println(Arrays.toString(mergedArray));

        // Q36: 3 max & 3 min
        List<Integer> q36 = Arrays.asList(10, 5, 8, 20, 3, 25, 1);
        List<Integer> ThreeMinimun = q36.stream().sorted().limit(3).collect(Collectors.toList());
        System.out.println(ThreeMinimun);
        List<Integer> threeMaximum = q36.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println(threeMaximum);
        // Q37: Anagram
        String q37_a = "listen";
        String q37_b = "silent";
        q37_a = Stream.of(q37_a.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        q37_b = Stream.of(q37_b.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (q37_a.equals(q37_b)) {
            System.out.println("Strings are anagram");
        } else {
            System.out.println("Strings are not anagarm");

        }

        // Q38: Strings starting with digit
        List<String> q38 = Arrays.asList("1apple", "banana", "3cat", "dog");
        q38.stream().filter(i -> Character.isDigit(i.charAt(0))).forEach(System.out::println);
        // Q39: Move zeros
        int[] q39 = {1, 0, 2, 0, 3, 4, 0, 5};
        int[] q39New = IntStream.concat(Arrays.stream(q39).filter(i -> i != 0), Arrays.stream(q39).filter(i -> i == 0)).toArray();
        System.out.println(Arrays.toString(q39New));

        // Q40: List to Map
        List<String> q40 = Arrays.asList("A", "B", "C");
        Map<String, Integer> lToMap = IntStream.range(0, q40.size()).boxed().collect(Collectors.toMap(q40::get, i -> i));
        System.out.println(lToMap);
        // Q41: String list to characters
        List<String> q41 = Arrays.asList("Java", "Stream");
        List<Object> LToChar = q41.stream().flatMap(i -> i.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(LToChar);
        // Q42: Group by length
        List<String> q42 = Arrays.asList("Java", "is", "fun", "Stream", "API");
        Map<Integer, List<String>> groupByLength = q42.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(groupByLength);
        // Q43: Longest string
        List<String> q43 = Arrays.asList("Java", "Python", "C", "JavaScript");
        String LongestString = q43.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(LongestString);
        // Q44: Count digits
        int q44 = 123456;
        int lengthQ44 = String.valueOf(q44).length();
        System.out.println(lengthQ44);

        // Q45: Calculate age
        LocalDate q45 = LocalDate.of(2000, 5, 15);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(q45, today));

        // Q46: Date format
        DateTimeFormatter formatterNew = DateTimeFormatter.ofPattern("YYYY-MMMM-dd");
        System.out.println(q45.format(formatterNew));

        // Q47: String immutability
        String q47 = "Hello";
        String newQ47 = q47.concat("  World");
        System.out.println(q47);
        System.out.println(newQ47);

        // Q48: Rotate array
        int[] q48 = {1, 2, 3, 4, 5};

        // Q49: Capitalize words
        String q49 = "java stream api";
        List<String> q49Captalized = Stream.of(q49.split(" ")).map(i -> i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase()).collect(Collectors.toList());

        System.out.println(q49Captalized);
        // Q50: Remove vowels
        String q50 = "programming".replaceAll("[aeiou]", "         ");
        System.out.println(q50);

        // Q51: Count char types
        String q51 = "Java123@#";
        Map<String, Long> charCount = q51.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(ch ->
        {
            if (Character.isDigit(ch)) return "Digit";
            else if (Character.isLetter(ch)) return "Character";
            else return "SpecialCharacter";
        }, Collectors.counting()));
        System.out.println(charCount);
        // Q52: Char frequency
        String q52 = "programming";
        Map<Character, Long> collect = q52.chars().mapToObj(c ->(char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);
        // Q53: Sort by length
        List<String> q53 = Arrays.asList("Java", "C", "Python", "Go");
        q53.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
        // Q54: Armstrong
        int q54 = 153;
        int len = String.valueOf(q54).length();
        int sumAr = Stream.of(String.valueOf(q54).split(""))
                .mapToInt(Integer::parseInt)
                .map(i->(int)Math.pow(i,len))
                .sum();
        if(q54==sumAr){
            System.out.println("Armstrong");
        }else{
            System.out.println("Not armStrong");
        }

        // Q55: First 10 natural
        int q55 = 10;
        IntStream.rangeClosed(1,q55).forEach(System.out::println);

        // Q56: Sum of N natural numbers
        int q56 = 10;
        int sum = IntStream.rangeClosed(1, q56).sum();
        System.out.println(sum);

        // Q57: Reverse array (stream)
        int[] q57 = {1, 2, 3, 4, 5};
        int[] toArray = IntStream.range(0, q57.length)
                .map(i -> q57[q57.length-1-i]).toArray();
        System.out.println(Arrays.toString(toArray));

        // Q58: Non-repeated elements
        int[] q58 = {1, 2, 2, 3, 4, 4, 5};

        // Q59: Median
        List<Integer> q59 = Arrays.asList(1, 3, 2, 5, 4);

        // Q60: Intersection
        int[] q60_a = {1, 2, 3};
        int[] q60_b = {2, 3, 4};

        // Q61: Union
        int[] q61_a = {1, 2, 3};
        int[] q61_b = {3, 4, 5};

        // Q62: Array to List
        int[] q62 = {1, 2, 3, 4};
        List<Integer> ListNew = Arrays.stream(q62).boxed().collect(Collectors.toList());
        System.out.println(ListNew);
        // Q63: List to Set
        List<Integer> q63 = Arrays.asList(1, 2, 2, 3, 4, 4);
        Set<Integer> q63Int = q63.stream().collect(Collectors.toSet());
        System.out.println(q63Int);
        // Q64: Sort array
        int[] q64 = {5, 3, 1, 4, 2};
        int[] sortedArray = Arrays.stream(q64).sorted().toArray();
        System.out.println(Arrays.toString(sortedArray));

        // Q65: Kth largest
        int[] q65 = {10, 5, 20, 8, 15};
        int k = 3;

    }
}
