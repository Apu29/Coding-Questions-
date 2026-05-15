package coding.may;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_05 {


    public static void main(String[] args) {

        // =======================
        // 🔹 STRING PROGRAMS
        // =======================

        // 1. Reverse a string
        String s1 = "JavaProgramming";

        String stringRev = new StringBuffer(s1).reverse().toString();
        System.out.println(stringRev);

        // 2. Palindrome check
        String s2 = "madam";
        boolean palindromeCheck = IntStream.rangeClosed(0, s2.length() / 2).allMatch(i -> s2.charAt(i) == s2.charAt(s2.length() - i - 1));
        if (palindromeCheck) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palindrome");
        }
        // 3. Count vowels
        String s3 = "InterviewPreparation";
        Long collectVowels = s3.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1).count();
        System.out.println(collectVowels);

        // 4. Character occurrence
        String s4 = "programming";
        Map<Character, Long> collectChar = s4.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collectChar);

        // 5. Remove duplicate characters
        String s5 = "banana";
        String removeDuplicate = s5.chars().mapToObj(c -> String.valueOf((char) c)).distinct().collect(Collectors.joining());
        System.out.println(removeDuplicate);


        // 6. First non-repeated character
        String s6 = "swiss";
        LinkedHashMap<String, Long> collect = Stream.of(s6.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        String firstNonRepEle = collect.entrySet().stream().filter(i -> i.getValue() == 1).map(i -> i.getKey()).findFirst().get();
        System.out.println(firstNonRepEle);

        // 7. Reverse each word
        String s7 = "Java Stream API";
        String collect1 = Stream.of(s7.split(" ")).map(word -> new StringBuffer(word).reverse()).collect(Collectors.joining(" "));
        System.out.println(collect1);

        // 8. Remove special characters
        String s8 = "Ja@va#123!";
        Map<String, List<Character>> specailM = s8.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(ch ->
                {
                    if (Character.isDigit(ch)) return "Digits ";
                    else if (Character.isLetter(ch)) return "Character";
                    else return "Special Character";
                }
        ));
        System.out.println(specailM);

        // 9. Remove white spaces
        String s9 = "  Java   Practice   ".trim().replaceAll("\\s+", " ");
        System.out.println(s9);

        // 10. Uppercase & lowercase count
        String s10 = "JavaIsFun123";
        Map<String, Long> upperLowerCount = s10.chars()
                .mapToObj(c -> (char) c)
                .filter(Character::isLetter)
                .collect(Collectors.groupingBy(
                        ch -> Character.isUpperCase(ch) ? "UpperCase" : "LowerCase", Collectors.counting()));
        System.out.println(upperLowerCount);


        // =======================
        // 🔹 ARRAY PROGRAMS
        // =======================

        // 11. Largest & smallest
        int[] a1 = {5, 2, 9, 1, 7};
        IntSummaryStatistics intSummaryStatistics = Arrays.stream(a1).summaryStatistics();
        System.out.println("Largest : " + intSummaryStatistics.getMax());
        System.out.println("Smallest : " + intSummaryStatistics.getMin());


        // 12. Second largest
        int[] a2 = {10, 20, 5, 8, 15};

        Integer secondLar = Arrays.stream(a2)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println(secondLar);

        // 13. Missing number
        int[] a3 = {1, 2, 3, 5, 6};
        int len = a3.length + 1;
        int missingNum = IntStream.rangeClosed(1, len).sum() - Arrays.stream(a3).sum();
        System.out.println(missingNum);

        // 14. Check equality of arrays
        int[] a4_1 = {1, 2, 3};
        int[] a4_2 = {1, 2, 3};
        System.out.println(Arrays.equals(a4_1, a4_2));


        // 15. Sort array
        int[] a5 = {4, 2, 7, 1, 3};
        List<Integer> collect2 = Arrays.stream(a5).boxed().sorted().collect(Collectors.toList());
        System.out.println(collect2);

        // 16. Sum of array
        int[] a6 = {10, 20, 30, 40};
        int sumOfArray = Arrays.stream(a6).sum();
        System.out.println(sumOfArray);

        // 17. Even & odd extraction
        int[] a7 = {1, 2, 3, 4, 5, 6};
        Map<Boolean, List<Integer>> collect3 = Arrays.stream(a7).boxed().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even Number  : " + collect3.get(true));
        System.out.println("Odd Number : " + collect3.get(false));

        // 18. Duplicate elements
        int[] a8 = {1, 2, 3, 2, 4, 1, 5};
        List<Integer> collect4 = Arrays.stream(a8).boxed().sorted().distinct().collect(Collectors.toList());
        System.out.println(collect4);

        // 19. Search element
        int[] a9 = {10, 20, 30, 40, 50};
        int searchElement = 130;
        boolean presentOrNot = Arrays.stream(a9).boxed().anyMatch(i -> i.equals(searchElement));
        if (presentOrNot) {
            System.out.println("Element is present ");
        } else {
            System.out.println("Element not present ");
        }

        // 20. Count element occurrence
        int[] a10 = {1, 2, 2, 3, 3, 3};
        int target = 3;
        Map<Integer, Long> collect5 = Arrays.stream(a10).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect5);


        // =======================
        // 🔹 NUMBER PROGRAMS
        // =======================

        // 21. Reverse a number
        int n1 = 12345;
        StringBuilder reverseNum = Stream.of(String.valueOf(n1).split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append);
        System.out.println(reverseNum);


        // 22. Palindrome number
        int n2 = 121;
        String str = String.valueOf(n2);
        String revStr = Stream.of(String.valueOf(n2).split(""))
                .reduce("", (a, b) -> b + a);
        System.out.println("palindrome");
        System.out.println(str.equals(revStr));

        // 23. Prime number
        int n3 = 17;
        boolean isPrime = n3 > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(n3)).noneMatch(i -> n3 % i == 0);
        System.out.println(isPrime);

        // 24. Swap two numbers
        int n4_a = 5;
        int n4_b = 10;

        int temp = n4_a;
        n4_a=n4_b;
        n4_b=temp;

        System.out.println(n4_a);
        System.out.println(n4_b);

        // 25. Armstrong number
        int n5 = 153;
        int len1 = String.valueOf(n5).length();
        int sumOfArm = Stream.of(String.valueOf(n5).split(""))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, len1))
                .sum();
        System.out.println(n5 == sumOfArm);

        // 26. Fibonacci series
        int n6_limit = 10;
        List<Integer> integers = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[0] + f[1]}).limit(10).map(f -> f[0]).toList();
        System.out.println(integers);

        // 27. Factorial
        int n7 = 5;
        int reduce = IntStream.rangeClosed(1, n7).reduce(1, (a, b) -> a * b);
        System.out.println(reduce);

        // 28. Count digits
        int n8 = 987654;
        int length1 = String.valueOf(n8).length();
        System.out.println(length1);

        // 29. Sum of digits
        int n9 = 1234;
        Integer collect6 = Stream.of(String.valueOf(n9).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(collect6);

        // 30. Even or odd check
        int n10 = 25;
        if(n10%2==0){
            System.out.println("even");
        }else{
            System.out.println("odd");
        }


    }

}
