package coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_04_01 {


        public static void main(String[] args) {

            // Uppercase, lowercase, digits, special chars
            String str1 = "Code@2026#JavaStream";
            Map<String ,List<Character>>  str1Map = str1.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(ch->
            {
                if(Character.isLetter(ch)) return "Letter";
                else if( Character.isDigit(ch) ) return "Digit";
                else return "Special Character";
                }
            ));
            System.out.println(str1Map);

            // Rotate array left and right
            int[] arr1 = {9, 8, 7, 6, 5, 4};
            int k = 2;

            // Remove vowels
            String str2 = "OpenAI ChatGPT".toLowerCase().replaceAll("[aeiou]","9");
            System.out.println(str2);

            // Capitalize first letter of each word
            String str3 = "java stream api coding questions";

            // Count vowels and consonants
            String str4 = "Functional Programming in Java";

            // Count digits in number
            int num1 = 908172635;
            long countDi = Arrays.stream(String.valueOf(num1).split("")).count();
            System.out.println(countDi);

            // Flatten nested list
            java.util.List<java.util.List<Integer>> nestedList =
                    java.util.List.of(
                            java.util.List.of(10, 20),
                            java.util.List.of(30, 40),
                            java.util.List.of(50, 60)
                    );
            List<Integer> intList = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
            System.out.println(intList);

            // Convert stream to array
            java.util.List<String> list1 = java.util.List.of("X", "Y", "Z");


            // Convert list to map
            java.util.List<String> list2 = java.util.List.of("Apple", "Banana", "Cherry");

            // Missing number
            int[] arr2 = {11, 12, 14, 15, 16};
            int missingNumber  = IntStream.rangeClosed(11,16).sum()-Arrays.stream(arr2).sum();
            System.out.println(missingNumber);

            // Longest string
            java.util.List<String> list3 = java.util.List.of("Java", "SpringBoot", "Microservices", "API");
String longestString = list3.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
            System.out.println(longestString);

            // Group words by length
            java.util.List<String> list4 = java.util.List.of("Cat", "Lion", "Tiger", "Dog", "Elephant");
Map<Integer,List<String>> list4Map = list4.stream().collect(Collectors.groupingBy(String::length));
            System.out.println();
            // String list to character
            java.util.List<String> list5 = java.util.List.of("xyz", "pq");

            // Sort map by value
            java.util.Map<String, Integer> map1 =
                    java.util.Map.of("Ram", 90, "Sam", 75, "John", 85);

            // Move zeros to end
            int[] arr3 = {4, 0, 2, 0, 0, 9, 8};

            // String immutability
            String str5 = "Immutable";

            // Date format
            java.time.LocalDate date = java.time.LocalDate.of(2026, 4, 1);

            // Calculate age
            java.time.LocalDate dob = java.time.LocalDate.of(1998, 7, 15);

            // Last element
            java.util.List<Integer> list6 = java.util.List.of(99, 88, 77, 66);

            // First 10 odd numbers
            int oddLimit = 10;

            // Fibonacci
            int fibLimit = 12;

            // First non repeated character
            String str6 = "success";

            // First repeated character
            String str7 = "committee";

            // Duplicate characters
            String str8 = "engineering";

            // Extract duplicate elements
            java.util.List<Integer> list7 = java.util.List.of(5, 7, 5, 8, 9, 7, 10);

            // Strings starting with number
            java.util.List<String> list8 = java.util.List.of("9java", "hello", "4code", "stream");

            // Armstrong
            int armstrong = 9474;

            // Prime
            int prime = 31;

            // Palindrome
            String str9 = "racecar";

            // Most repeated element
            int[] arr4 = {7, 7, 2, 2, 2, 9, 9};

            // First 10 even numbers
            int evenLimit = 10;

            // Reverse array
            int[] arr5 = {11, 22, 33, 44, 55};

            // Sum of first 10 natural numbers
            int n = 10;

            // Reverse string
            String str10 = "Streams";

            // Reverse sentence trim
            String str11 = "   Learn   Java   Streams   Fast   ";

            // Reverse each word
            String str12 = "Java coding practice";

            // Common elements
            int[] arr6 = {2, 4, 6, 8};
            int[] arr7 = {1, 2, 3, 4};

            // Sum and average
            java.util.List<Integer> list9 = java.util.List.of(12, 14, 16, 18, 20);

            // Sort strings by increasing length
            java.util.List<String> list10 = java.util.List.of("pen", "notebook", "book", "eraser");

            // Second largest
            int[] arr8 = {100, 500, 200, 700, 300};

            // Factorial
            int fact = 6;

            // Sum of digits
            int num2 = 56789;

            // Anagram
            String s1 = "triangle";
            String s2 = "integral";

            // Three max and min
            java.util.List<Integer> list11 = java.util.List.of(3, 9, 1, 6, 8, 2, 5);

            // Merge sorted without duplicates
            int[] arr9 = {5, 6, 7};
            int[] arr10 = {6, 7, 8};

            // Merge two unsorted arrays
            int[] arr11 = {9, 3, 1};
            int[] arr12 = {8, 2, 4};

            // Max and min
            java.util.List<Integer> list12 = java.util.List.of(100, 250, 50, 400);

            // Vowels
            String str13 = "Education";

            // Multiples of 5
            java.util.List<Integer> list13 = java.util.List.of(10, 13, 15, 22, 25, 30);

            // Join strings
            java.util.List<String> list14 = java.util.List.of("Java", "Python", "Go");

            // Sort decimals reverse
            java.util.List<Double> list15 = java.util.List.of(9.8, 3.14, 7.7, 5.5);

            // Frequency of strings
            java.util.List<String> list16 =
                    java.util.List.of("red", "blue", "red", "green", "blue", "red");

            // Frequency of chars
            String str14 = "mississippi";

            // Remove duplicates
            java.util.List<Integer> list17 = java.util.List.of(9, 9, 8, 7, 7, 6);

            // Only odd check
            java.util.List<Integer> list18 = java.util.List.of(11, 13, 15, 17);

            // Separate odd and even
            java.util.List<Integer> list19 = java.util.List.of(14, 15, 16, 17, 18, 19);

    }
}
