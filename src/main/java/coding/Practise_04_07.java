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

public class Practise_04_07 {
    public static void main(String[] args) {
        // 1. Separate odd and even numbers
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        Map<Boolean, List<Integer>> collect = numbers.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even Number : " + collect.get(true));
        System.out.println("Odd Number : " + collect.get(false));
        // 2. Check if list contains only odd numbers
        List<Integer> oddNumbers = Arrays.asList(1, 3, 5, 7, 9);
        boolean isOdd = oddNumbers.stream().allMatch(i -> i % 2 != 0);
        if (isOdd) {
            System.out.println("Odd elements");
        } else {
            System.out.println("Odd Even Elements ");
        }

        // 3. Remove duplicate elements
        List<Integer> duplicateList = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
        List<Integer> collect1 = duplicateList.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(collect1);
        // 4. Frequency of each character
        String str = "programming is a funny language";
        Map<Character, Long> strMap = str.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(strMap);

        // 5. Frequency of each element
        List<Integer> freqList = Arrays.asList(10, 20, 10, 30, 20, 10);
        Map<Integer, Long> freqListMap = freqList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(freqListMap);

        // 6. Sort decimals in reverse order
        List<Double> decimals = Arrays.asList(3.4, 1.2, 5.6, 2.1);
        List<Double> collect2 = decimals.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(collect2);
        // 7. Join strings with prefix and suffix
        List<String> languages = Arrays.asList("Java", "Python", "C++");
        String joinedLanguages = languages.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinedLanguages);

        // 8. Multiples of 5
        List<Integer> multiplesList = Arrays.asList(3, 5, 10, 12, 15, 18, 20);
        List<Integer> collect3 = multiplesList.stream().filter(i -> i % 5 == 0).collect(Collectors.toList());
        System.out.println(collect3);
        // 9. Check vowels
        String vowelString = "ChatGPT";
        boolean isVowelPre = vowelString.toLowerCase().chars().mapToObj(i -> (char) i).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (isVowelPre) {
            System.out.println("Vowel is Present");
            Map<Character, Long> isVowelPreMap = vowelString.toLowerCase().chars().mapToObj(i -> (char) i).filter(i -> "aeiou".indexOf(i) != -1)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(isVowelPreMap);
            long count = isVowelPreMap.values().stream().mapToLong(Long::longValue).sum();
            System.out.println(count);
        } else {
            System.out.println("VOwel is not present ");
        }

        // 10. Max and Min
        List<Integer> minMaxList = Arrays.asList(5, 2, 9, 1, 7);
        int min = minMaxList.stream().min(Comparator.naturalOrder()).get();
        int max = minMaxList.stream().max(Comparator.naturalOrder()).get();
        System.out.println(min);
        System.out.println(max);

        // 11. Merge two unsorted arrays
        int[] arr1 = {5, 2, 8};
        int[] arr2 = {3, 7, 1};
        int[] merged = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).toArray();
        System.out.println(Arrays.toString(merged));

        // 12. Merge arrays without duplicates
        int[] arr3 = {1, 2, 3, 4};
        int[] arr4 = {3, 4, 5, 6};
        int[] mergedd = IntStream.concat(Arrays.stream(arr3), Arrays.stream(arr4)).sorted().distinct().toArray();
        System.out.println(Arrays.toString(mergedd));

        // 13. Three max and three min
        List<Integer> threeNumbers = Arrays.asList(10, 5, 8, 20, 20, 3, 25, 1);
        List<Integer> collect4 = threeNumbers.stream().sorted().distinct().limit(3).collect(Collectors.toList());
        System.out.println(collect4);
        List<Integer> maxNum = threeNumbers.stream().sorted(Comparator.reverseOrder()).distinct().limit(3).collect(Collectors.toList());
        System.out.println(maxNum);

        // 14. Anagram strings
        String s1 = "Listen";
        String s2 = "Silent";
        s1 = Stream.of(s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        s2 = Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (s1.equals(s2)) {
            System.out.println("Words are anagram");
        } else {
            System.out.println("Words are not anagram");
        }
        // 15. Sum of digits
        int number = 12345;
        int sumOfDigits = Stream.of(String.valueOf(number).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumOfDigits);

        // 16. Factorial
        int factorialNumber = 5;
        int factorail = IntStream.rangeClosed(1,factorialNumber).reduce(1,(a,b)->a*b);
        System.out.println(factorail);

        // 17. Second largest
        int[] secondLargestArr = {10, 5, 20, 8, 15};
        int secondLargestNumber = Arrays.stream(secondLargestArr).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargestNumber);

        // 18. Sort strings by length
        List<String> words = Arrays.asList("Java", "C", "Python", "Go");
        words.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

        // 19. Sum and average
        int[] numbersArray = {10, 20, 30, 40};
        int sumOfArrays = Arrays.stream(numbersArray).sum();
        double average = Arrays.stream(numbersArray).average().orElse(0);
        System.out.println(sumOfArrays);
        System.out.println(average);

        // 20. Common elements
        int[] commonArr1 = {1, 2, 3, 4};
        int[] commonArr2 = {3, 4, 5, 6};
       int[] commonEle =  Arrays.stream(commonArr1).filter(i->Arrays.stream(commonArr2).anyMatch(j->i==j)).toArray();
        System.out.println(Arrays.toString(commonEle));

        // 21. Reverse each word
        String sentence = "Java Stream API";
        String reverseWord = Stream.of(sentence.split(" ")).map(i->new StringBuffer(i).reverse()).collect(Collectors.joining(" "));
        System.out.println(reverseWord);
        String reverseSentence = new StringBuffer(sentence).reverse().toString();
        System.out.println(reverseSentence);
        // 22. Reverse string
        String reverseString = "Hello";
        String reverseStringS = new StringBuffer(reverseString).reverse().toString();
        String reverseStringSS = Stream.of(reverseString.split("")).collect(StringBuilder::new,(a,b)->a.insert(0,b),StringBuilder::append).toString();
        System.out.println(reverseStringSS);
        System.out.println(reverseStringS);

        // 23. First 10 natural numbers
        int naturalNumberLimit = 10;
        IntStream.rangeClosed(1,naturalNumberLimit).forEach(System.out::println);
        int sum = IntStream.rangeClosed(1, naturalNumberLimit).sum();
        System.out.println(sum);

        // 24. Reverse integer array
        int[] reverseArray = {1, 2, 3, 4, 5};
        int[] reverseArraye = IntStream.range(0,reverseArray.length).map(i->reverseArray[reverseArray.length-1-i]).toArray();
        System.out.println(Arrays.toString(reverseArraye));

        // 25. First 10 even numbers
        int evenLimit = 10;
        IntStream.rangeClosed(1,evenLimit).map(i->i*2).forEach(System.out::println);

        // 26. Most repeated element
        int[] repeatedArray = {1, 2, 3, 2, 4, 2, 5};
        Map<Integer,Long> repeatedArrayMAp  = Arrays.stream(repeatedArray).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map.Entry<Integer,Long> mostRepEle = repeatedArrayMAp.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(mostRepEle);

        // 27. Palindrome check
        String palindrome = "madam";
        boolean isPalindrome = IntStream.rangeClosed(1,palindrome.length()/2).allMatch(i->palindrome.charAt(i)==palindrome.charAt(palindrome.length()-i-1));
        if (isPalindrome){
            System.out.println("String is palindrome");
        }else{
            System.out.println("String not palindrome ");
        }

        // 28. Prime number
        int primeNumber = 17;
        boolean isPrime = primeNumber>1&&IntStream.rangeClosed(2,(int)Math.sqrt(primeNumber)).noneMatch(i->primeNumber%i==0);
        if(isPrime){
            System.out.println("Prime Number ");
        }else{
            System.out.println("Not prime Number ");
        }

        // 29. Armstrong number
        int armstrong = 153;
        int sumOfAmStrong = Stream.of(String.valueOf(armstrong).split(""))
                .mapToInt(Integer::parseInt)
                .map(i->(int)Math.pow(i,String.valueOf(armstrong).length()))
                .sum();
        if(armstrong==sumOfAmStrong){
            System.out.println("Number is armstrong");
        }else{
            System.out.println("Number not armStrong");
        }

        // 30. Strings starting with number
        List<String> numberStrings = Arrays.asList("1apple", "banana", "3cat", "dog");
        List<String> collect5 = numberStrings.stream().filter(i -> Character.isDigit(i.charAt(0))).collect(Collectors.toList());
        System.out.println(collect5);
        // 31. Extract duplicate elements
        int[] duplicateArray = {1, 2, 3, 2, 4, 5, 1, 6};
Set<Integer> uniqueSet = new HashSet<>();
Set<Integer> duplicateSet = Arrays.stream(duplicateArray).boxed().filter(i->!uniqueSet.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateSet);
        // 32. Duplicate characters
        String duplicateCharString = "programming";
        Set<String> uniqueStr = new HashSet<>();
        Set<String> duplicateStr = Stream.of(duplicateCharString.split("")).filter(i->!uniqueStr.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateStr);

        // 33. First repeated character
        // 34. First non repeated character

        String repeatedChar = "Small consistent steps build the tallest mountains".toLowerCase().replaceAll("\\s+","");
        Map<String,Long> repeatedCharMap = Stream.of(repeatedChar.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        System.out.println(repeatedCharMap);
        String firstRepChar = repeatedCharMap.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
        String firstNonRepChar = repeatedCharMap.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
        System.out.println("firstRepChar "+firstRepChar);
        System.out.println("firstNonRepChar "+firstNonRepChar);


        // 35. Fibonacci series
        int fibonacciLimit = 10;
        Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[0]+f[1]}).limit(10).map(i->i[0]).forEach(System.out::println);

        // 36. First 10 odd numbers
        int oddLimit = 10;
        IntStream.rangeClosed(0,oddLimit).map(i->i*2+1).forEach(System.out::println);

        // 37. Last element of array
        int[] lastElementArray = {10, 20, 30, 40, 50};
        int lastEle = Arrays.stream(lastElementArray).boxed().skip(lastElementArray.length-1).findFirst().get();
        System.out.println(lastEle);

        // 38. Calculate age
        // 39. Date format
        LocalDate dob = LocalDate.of(2000, 5, 15);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(dob,today));
        DateTimeFormatter newFormat = DateTimeFormatter.ofPattern("MM-dd-YYYY");
        System.out.println(dob.format(newFormat));


        // 40. String immutability example
        String immutable = "Hello";
        String newStr = immutable.concat("  World");
        System.out.println(immutable);
        System.out.println(newStr);

        // 41. Move zeros to end
        int[] zeroArray = {1, 0, 2, 0, 3, 4, 0, 5};

        int[] newArrayJoine = IntStream.concat(Arrays.stream(zeroArray).filter(i -> i != 0), Arrays.stream(zeroArray).filter(i -> i == 0)).toArray();
        System.out.println(Arrays.toString(newArrayJoine));
        // 42. Sort map by value
        Map<String, Integer> map = new HashMap<>();
        map.put("A", 5);
        map.put("B", 2);
        map.put("C", 8);
        map.put("D", 1);
        map.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).forEach(System.out::println);
        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);


        // 43. Special function input
        int specialInput1 = 7;
        int specialInput2 = 11;
        int result = Stream.of(specialInput1,specialInput2)
                .mapToInt(Integer::intValue)
                .reduce(18,(a,b)->a-b);
        System.out.println(result);


        // 44. Change String list to Character
        List<String> stringList = Arrays.asList("Java", "Stream");
       List<Character> characterList= stringList.stream().flatMap(i->i.chars().mapToObj(ij->(char)ij)).collect(Collectors.toList());
        System.out.println(characterList);
        // 45. Group words by length
        List<String> wordList = Arrays.asList("Java", "is", "fun", "Stream", "API");
Map<Integer,List<String>> wordListMap = wordList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(wordListMap);
        // 46. Missing number
        int[] missingNumberArray = {1, 2, 3, 5, 6};
        int missingNumber = IntStream.rangeClosed(1,missingNumberArray.length+1).sum()-Arrays.stream(missingNumberArray).sum();
        System.out.println(missingNumber);

        // 47. Camel case conversion
        String camelCaseInput = "heLLOworLDfrOmjAVA";
        String newcCamel = camelCaseInput.substring(0, 1).toUpperCase() + camelCaseInput.substring(1).toLowerCase();

        System.out.println(newcCamel);
    }
}
