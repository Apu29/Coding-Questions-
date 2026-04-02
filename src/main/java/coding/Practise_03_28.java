package coding;

import java.sql.Array;
import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_03_28 {

        public static void main(String[] args) {

            // To find the uppercase, lowercase, digits and special characters
            String str1 = "Java123@#StreamAPI";
            Map<String, List<Character>> character = str1.chars().mapToObj(c->(char)c)
                    .collect(Collectors.groupingBy(ch->
                    {
                    if (Character.isDigit(ch)) return "Digit";
                else if (Character.isLetter(ch)) return "Letter";
                else return "Special Character";
                    }
                    ));
            System.out.println(character);

            // Rotate Array Elements Left and Right
            int[] arr1 = {1, 2, 3, 4, 5};
            int k = 3 ;//rotate
            int[] arr1Rotate = IntStream.range(0,arr1.length)
                    .map(i->arr1[(i+ arr1.length-k)% arr1.length]).toArray();
            System.out.println(Arrays.toString(arr1Rotate));

            // Remove Vowels from String
            String str2 = "Hello World".toLowerCase().replaceAll("[aeiou]"," ");
            System.out.println(str2);


            // Capitalize First Letter of Each Word
            String str3 = "java stream api practice";
            String str3New = Stream.of(str3.split("\\s+"))
                    .map(word->word.substring(0,1).toUpperCase()+word.substring(1).toLowerCase())
                    .collect(Collectors.joining(" "));

            // Count Vowels and Consonants
            String str4 = "Java Stream API";
            List<Character> vowels = str4.toLowerCase().chars().mapToObj(c->(char)c)
                    .filter(i->"aeiou".indexOf(i)!=-1)
                    .collect(Collectors.toList());
            System.out.println(vowels);

            List<Character> constants =  str4.toLowerCase().chars().mapToObj(c->(char)c)
                    .filter(i->Character.isLetter(i) && "aeiou".indexOf(i)==-1)
                    .collect(Collectors.toList());
            System.out.println(constants);
            // Count Digits in a Number
            int num1 = 123456;
            long countDidgits = Stream.of(String.valueOf(num1).split("")).collect(Collectors.counting());
            System.out.println(countDidgits);
            // Flatten Nested List
            List<List<Integer>> nestedList =
                    List.of(List.of(1,2), List.of(3,4), List.of(5,6));
            List<Integer> flatNestedList = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
            System.out.println(flatNestedList);

            // Convert Stream to Array
            List<Integer> list1 = List.of(1,2,3,4,5);
            Object[] arri9 = list1.stream().toArray();
            System.out.println(Arrays.toString(arri9));


            // Convert List to Map
            List<String> list2 = List.of("A","B","C");
            Map<String,Integer> list2Map = IntStream.range(0,list2.size()).boxed().collect(Collectors.toMap(list2::get,i->i));
            System.out.println(list2Map);
            // Find missing number
            int[] arr2 = {1,2,4,5};
            int li= arr2.length+1;
            int missingNum = IntStream.rangeClosed(1,li).sum()-Arrays.stream(arr2).sum();
            System.out.println(missingNum);

            // Longest String
            List<String> list3 = List.of("Java","Stream","API","Programming");
            String longestString = list3.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
            System.out.println(longestString);

            // Group words by length
            List<String> list4 = List.of("Java","is","fun","Stream");
            Map<Integer,List<String>> list4Gorp = list4.stream().collect(Collectors.groupingBy(String::length));
            System.out.println(list4Gorp);

            // Change String list to Character
            List<String> list5 = List.of("abc","de");
            List<Character> list5Charcater = list5.stream().flatMap(i->i.chars().mapToObj(c->(char)c)).collect(Collectors.toList());
            System.out.println(list5Charcater);
            // Sort Map by value
            Map<String,Integer> map1 = Map.of("A",10,"B",30,"C",20);
            map1.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).forEach(System.out::println);

            // Move zeroes to end
            int[] arr3 = {0,1,0,3,12};
            int[] arr3Zero = IntStream.concat(Arrays.stream(arr3).filter(i->i!=0),Arrays.stream(arr3).filter(i->i==0)).toArray();
            System.out.println(Arrays.toString(arr3Zero));

            // String immutability
            String str5 = "Java";
            String str = str5.concat("pooja");
            System.out.println(str5);
            System.out.println(str);
            // Date format
            // Calculate age
            LocalDate dob = LocalDate.of(2000,1,1);
            LocalDate today = LocalDate.now();
            System.out.println(ChronoUnit.YEARS.between(dob,today));
            DateTimeFormatter formatee = DateTimeFormatter.ofPattern("yyyy dd MMM");
            System.out.println(dob.format(formatee));

            // Last element of list
            List<Integer> list6 = List.of(10,20,30);
            int last = list6.stream().skip(list6.size()-1).findFirst().get();
            System.out.println(last);

            // First 10 odd numbers
            int limit1 = 10;
            List<Integer> oddMuber = IntStream.range(0,limit1).map(i->i*2+1).boxed().collect(Collectors.toList());
            System.out.println(oddMuber);
            // Fibonacci series
           // int fibLimit = 10;
            Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[1]+f[0]}).limit(10).map(f->f[0]).forEach(System.out::println);

            // First non-repeated character
            // First repeated character

            String str6 = "First non-repeated character".replaceAll("\\s+","").toLowerCase();
            Map<String,Long> str6MAp = Stream.of(str6.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
            String firstNonRep = str6MAp.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
            System.out.println(firstNonRep);
            String firstRep = str6MAp.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
            System.out.println(firstRep);
            System.out.println(str6MAp);



            // Duplicate characters
            String str8 = "programming";
            Set<String> uniqueSr = new HashSet<>();
            Set<String> duplicateStr  = Stream.of(str8.split("")).filter(i->!uniqueSr.add(i)).collect(Collectors.toSet());
            System.out.println(duplicateStr);

            // Extract duplicate elements
            List<Integer> list7 = List.of(1,2,3,2,4,1);
            Set<Integer> uniqueInt = new HashSet<>();
            Set<Integer> duplicateInt = list7.stream().filter(i->!uniqueInt.add((Integer) i)).collect(Collectors.toSet());
            System.out.println(duplicateInt);


            List<String> list8 = List.of("1abc","abc","2xyz");

            // Armstrong number
            int armstrong = 153;
            int lengthy = String.valueOf(armstrong).length();
            int sum = Stream.of(String.valueOf(armstrong).split(""))
                    .mapToInt(Integer::parseInt)
                    .map(i->(int)Math.pow(i,lengthy)).sum();
            if(armstrong==sum){
                System.out.println("armstring");
            }else{
                System.out.println("not ");
            }

            // Prime number
            int prime = 29;
            boolean isPrime = prime>1&&IntStream.rangeClosed(2,(int)Math.sqrt(prime)).noneMatch(i->prime%i==0);
            if(isPrime){
                System.out.println("is prime");
            }else{
                System.out.println("not");
            }

            // Palindrome
            String str9 = "madam";
            boolean ispalindrome = IntStream.rangeClosed(1,str9.length()/2)
                    .allMatch(i->str9.charAt(i)==str9.charAt(str9.length()-i-1));
            if(ispalindrome){
                System.out.println("palindrome");
            }else{
                System.out.println("mot palindrome");
            }

            // Most repeated element
            int[] arr4 = {1,2,2,3,3,3};
            Map<Integer,Long> arr4Map = Arrays.stream(arr4).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));

            Map.Entry mostRepEle = arr4Map.entrySet().stream().max(Map.Entry.comparingByValue()).get();
            System.out.println(mostRepEle);

            // First 10 even numbers
            int limit2 = 10;
            IntStream.rangeClosed(1,limit2).map(i->i*2).forEach(System.out::println);

            // Reverse array
            int[] arr5 = {1,2,3,4,5};
            int[] revArr5 = IntStream.range(0, arr5.length).map(i->arr5[arr5.length-1-i]).toArray();
            System.out.println(Arrays.toString(revArr5));

            // Sum of first 10 natural numbers
            int n = 10;
            IntStream.rangeClosed(1,10).forEach(System.out::println);

            // Reverse string
            String str10 = "Java";
            String revStr10 = Stream.of(str10.split(""))
                    .collect(StringBuilder::new ,(a,b)->a.insert(0,b),StringBuilder::append).toString();
            System.out.println(revStr10);

            // Reverse sentence & trim
            String str11 = "  Java   Stream   API  ".trim().replaceAll("\\s+"," ");
            String revStr11 = new StringBuffer(str11).reverse().toString();
            System.out.println(revStr11);

            // Reverse each word
            String str12 = "Java Stream API";
            String revStr12 = Stream.of(str12.split(" ")).map(i->new StringBuffer(i).reverse()).collect(Collectors.joining(" "));
            System.out.println(revStr12);

            // Common elements
            int[] arr6 = {1,2,3,4};
            int[] arr7 = {3,4,5,6};
            int[] commonEle = Arrays.stream(arr6).filter(i->Arrays.stream(arr7).anyMatch(j->i==j)).toArray();
            System.out.println(Arrays.toString(commonEle));

            // Sum & average
            List<Integer> list9 = List.of(1,2,3,4,5);
            int sumOfList = list9.stream().mapToInt(Integer::intValue).sum();
            double average = list9.stream().mapToDouble(Integer::intValue).average().orElse(0);
            System.out.println(sumOfList);
            System.out.println(average);

            // Sort strings by length
            List<String> list10 = List.of("Java","API","Stream");
            list10.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

            // Second largest number
            int[] arr8 = {10,20,30,40};
            int secondLargestNumber = Arrays.stream(arr8).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
            System.out.println(secondLargestNumber);

            // Factorial
            int fact = 5;
            int factorialOf = IntStream.rangeClosed(1,fact).reduce(1,(a,b)->a*b);
            System.out.println(factorialOf);

            // Sum of digits
            int num2 = 1234;
            int sumOfDigits = Stream.of(String.valueOf(num2).split("")).collect(Collectors.summingInt(Integer::parseInt));
            System.out.println(sumOfDigits);

            // Anagram
            String s1 = "listen";
            String s2 = "silent";
            s1=Stream.of(s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
            s2=Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
            if(s1.equals(s2)){
                System.out.println("words are anagram");
            }else{
                System.out.println("Words are not anagram");
            }

            // Top 3 max & min
            List<Integer> list11 = List.of(10,20,30,40,50);
            System.out.println("Max three");
            list11.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
            System.out.println("Min Three");
            list11.stream().sorted().limit(3).forEach(System.out::println);

            // Merge sorted without duplicates
            int[] arr9 = {1,2,3};
            int[] arr10 = {2,3,4};
            int[] merge = IntStream.concat(Arrays.stream(arr9), Arrays.stream(arr10)).sorted().distinct().toArray();
            System.out.println(Arrays.toString(merge));

            // Merge and sort
            int[] arr11 = {3,1,5};
            int[] arr12 = {2,4,6};
            int[] merged = IntStream.concat(Arrays.stream(arr11), Arrays.stream(arr12)).sorted().distinct().toArray();
            System.out.println(Arrays.toString(merged));

            // Max & Min
            List<Integer> list12 = List.of(5,10,15);
            int min = list12.stream().min(Comparator.naturalOrder()).get();
            int max = list12.stream().max(Comparator.naturalOrder()).get();
            System.out.println(min);
            System.out.println(max);

            // Vowels check
            String str13 = "Hello World";
            boolean isVowel = str13.toLowerCase().chars().mapToObj(c->(char)c).anyMatch(i->"aeiou".indexOf(i)!=-1);
            if(isVowel){
                System.out.println("Contains vowels ");
                Map<Character,Long> isVowelMap = str13.toLowerCase().chars().mapToObj(c->(char)c)
                        .filter(i->"aeiou".indexOf(i)!=-1).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                long count = isVowelMap.values().stream().mapToLong(Long::longValue).sum();
                System.out.println(isVowelMap);
                System.out.println(count);
            }else{
                System.out.println("Does not contains vowels ");
            }



            // Multiples of 5
            List<Integer> list13 = List.of(5,10,12,15,20);
            list13.stream().filter(i->i%5==0).forEach(System.out::println);

            // Join strings
            List<String> list14 = List.of("A","B","C");
            String joinedList14= list14.stream().collect(Collectors.joining(",","[","]"));
            System.out.println(joinedList14);

            // Sort decimals reverse
            List<Double> list15 = List.of(1.2,3.4,2.1);
            list15.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

            // Frequency of elements
            List<String> list16 = List.of("A","B","A","C");
            Map<String,Long> list16Map = list16.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(list16Map);

            // Frequency of characters
            String str14 = "hello";
            Map<Character,Long> str14Map = str14.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(str14Map);

            // Remove duplicates
            List<Integer> list17 = List.of(1,2,2,3,3);
            list17.stream().sorted().distinct().forEach(System.out::println);

            // Only odd numbers check
            List<Integer> list18 = List.of(1,3,5,7);
            boolean isAllOdd =  list18.stream().allMatch(i->i%2!=0);
            if(isAllOdd){
                System.out.println("Contains all odd elements");
            }else{
                System.out.println("Contains even and odd elements");
            }

            // Separate odd and even
            List<Integer> list19 = List.of(1,2,3,4,5,6);
            Map<Boolean,List<Integer>> list19Map = list19.stream().collect(Collectors.partitioningBy(i->i%2==0));
            System.out.println("Even Number : "+list19Map.get(true));
            System.out.println("Odd Number : "+list19Map.get(false));


    }
}
