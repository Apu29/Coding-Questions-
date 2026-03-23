package coding;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_03_24 {



        public static void main(String[] args) {

            // 1. Separate odd and even numbers
            List<Integer> list1 = Arrays.asList(10, 15, 20, 25, 30, 35);
            Map<Boolean,List<Integer>> oddEvenMap = list1.stream().collect(Collectors.partitioningBy(i->i%2==0));
            System.out.println("Even Number : "+oddEvenMap.get(true));
            System.out.println("Odd Number : "+oddEvenMap.get(false));

            // 2. Check list contains only odd numbers
            List<Integer> list2 = Arrays.asList(1, 3, 5, 7, 9);
            boolean isAllOdd = list2.stream().allMatch(i->i%2!=0);
            if(isAllOdd){
                System.out.println("Contains all odd Number");
            }else{
                System.out.println("Contains all Even Number");
            }

            // 3. Remove duplicates
            List<Integer> list3 = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
            list3.stream().sorted().distinct().forEach(System.out::println);

            // 4. Character frequency
            String str1 = "java stream api practice";
            Map<Character,Long> charMap = str1.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(charMap);

            // 5. String frequency in list
            List<String> list4 = Arrays.asList("apple", "banana", "apple", "orange", "banana");
            Map<String,Long> strFrequency = list4.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            System.out.println(strFrequency);

            // 6. Sort decimals
            List<Double> list5 = Arrays.asList(10.5, 3.2, 7.8, 1.1);
            list5.stream().sorted().forEach(System.out::println);
            list5.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

            // 7. Join strings
            List<String> list6 = Arrays.asList("A", "B", "C");
            String joinedStr = list6.stream().collect(Collectors.joining(",","[","]"));
            System.out.println("joinedStr : "+joinedStr);

            // 8. Multiples of 5
            List<Integer> list7 = Arrays.asList(3, 5, 10, 12, 15, 20);
            list7.stream().filter(i->i%5==0).forEach(System.out::println);

            // 9. Vowels in string
            String str2 = "Hello World Java";
            boolean isVowelPre = str2.replaceAll("\\s+","").toLowerCase().chars().mapToObj(c->(char)c).anyMatch(i->"aeiou".indexOf(i)!=-1);
            if(isVowelPre){
                System.out.println("Vowels are present ");
                Map<Character,Long> isVowelPreMAp  = str2.replaceAll("\\s+","").toLowerCase().chars().mapToObj(c->(char)c)
                        .filter(i->"aeiou".indexOf(i)!=-1)
                        .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
                System.out.println(isVowelPreMAp);
                long count = isVowelPreMAp.values().stream().mapToLong(Long::longValue).sum();
                System.out.println(count);
            }else{
                System.out.println("Vowels are not present ");
            }
            // 10. Max and Min
            List<Integer> list8 = Arrays.asList(10, 5, 30, 2, 50);
            int min = list8.stream().min(Comparator.naturalOrder()).get();
            System.out.println("min : "+min);
            int max = list8.stream().max(Comparator.naturalOrder()).get();
            System.out.println("max : "+max);

            // 11. Merge two lists
            List<Integer> list9 = Arrays.asList(5, 2, 8);
            List<Integer> list10 = Arrays.asList(1, 9, 3);

            List<Integer> mergedList = Stream.concat(list9.stream(),list10.stream()).sorted().collect(Collectors.toList());
            System.out.println(mergedList);

            // 12. Merge without duplicates
            List<Integer> list11 = Arrays.asList(1, 2, 3);
            List<Integer> list12 = Arrays.asList(2, 3, 4);
            List<Integer> mergedL = Stream.concat(list11.stream(),list12.stream()).sorted().distinct().collect(Collectors.toList());
            System.out.println(mergedL);

            // 13. Three max & min
            List<Integer> list13 = Arrays.asList(10, 40, 20, 5, 60, 1);
            list13.stream().sorted().limit(3).forEach(System.out::println);
            list13.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

            // 14. Anagram
            String str3 = "listen";
            String str4 = "silent";
            str4=Stream.of(str4.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
            str3=Stream.of(str3.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
            if(str3.equals(str4)){
                System.out.println("Words are anagram");
            }else{
                System.out.println("Words are not anagram");
            }


            // 15. Sum of digits
            int num1 = 12345;
            int sumOfDigits = Stream.of(String.valueOf(num1).split("")).collect(Collectors.summingInt(Integer::parseInt));
            System.out.println(sumOfDigits);

            // 16. Factorial
            int num2 = 5;
            int factorial = IntStream.rangeClosed(1,num2).reduce(1,(a,b)->a*b);
            System.out.println(factorial);

            // 17. Second largest
            int[] arr1 = {10, 20, 5, 30, 25};
            int secondLargestNumber = Arrays.stream(arr1).boxed().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
            System.out.println(secondLargestNumber);

            // 18. Sort strings by length
            List<String> list14 = Arrays.asList("Java", "Stream", "API", "Code");
            list14.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

            // 19. Sum & average
            List<Integer> list15 = Arrays.asList(10, 20, 30, 40);
            int sum = list15.stream().mapToInt(Integer::intValue).sum();
            double avaerage = list15.stream().mapToInt(Integer::intValue).average().orElse(0);
            System.out.println(sum+"  ------   "+avaerage);

            // 20. Common elements
            List<Integer> list16 = Arrays.asList(1, 2, 3, 4);
            List<Integer> list17 = Arrays.asList(3, 4, 5, 6);

            list16.stream().filter(list17::contains).forEach(System.out::println);

            // 21. Reverse words
            String str5 = "Java Stream API";
            String str5Rev = Stream.of(str5.split(" ")).map(w->new StringBuffer(w).reverse()).collect(Collectors.joining(" "));
            System.out.println(str5Rev);

            // 22. Reverse sentence & trim
            String str6 = "  Java   Stream   API  ";
            String str6Rev = Stream.of(str6.trim().split("\\s+"))
                    .reduce((a,b)->b+" "+a).orElse("");
            System.out.println(str6Rev);


            // 23. Reverse string
            String str7 = "Java";
            StringBuilder strRev = Stream.of(str7.split("")).collect(StringBuilder::new,(a,b)->a.insert(0,b),StringBuilder::append);
            System.out.println(strRev);

            // 24. First 10 natural numbers
            int naturalLimit = 10;
            IntStream.rangeClosed(1,naturalLimit).forEach(System.out::println);
            int sumOfNaturalNumber = IntStream.rangeClosed(1,naturalLimit).sum();
            System.out.println(sumOfNaturalNumber);
            // 25. Reverse array
            int[] arr2 = {1, 2, 3, 4, 5};

            // 26. First 10 even numbers
            int evenLimit = 10;
            IntStream.rangeClosed(1,evenLimit).map(i->i*2).forEach(System.out::println);

            // 27. Most repeated element
            int[] arr3 = {1, 2, 2, 3, 3, 3, 4};
            Map<Integer,Long> arr3Map = Arrays.stream(arr3).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            Entry mostRepeatedEle = arr3Map.entrySet().stream().max(Entry.comparingByValue()).get();
            System.out.println(mostRepeatedEle);

            // 28. Palindrome
            String str8 = "madam";
            boolean  isPalindrome = IntStream.rangeClosed(1,str8.length()/2).allMatch(i->str8.charAt(i)== str8.charAt(str8.length()-i-1));
            if(isPalindrome){
                System.out.println("String is palindrome");
            }else{
                System.out.println("not palindrome");
            }

            // 29. Prime check
            int num3 = 17;
            boolean isPrime = num3>1&&IntStream.rangeClosed(2,(int)Math.sqrt(num3)).noneMatch(i->num3%i==0);
            if(isPrime){
                System.out.println("Prime");
            }else{
                System.out.println("mot prime");
            }

            // 30. Armstrong number
            int num4 = 153;
            int length = String.valueOf(num4).length();
            int sumf = Stream.of(String.valueOf(num4).split(""))
                    .mapToInt(Integer::parseInt)
                    .map(i->(int)Math.pow(i,length))
                    .sum();

            // 31. Strings starting with number
            List<String> list18 = Arrays.asList("1abc", "abc", "2xyz");
            list18.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);


            // 32. Duplicate elements
            List<Integer> list19 = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
            Set<Integer> uniqueInt = new HashSet<>();
            Set<Integer> duplicateInt = list19.stream().filter(i->!uniqueInt.add(i)).collect(Collectors.toSet());Collectors.toSet();
            System.out.println(duplicateInt);

            // 33. Duplicate characters
            String str9 = "programming Is a language Understood by computer and humans ".replaceAll("\\s+","").toLowerCase();
            Set<String> uniqueString = new HashSet<>();
            Set<String> duplicateString = Stream.of(str9.split("")).filter(i->!uniqueString.add(i)).collect(Collectors.toSet());
            System.out.println(duplicateString);

            // 34. First repeated character
            String str10 = "swiss stress eats icecream".replaceAll("s//+","").toLowerCase();
            Map<String,Long> str10Map = Stream.of(str10.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new, Collectors.counting()));
            System.out.println(str10Map);
            String firstRepChar = str10Map.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
            System.out.println(firstRepChar);

            // 35. First non-repeated character
            String firstNonRepChar = str10Map.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
            System.out.println(firstNonRepChar);

            // 36. Fibonacci
            int fibLimit = 10;
            Stream.iterate(new int[]{0,1}, f->new int[]{f[1],f[1]+f[0]}).limit(10).map(f->f[0]).forEach(System.out::println);


            // 37. First 10 odd numbers
            int oddLimit = 10;
            IntStream.rangeClosed(1,oddLimit).map(i->i*2+1).forEach(System.out::println);

            // 38. Last element of list
            List<Integer> list20 = Arrays.asList(10, 20, 30, 40);
            int lastEle = list20.stream().skip(list20.size()-1).findFirst().get();
            System.out.println(lastEle);

            // 39. Age calculation
            LocalDate dob = LocalDate.of(1995,12,29);
            LocalDate today = LocalDate.now();
            System.out.println(ChronoUnit.YEARS.between(dob,today));

            // 40. Date format
            DateTimeFormatter nformat = DateTimeFormatter.ofPattern("MMM-yyyy-dd");
            System.out.println(dob.format(nformat));


            // 41. String immutability
            String str12 = "Java";
            String f = str12.concat(" World");
            System.out.println(str12);
            System.out.println(f);

            // 42. Sort map by value
            Map<String, Integer> map = new HashMap<>();
            map.put("A", 5);
            map.put("B", 2);
            map.put("C", 8);
            map.put("D", 1);

            map.entrySet().stream()
                    .sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).forEach(System.out::println);




            // 43. Swap inputs
            int a = 7;
            int b = 11;
            int result = Stream.of(a,b).mapToInt(Integer::intValue).reduce(18,(a1,b1)->a1-b1);
            System.out.println(result);

            // 44. String list to characters
            List<String> list21 = Arrays.asList("Java", "Code");
            List<Character> charList21 = list21.stream().flatMap(i->i.chars().mapToObj(c->(char)c)).collect(Collectors.toList());
            System.out.println(charList21);

            // 45. Group by length
            List<String> list22 = Arrays.asList("Java", "API", "Stream", "Code");
            Map<Integer,List<String>> mapList22 = list22.stream().collect(Collectors.groupingBy(String::length));
            System.out.println(mapList22);
            // 46. Longest string
            List<String> list23 = Arrays.asList("Java", "StreamAPI", "Code");
            String longestStr = list23.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
            System.out.println(longestStr);

            // 47. Missing number
            int[] arr4 = {1, 2, 3, 5};
            int Length = arr4.length+1;
            int missingNumber = IntStream.rangeClosed(1,Length).sum() - Arrays.stream(arr4).sum();
            System.out.println(missingNumber);


            // 48. List to Map
            List<String> list24 = Arrays.asList("A", "B", "C");
            Map<String,Integer> list24MAp = IntStream.range(0,list24.size()).boxed().collect(Collectors.toMap(list24::get,i->i));
            System.out.println(list24MAp);

            // 49. Stream to Array
            List<Integer> list25 = Arrays.asList(1, 2, 3, 4);
            Object[] newarray = list25.stream().toArray();
            System.out.println(Arrays.toString(newarray));


            // 50. Flatten nested list
            List<List<Integer>> nestedList = Arrays.asList(
                    Arrays.asList(1, 2),
                    Arrays.asList(3, 4),
                    Arrays.asList(5, 6)
            );
            List<Integer> integerdd = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
            System.out.println(integerdd);

            // 51. Count digits
            int num5 = 123456;
            Long count = Stream.of(String.valueOf(num5).split("")).collect(Collectors.counting());
            System.out.println(count);

            // 52. Vowels & consonants
            String str13 = "Hello Java";

            // 53. Capitalize words
            String str14 = "java stream api".toUpperCase();
            System.out.println(str14);

            // 54. Remove vowels
            String str15 = "Hello World".toLowerCase().replaceAll("[aeiou]"," ");
            System.out.println(str15);

            // 55. Rotate array
            int[] arr5 = {1, 2, 3, 4, 5};
            int k = 2;
            int lengthgg = arr5.length;
            int[] rotate = IntStream.range(0,lengthgg)
                    .map(i->arr5[(i+lengthgg-k)%lengthgg])
            .toArray();
            System.out.println();

            // 56. Character types
            String str16 = "Java123@#";
            Map<String,List<Character>> countOfTypes = str16.chars().mapToObj(c->(char)c)
                    .collect(Collectors.groupingBy(ch->
                    {
                        if (Character.isDigit(ch)) return "Digit";
                            else if(Character.isLetter(ch)) return "Character";
                            else return "Special";
                    }
        ));
            System.out.println(countOfTypes);

        }

}
