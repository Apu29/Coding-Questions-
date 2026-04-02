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
            List<Character> character5 = list5.stream().flatMap(i-> i.chars().mapToObj(c->(char)c)).collect(Collectors.toList());
            System.out.println(character5);
            // Sort map by value
            java.util.Map<String, Integer> map1 =
                    java.util.Map.of("Ram", 90, "Sam", 75, "John", 85);

            // Move zeros to end
            int[] arr3 = {4, 0, 2, 0, 0, 9, 8};
            int[] moveZeroToEnd = IntStream.concat(Arrays.stream(arr3).filter(i->i!=0),Arrays.stream(arr3).filter(i->i==0)).toArray();
            System.out.println(Arrays.toString(moveZeroToEnd));

            // String immutability
            String str5 = "Immutable";
            String strnew = str5.concat(" String ");
            System.out.println(str5);
            System.out.println(strnew);
            System.out.println(str5.hashCode());
            System.out.println(strnew.hashCode());

            // Date format
            // Calculate age

            java.time.LocalDate date = java.time.LocalDate.of(1995, 12, 29);
            LocalDate today = LocalDate.now();
            System.out.println(ChronoUnit.YEARS.between(date,today));
            DateTimeFormatter formatters = DateTimeFormatter.ofPattern("yyyy-dd-MMMM");
            System.out.println(date.format(formatters));

            // Last element
            java.util.List<Integer> list6 = java.util.List.of(99, 88, 77, 66);
            int lastEle = list6.stream().skip(list6.size()-1).findFirst().get();
            System.out.println(lastEle);

            // First 10 odd numbers
            int oddLimit = 10;
            IntStream.range(0,oddLimit).map(i->i*2+1).forEach(System.out::println);

            // Fibonacci
            int fibLimit = 12;
            Stream.iterate(new int[] {0,1},f->new int[]{f[1],f[0]+f[1]}).limit(10).map(f->f[0]).forEach(System.out::println);


            // First non repeated character
            String str6 = "success";
            Map<Character,Long> str6Map = str6.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
            Character firstNonRepChar = str6Map.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
            System.out.println(str6Map);
            System.out.println(firstNonRepChar);


            // First repeated character
            String str7 = "Small consistent steps build the tallest mountains".toLowerCase().replaceAll("\\s+","");
            Map<String,Long> str7Map = Stream.of(str7.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
            String firstRepChar  = str7Map.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
            System.out.println(str7Map);
            System.out.println(firstRepChar);

            // Duplicate characters
            String str8 = "engineering";
            Set<String> uniqueChar = new HashSet<>();
            Set<String> duplicateCharacter = Stream.of(str8.split("")).filter(i->!uniqueChar.add(i)).collect(Collectors.toSet());
            System.out.println(duplicateCharacter);

            // Extract duplicate elements
            java.util.List<Integer> list7 = java.util.List.of(5, 7, 5, 8, 9, 7, 10);
            Set<Integer> uniqueInt = new HashSet<>();
            Set<Integer> duplicateInt = list7.stream().filter(i->!uniqueInt.add(i)).collect(Collectors.toSet());
            System.out.println(duplicateInt);

            // Strings starting with number
            java.util.List<String> list8 = java.util.List.of("9java", "hello", "4code", "stream");
            list8.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);

            // Armstrong
            int armstrong = 9474;
            int lengthh = String.valueOf(armstrong).length();
            int sumForArmstrong = Stream.of(String.valueOf(armstrong).split(""))
                    .mapToInt(Integer::parseInt)
                    .map(i->(int)Math.pow(i,lengthh))
                    .sum();
            if(armstrong==sumForArmstrong){
                System.out.println("Number is armStrong");
                System.out.println(sumForArmstrong);
            }else{
                System.out.println("Number not aramstrong");
            }


            // Prime
            int prime = 31;
            boolean isPrime = prime>1&&IntStream.rangeClosed(2,(int)Math.sqrt(prime)).noneMatch(i->prime%i==0);
            if (isPrime){
                System.out.println("Prime number ");
            }else{
                System.out.println("not prime number ");
            }


            // Palindrome
            String str9 = "racecar";
            boolean isPalindrome = IntStream.rangeClosed(1,str9.length()/2)
                    .allMatch(i->str9.charAt(i)==str9.charAt(str9.length()-i-1));
            if(isPalindrome){
                System.out.println("is palindrome");
            }else {
                System.out.println("Not palindrome");
            }

            // Most repeated element
            int[] arr4 = {7, 7, 2, 2, 2, 9, 9};
            Map<Integer,Long> arr4Map =Arrays.stream(arr4).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            Map.Entry<Integer,Long> mostRep = arr4Map.entrySet().stream().max(Map.Entry.comparingByValue()).get();
            System.out.println(mostRep);


            // First 10 even numbers
            int evenLimit = 10;
            IntStream.rangeClosed(1,evenLimit).map(i->i*2).forEach(System.out::println);

            // Reverse array
            int[] arr5 = {11, 22, 33, 44, 55};
            int[] revarr5 = IntStream.range(0,arr5.length).map(i->arr5[arr5.length-1-i]).toArray();
            System.out.println(Arrays.toString(revarr5));

            // Sum of first 10 natural numbers
            int n = 10;
            int sumOfNaturalNumber = IntStream.rangeClosed(1,n).sum();
            System.out.println("sumOfNaturalNumber : "+sumOfNaturalNumber);

            // Reverse string
            String str10 = "Streams";
            String revStr10 = Stream.of(str10.split(""))
                    .collect(StringBuilder::new,(a,b)->a.insert(0,b),StringBuilder::append).toString();
            System.out.println(revStr10);

            // Reverse sentence trim
            String str11 = "   Learn   Java   Streams   Fast   ".trim().replaceAll("\\s+"," ");
            String revStr11 = new StringBuffer(str11).reverse().toString();
            System.out.println(revStr11);

            // Reverse each word
            String str12 = "Java coding practice";
            String str12Rev = Stream.of(str12.split(" ")).map(i->new StringBuffer(i).reverse()).collect(Collectors.joining(" "));
            System.out.println(str12Rev);

            // Common elements
            int[] arr6 = {2, 4, 6, 8};
            int[] arr7 = {1, 2, 3, 4};
            int[] commonEle = Arrays.stream(arr6).filter(i->Arrays.stream(arr7).anyMatch(j->i==j)).toArray();
            System.out.println(Arrays.toString(commonEle));

            // Sum and average
            java.util.List<Integer> list9 = java.util.List.of(12, 14, 16, 18, 20);
            int sumD = list9.stream().mapToInt(Integer::intValue).sum();
            double avergaeD = list9.stream().mapToDouble(Integer::intValue).average().orElse(0);
            System.out.println(sumD);
            System.out.println(avergaeD);

            // Sort strings by increasing length
            java.util.List<String> list10 = java.util.List.of("pen", "notebook", "book", "eraser");
            list10.stream().sorted(Comparator.comparing(String::length).reversed()).forEach(System.out::println);
            // Second largest
            int[] arr8 = {100, 500, 200, 700, 300};
            int secondLargestNumber = Arrays.stream(arr8).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
            System.out.println(secondLargestNumber);

            // Factorial
            int fact = 6;
            int factorialOfN = IntStream.rangeClosed(1,fact).reduce(1,(a,b)->a*b);
            System.out.println(factorialOfN);

            // Sum of digits
            int num2 = 56789;
            int sumOfd = Stream.of(String.valueOf(num2).split("")).collect(Collectors.summingInt(Integer::parseInt));
            System.out.println(sumOfd);

            // Anagram
            String s1 = "triangle";
            String s2 = "integral";
            s1=Stream.of(s1.split("")).map(String::toLowerCase).sorted()
                    .collect(Collectors.joining());
            s2=Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
            if(s1.equals(s2)){
                System.out.println("anagram words");
            }else{
                System.out.println("not anagram words");
            }
            // Three max and min
            java.util.List<Integer> list11 = java.util.List.of(3, 9, 1, 6, 8, 2, 5);
            list11.stream().sorted().limit(3).forEach(System.out::println);
            list11.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
            // Merge sorted without duplicates
            int[] arr9 = {5, 6, 7};
            int[] arr10 = {6, 7, 8};
            int[] merged = IntStream.concat(Arrays.stream(arr9), Arrays.stream(arr10)).sorted().distinct().toArray();
            System.out.println(Arrays.toString(merged));

            // Max and min
            java.util.List<Integer> list12 = java.util.List.of(100, 250, 50, 400);

            int min = list12.stream().min(Comparator.naturalOrder()).get();
                    int max = list12.stream().max(Comparator.naturalOrder()).get();
            System.out.println(min);
            System.out.println(max);
            // Vowels
            String str13 = "Education";
            boolean isVowelPre = str13.toLowerCase().chars().mapToObj(c->(char)c).anyMatch(i->"aeiou".indexOf(i)>=0);
            if(isVowelPre){
                System.out.println("Vowel is present");
                Map<Character,Long> isVowelPreMap = str13.toLowerCase().chars().mapToObj(c->(char)c).filter(i->"aeiou".indexOf(i)>=0)
                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                long count = isVowelPreMap.values().stream().mapToLong(Long::longValue).sum();
                System.out.println(isVowelPreMap);
                System.out.println(count);
            }else{
                System.out.println("Vowels are not present ");
            }

            // Multiples of 5
            java.util.List<Integer> list13 = java.util.List.of(10, 13, 15, 22, 25, 30);
            list13.stream().filter(i->i%5==0).forEach(System.out::println);
            // Join strings
            java.util.List<String> list14 = java.util.List.of("Java", "Python", "Go");
            String joinedStr = list14.stream().collect(Collectors.joining(",","[","]"));
            System.out.println(joinedStr);
            // Sort decimals reverse
            java.util.List<Double> list15 = java.util.List.of(9.8, 3.14, 7.7, 5.5);
            list15.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
            // Frequency of strings
            java.util.List<String> list16 = java.util.List.of("red", "blue", "red", "green", "blue", "red");
            Map<String,Long> list16Map = list16.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(list16Map);
            // Frequency of chars
            String str14 = "mississippi";
        Map<Character,Long> str14Map = str14.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(str14Map);
            // Remove duplicates
            java.util.List<Integer> list17 = java.util.List.of(9, 9, 8, 7, 7, 6);
            list17.stream().sorted().distinct().forEach(System.out::println);
            // Only odd check
            java.util.List<Integer> list18 = java.util.List.of(11, 13, 15, 17);
    boolean isALlOdd = list18.stream().allMatch(i->i%2!=0);
    if(isALlOdd){
        System.out.println("Contains odd Ele ");
    }else{
        System.out.println("Contains odd even ele ");
    }
            // Separate odd and even
            java.util.List<Integer> list19 = java.util.List.of(14, 15, 16, 17, 18, 19);
Map<Boolean,List<Integer>> oddEvenMap = list19.stream().collect(Collectors.partitioningBy(i->i%2==0));
            System.out.println("Even "+oddEvenMap.get(true));
            System.out.println("Odd "+oddEvenMap.get(false));


    }
}
