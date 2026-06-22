package coding.june;

import java.lang.reflect.Array;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_22 {
    public static void main(String[] args) {

        // 101. Separate Odd and Even Numbers from a List
        List<Integer> q101 = List.of(12, 7, 9, 20, 15, 18, 5, 22);
// Output: {Even=[12, 20, 18, 22], Odd=[7, 9, 15, 5]}
        Map<Boolean, List<Integer>> oddEvenMap = q101.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even =" + oddEvenMap.get(true));
        System.out.println("Odd =" + oddEvenMap.get(false));

// 102. Check if List Contains Only Odd Numbers
        List<Integer> q102 = List.of(11, 13, 15, 17, 19);
// Output: true
        boolean isOddAll = q102.stream().allMatch(i -> i % 2 != 0);
        System.out.println(isOddAll);

// 103. Remove Duplicate Elements from a List
        List<Integer> q103 = List.of(10, 20, 20, 30, 40, 40, 50);
// Output: [10, 20, 30, 40, 50]
        List<Integer> removeDuplicateEle = q103.stream().distinct().collect(Collectors.toList());
        System.out.println(removeDuplicateEle);

// 104. Find Frequency of Each Character in a String
        String q104 = "java stream practice";
// Output: {j=1, a=4, v=1, s=1, t=2, r=2, e=2, m=1, p=1, c=2, i=1}
        LinkedHashMap<Character, Long> frequencyOfChar = q104.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(frequencyOfChar);

// 105. Find Frequency of Each Element in a List of Strings
        List<String> q105 = List.of(
                "Java",
                "Spring",
                "Java",
                "SQL",
                "Spring",
                "Java"
        );
// Output: {Java=3, Spring=2, SQL=1}
        LinkedHashMap<String, Long> frequencyWordMap = q105.stream()
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(frequencyWordMap);

// 106. Sort a List of Decimals in Reverse Order
        List<Double> q106 = List.of(45.6, 12.4, 99.9, 33.3, 18.7);
// Output: [99.9, 45.6, 33.3, 18.7, 12.4]
        List<Double> reverseDecimalNumber = q106.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(reverseDecimalNumber);

// 107. Join Strings with Prefix [, Suffix ], and Delimiter ,
        List<String> q107 = List.of("Java", "Spring", "SQL", "Docker");
// Output: [Java,Spring,SQL,Docker]
        String joinedList = q107.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinedList);

// 108. Print Numbers that are Multiples of 5
        List<Integer> q108 = List.of(3, 5, 10, 12, 15, 18, 20, 25);
// Output: [5, 10, 15, 20, 25]
        List<Integer> multipleOfFive = q108.stream().filter(i -> i % 5 == 0).collect(Collectors.toList());
        System.out.println(multipleOfFive);

// 109. Check if String Contains Vowels and Count Them
        String q109 = "Microservices Architecture";
// Output: Vowels=[i,o,e,i,e,A,i,e,u,e], Count=10
        boolean ifVowelPresent = q109.toLowerCase().chars().mapToObj(c -> (char) c).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (ifVowelPresent) {
            List<Character> Vowels = q109.chars().mapToObj(c -> (char) c).filter(i -> "aeiouAEIOU".indexOf(i) != -1)
                    .collect(Collectors.toList());
            System.out.println(Vowels);
            long countOfVowels = q109.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                    .values().stream()
                    .mapToLong(Long::longValue).sum();
            System.out.println("Count =" + countOfVowels);
        } else {
            System.out.println("Vowels not present");
        }
        System.out.println(ifVowelPresent);

// 110. Find Maximum and Minimum Values in a List
        List<Integer> q110 = List.of(120, 450, 90, 780, 320, 50);
// Output: Max=780, Min=50
        Integer min = q110.stream().min(Comparator.naturalOrder()).get();
        Integer max = q110.stream().max(Comparator.naturalOrder()).get();
        System.out.println("Min : " + min);
        System.out.println("Max : " + max);


// 111. Merge Two Unsorted Lists into a Single Sorted List
        List<Integer> q111a = List.of(30, 10, 50, 20);
        List<Integer> q111b = List.of(60, 40, 15, 25);
// Output: [10, 15, 20, 25, 30, 40, 50, 60]
        List<Integer> singleSortedList = Stream.concat(q111a.stream(), q111b.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(singleSortedList);

// 112. Merge Two Lists into Sorted List Without Duplicates
        List<Integer> q112a = List.of(10, 20, 30, 40);
        List<Integer> q112b = List.of(30, 40, 50, 60);
// Output: [10, 20, 30, 40, 50, 60]
        List<Integer> singleSortedListWithoutDuplicate = Stream.concat(q112a.stream(), q112b.stream()).sorted().distinct()
                .collect(Collectors.toList());
        System.out.println(singleSortedListWithoutDuplicate);

// 113. Get Three Maximum and Three Minimum Numbers
        List<Integer> q113 = List.of(90, 45, 12, 67, 88, 23, 100, 5, 55);
// Output: Max3=[100, 90, 88], Min3=[5, 12, 23]
        List<Integer> threeMinimunNumber = q113.stream().sorted().limit(3).collect(Collectors.toList());
        System.out.println("threeMinimunNumber : " + threeMinimunNumber);
        List<Integer> threeMaximumNumber = q113.stream().sorted(Comparator.reverseOrder()).limit(3).collect(Collectors.toList());
        System.out.println("threeMaximumNumber : " + threeMaximumNumber);

// 114. Check if Two Strings are Anagrams
        String q114a = "listen";
        String q114b = "silent";
// Output: true
        q114a = Stream.of(q114a.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        q114b = Stream.of(q114b.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (q114a.equals(q114b)) {
            System.out.println("String is anagram");
        } else {
            System.out.println("String not anagram");
        }

// 115. Find Sum of All Digits of a Number
        int q115 = 987654321;
// Output: 45
        Integer sumOfAllDigits = Stream.of(String.valueOf(q115).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumOfAllDigits);

// 116. Find Factorial of an Integer
        int q116 = 8;
// Output: 40320
        int factorial = IntStream.rangeClosed(1, q116).reduce(1, (a, b) -> a * b);
        System.out.println(factorial);

// 117. Find Second Largest Number in a List
        List<Integer> q117 = List.of(15, 60, 25, 90, 45, 100);
// Output: 90
        Integer secondLargestNumber = q117.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
        System.out.println(secondLargestNumber);

// 118. Sort Strings by Increasing Length
        List<String> q118 = List.of(
                "Microservice",
                "API",
                "SpringBoot",
                "Java",
                "Cloud"
        );
// Output: [API, Java, Cloud, SpringBoot, Microservice]
        List<String> sortedAsPerLength = q118.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        System.out.println(sortedAsPerLength);

// 119. Find Sum and Average of Elements
        List<Integer> q119 = List.of(20, 30, 40, 50, 60);
// Output: Sum=200, Average=40.0
        int sumOfEle = q119.stream().mapToInt(Integer::intValue).sum();
        double avergaeOfEle = q119.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println("sumOfEle : " + sumOfEle);
        System.out.println("avergaeOfEle : " + avergaeOfEle);

// 120. Find Common Elements Between Two Lists
        List<Integer> q120a = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> q120b = List.of(4, 5, 6, 7, 8, 9);
// Output: [4, 5, 6]
        List<Integer> commonEle = q120a.stream().filter(q120b::contains).collect(Collectors.toList());
        System.out.println(commonEle);

// 121. Reverse Each Word of a String Sentence
        String q121 = "Java Stream API";
// Output: avaJ maertS IPA
        String reverseEachWord = Stream.of(q121.split(" ")).map(word -> new StringBuffer(word).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(reverseEachWord);

// 122. Reverse Sentence and Remove Extra Spaces
        String q122 = "   Java    Stream    API   Practice   ";
// Output: Practice API Stream Java
        String stringStream = Stream.of(q122.trim().replaceAll("\\s+", " ").split(" ")).reduce("", (a, b) -> b + " " + a);
        System.out.println(stringStream);

// 123. Reverse a String Word
        String q123 = "Developer";
// Output: repoleveD
        String reverseWord = new StringBuffer(q123).reverse().toString();
        System.out.println(reverseWord);

// 124. Find Sum of First 10 Natural Numbers
        int q124 = 10;
// Output: 55
        int sumOfNaturalNumber = IntStream.rangeClosed(1, q124).sum();
        System.out.println(sumOfNaturalNumber);

// 125. Reverse an Integer List
        List<Integer> q125 = List.of(10, 20, 30, 40, 50);
// Output: [50, 40, 30, 20, 10]
        List<Integer> reverseIntList = IntStream.range(0, q125.size()).mapToObj(i -> q125.get(q125.size() - 1 - i)).collect(Collectors.toList());
        System.out.println(reverseIntList);

// 126. Print First 10 Even Numbers
        int q126 = 10;
// Output: [2, 4, 6, 8, 10, 12, 14, 16, 18, 20]
        List<Integer> collect = IntStream.rangeClosed(1, q126).mapToObj(i -> i * 2).collect(Collectors.toList());
        System.out.println(collect);

// 127. Find Most Repeated Element
        List<String> q127 = List.of(
                "Java",
                "Spring",
                "Java",
                "SQL",
                "Java",
                "Spring"
        );
// Output: Java
        String mostREpEle = q127.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(i -> i.getKey())
                .get();
        System.out.println(mostREpEle);

// 128. Check if String is Palindrome
        String q128 = "racecar";
// Output: true
        boolean isPalindrome = IntStream.rangeClosed(1, q128.length() / 2).allMatch(i -> q128.charAt(i) == q128.charAt(q128.length() - i - 1));
        System.out.println(isPalindrome);

// 129. Check if Number is Prime
        int q129 = 97;
// Output: true
        boolean isPrime = q129 > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(q129)).noneMatch(i -> q129 % i == 0);
        System.out.println(isPrime);

// 130. Check if Number is Armstrong Number
        int q130 = 153;
// Output: true
        int len = String.valueOf(q130).length();
        int sumOfNum = Stream.of(String.valueOf(q130).split(""))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, len))
                .sum();
        if (q130 == sumOfNum) {
            System.out.println("Number is Armstrong Number");
        }

// 131. Find Strings Starting with a Number
        List<String> q131 = List.of(
                "123Java",
                "Spring",
                "1Cloud",
                "Docker",
                "99Bottles"
        );
// Output: [123Java, 1Cloud, 99Bottles]
        List<String> startingWithNum = q131.stream().filter(i -> Character.isDigit(i.charAt(0))).collect(Collectors.toList());
        System.out.println(startingWithNum);

// 132. Extract Duplicate Elements from a List
        List<Integer> q132 = List.of(10, 20, 30, 20, 40, 30, 50, 10);
// Output: [10, 20, 30]
        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateInt = q132.stream().filter(i -> !uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateInt);

// 133. Print Duplicate Characters in a String
        String q133 = "programming";
// Output: [r, g, m]
        Set<Character> uniqueString = new HashSet<>();
        Set<Character> duplicateString = q133.chars().mapToObj(c -> (char) c).filter(i -> !uniqueString.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateString);

// 134. Find First Repeated Character
        String q134 = "swiss";
// Output: s
        String firstRepChar = Stream.of(q134.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst().get();
        System.out.println(firstRepChar);

// 135. Find First Non-Repeated Character
        String q135 = "swiss";
// Output: w
        String firstNonRepChar = Stream.of(q135.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() == 1)
                .map(i -> i.getKey())
                .findFirst().get();
        System.out.println(firstNonRepChar);

// 136. Generate Fibonacci Series
        int q136 = 10;
// Output: [0, 1, 1, 2, 3, 5, 8, 13, 21, 34]
        List<Integer> fibonacciseries = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).collect(Collectors.toList());
        System.out.println(fibonacciseries);

// 137. Print First 10 Odd Numbers
        int q137 = 10;
// Output: [1, 3, 5, 7, 9, 11, 13, 15, 17, 19]
        List<Integer> oddNum = IntStream.range(0, q137).mapToObj(i -> i * 2 + 1).collect(Collectors.toList());
        System.out.println(oddNum);

// 138. Get Last Element of a List
        List<Integer> q138 = List.of(100, 200, 300, 400, 500);
// Output: 500
        Integer lastEle = q138.stream().skip(q138.size() - 1).findFirst().get();
        System.out.println(lastEle);

// 139. Calculate Age of a Person in Years
        LocalDate q139Dob = LocalDate.of(1995, 8, 15);
        LocalDate today = LocalDate.now();
// Output: (depends on current date)
        System.out.println(ChronoUnit.YEARS.between(q139Dob, today));

// 140. Print Date in Specific Format
        LocalDate q140 = LocalDate.of(2025, 12, 25);
// Output: 25-Dec-2025
        DateTimeFormatter newFormat = DateTimeFormatter.ofPattern("dd-MMM-yyyy");
        System.out.println(q140.format(newFormat));

// 141. Prove String Immutability
        String q141 = "Java";
// Output:
// Original = Java
// Modified = Java Developer
        String newStr = q141.concat("Developer ");
        System.out.println(q141);

// 142. Move Zero Elements to End
        List<Integer> q142 = List.of(0, 10, 0, 20, 30, 0, 40);
// Output: [10, 20, 30, 40, 0, 0, 0]
        List<Integer> moveZeroToENd = Stream.concat(q142.stream().filter(i -> i != 0), q142.stream().filter(i -> i == 0))
                .collect(Collectors.toList());
        System.out.println(moveZeroToENd);

// 143. Sort Map by Value
        Map<String, Integer> q143 = Map.of(
                "Java", 90,
                "Spring", 80,
                "SQL", 70,
                "Docker", 85
        );
        List<Map.Entry<String, Integer>> collect1 = q143.entrySet().stream().sorted(Map.Entry.comparingByValue()).collect(Collectors.toList());
        System.out.println(collect1);
// Output: {SQL=70, Spring=80, Docker=85, Java=90}

// 144. Convert String to Character List
        String q144 = "Developer";
// Output: [D, e, v, e, l, o, p, e, r]
        List<Character> collect2 = q144.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
        System.out.println(collect2);

// 145. Group Words by Length
        List<String> q145 = List.of(
                "Java",
                "Spring",
                "Docker",
                "API",
                "Cloud"
        );
// Output: {3=[API], 4=[Java], 5=[Cloud], 6=[Spring, Docker]}
        Map<Integer, List<String>> collect3 = q145.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect3);

// 146. Find Longest String
        List<String> q146 = List.of(
                "Java",
                "SpringBoot",
                "Microservices",
                "Cloud"
        );
// Output: Microservices
        String longestString = q146.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestString);

// 147. Find Missing Number from Array
        List<Integer> q147 = List.of(1, 2, 3, 4, 6, 7, 8, 9, 10);
// Output: 5
        int length = q147.size() + 1;
        int missingNum = IntStream.rangeClosed(1, length).sum() - q147.stream().mapToInt(Integer::intValue).sum();
        System.out.println(missingNum);

// 148. Convert List to Map
        List<String> q148 = List.of("Java", "Spring", "Docker");
// Output: {Java=4, Spring=6, Docker=6}
        Map<String, Integer> mapNew = IntStream.range(0, q148.size()).boxed().collect(Collectors.toMap(q148::get, i -> i));
        System.out.println(mapNew);

// 149. Convert Stream to Array
        List<String> q149 = List.of("A", "B", "C", "D");
// Output: [A, B, C, D]
        Object[] objects = q149.stream().toArray();
        System.out.println(Arrays.toString(objects));

// 150. Flatten Nested List
        List<List<Integer>> q150 = List.of(
                List.of(1, 2, 3),
                List.of(4, 5),
                List.of(6, 7, 8)
        );
// Output: [1, 2, 3, 4, 5, 6, 7, 8]
        List<Integer> nestedListStream = q150.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(nestedListStream);

// 151. Count Digits in a Number
        int q151 = 987654321;
// Output: 9
        Long countOfDigits = Stream.of(String.valueOf(q151).split("")).collect(Collectors.counting());
        System.out.println(countOfDigits);

// 152. Count Vowels and Consonants
        String q152 = "Java Stream API";
// Output: Vowels=6, Consonants=8
        Long collect4 = q152.chars().mapToObj(c -> (char) c).filter(i -> "aeiouAEIOU".indexOf(i) != -1).collect(Collectors.counting());
        System.out.println(collect4);

        Long collect5 = q152.chars().mapToObj(c -> (char) c).filter(i -> Character.isLetter(i) && "aeiouAEIOU".indexOf(i) == -1)
                .count();
        System.out.println(collect5);

// 153. Capitalize First Letter of Each Word
        String q153 = "java stream api practice";
// Output: Java Stream Api Practice
        String collect6 = Stream.of(q153.split(" "))
                .map(word -> word.substring(0,1).toUpperCase() + word.substring(1).toLowerCase()).collect(Collectors.joining(" "));
        System.out.println(collect6);

// 154. Remove Vowels from String
        String q154 = "Microservices".replaceAll("[aeiouAEIOU]","");
        System.out.println(q154);
// Output: Mcrsrvcs

// 155. Rotate Array Left and Right
        List<Integer> q155 = List.of(10, 20, 30, 40, 50);
// Output Left Rotation by 1: [20, 30, 40, 50, 10]
// Output Right Rotation by 1: [50, 10, 20, 30, 40]

// 156. Count Uppercase, Lowercase, Digits and Special Characters
        String q156 = "Java8@Stream#2025";
// Output:
// Uppercase = 2
// Lowercase = 8
// Digits = 5
// Special Characters = 2

        Map<String, List<Character>> collect7 = q156.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(ch ->
                {
                    if (Character.isLetter(ch)) return "Character";
                    else if (Character.isDigit(ch)) return " Digit";
                    else return "Special Character";
                }
        ));
        System.out.println(collect7);

    }
}
