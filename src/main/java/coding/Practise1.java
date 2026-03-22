package coding;
//march 20 

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise1 {
    public static void main(String[] args) {
        // 1. Separate odd and even numbers
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Map<Boolean,List<Integer>> oddEvenMap = numbers.stream().collect(Collectors.partitioningBy(i->i%2==0));
        System.out.println("Even Number : "+oddEvenMap.get(true));
        System.out.println("Odd Number : "+oddEvenMap.get(false));


        // 2. Check if list contains only odd numbers
        List<Integer> oddNumbers = Arrays.asList(1,2,3,5,7,9);
        boolean isOdd = oddNumbers.stream().allMatch(i->i%2!=0);
        if(isOdd) {
            System.out.println("contains only odd numbers");
        }else{
            System.out.println("contains even/odd numbers");
        }

        // 3. Remove duplicate elements
        List<Integer> duplicateList = Arrays.asList(1,2,3,2,4,5,1,6);
        duplicateList.stream().sorted().distinct().forEach(System.out::println);

        // 4. Frequency of each character
        String str = "programming";
        Map<Character,Long> strMap = str.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(strMap);

        // 5. Frequency of each element
        List<Integer> freqList = Arrays.asList(10,20,10,30,20,10);
        Map<Integer,Long> freqListMap = freqList.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(freqListMap);

        // 6. Sort decimals in reverse order
        List<Double> decimals = Arrays.asList(3.4,1.2,5.6,2.1);
        decimals.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        // 7. Join strings with prefix and suffix
        List<String> languages = Arrays.asList("Java","Python","C++");
        String joinedLanguages = languages.stream().collect(Collectors.joining(",","[","]"));
        System.out.println(joinedLanguages);

        // 8. Multiples of 5
        List<Integer> multiplesList = Arrays.asList(3,5,10,12,15,18,20);
        multiplesList.stream().filter(i->i%5==0).forEach(System.out::println);

        // 9. Check vowels
        String vowelString = "ChatGPT";
        boolean isVowel = vowelString.toLowerCase().chars().mapToObj(c->(char)c).anyMatch(i->"aeiou".indexOf(i)!=-1);
        if(isVowel){
            Map<Character,Long> isVowelMap = vowelString.toLowerCase().chars().mapToObj(c->(char)c).filter(i->"aeiou".indexOf(i)!=-1)
                    .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            Long count = isVowelMap.values().stream().mapToLong(Long::longValue).sum();
            System.out.println("Vowel is present");
            System.out.println(isVowelMap);
            System.out.println(count);
        }else{
            System.out.println("no vowel is present");
        }

        // 10. Max and Min
        List<Integer> minMaxList = Arrays.asList(5,2,9,1,7);
        int min = minMaxList.stream().min(Comparator.naturalOrder()).get();
        int max = minMaxList.stream().max(Comparator.naturalOrder()).get();
        System.out.println("min : "+min);
        System.out.println("max : "+max);

        // 11. Merge two unsorted arrays
        int[] arr1 = {5,2,8};
        int[] arr2 = {3,7,1};
        int[] merged = IntStream.concat(Arrays.stream(arr1),Arrays.stream(arr2)).toArray();
        System.out.println(Arrays.toString(merged));

        // 12. Merge arrays without duplicates
        int[] arr3 = {1,2,3,4};
        int[] arr4 = {3,4,5,6};
        int[] mergedWithoutDuplicate = IntStream.concat(Arrays.stream(arr3), Arrays.stream(arr4)).sorted().distinct().toArray();
        System.out.println(Arrays.toString(mergedWithoutDuplicate));

        // 13. Three max and three min
        List<Integer> threeNumbers = Arrays.asList(10,5,8,20,3,25,1);
        System.out.println("Three max :");
        threeNumbers.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
        System.out.println("Three min : ");
        threeNumbers.stream().sorted().limit(3).forEach(System.out::println);

        // 14. Anagram strings
        String s1 = "listen";
        String s2 = "silent";
        s1= Stream.of(s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        s2=Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if(s1.equals(s2)){
            System.out.println("Words are anagarm");
        }else{
            System.out.println("Words are not anagram");
        }
        // 15. Sum of digits
        int number = 12345;
        int sumOfDigits = Stream.of(String.valueOf(number).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println("sumOfDigits : "+sumOfDigits);

        // 16. Factorial
        int factorialNumber = 5;
        int factorial = IntStream.rangeClosed(1,factorialNumber).reduce(1,(a,b)->a*b);
        System.out.println(factorial);

        // 17. Second largest
        int[] secondLargestArr = {10,5,20,8,15,20};
        int secondLargestNumber = Arrays.stream(secondLargestArr).boxed().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
        System.out.println(secondLargestNumber);

        // 18. Sort strings by length
        List<String> words = Arrays.asList("Java","C","Python","Go");
        words.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

        // 19. Sum and average
        int[] numbersArray = {10,20,30,40};
        int sum = Arrays.stream(numbersArray).sum();
        double average = Arrays.stream(numbersArray).average().orElse(0);
        System.out.println("sum :"+sum);
        System.out.println("average : "+average);

        // 20. Common elements
        int[] commonArr1 = {1,2,3,4};
        int[] commonArr2 = {3,4,5,6};
        Arrays.stream(commonArr1).filter(i->Arrays.stream(commonArr2).anyMatch(y->y==i)).forEach(System.out::println);


        // 21. Reverse each word
        String sentence = "Java Stream API";
        String sentenceRev = Stream.of(sentence.split(" ")).map(word->new StringBuffer(word).reverse()).collect(Collectors.joining(" "));
        System.out.println(sentenceRev);

        // 22. Reverse string
        String reverseString = "Hello";
        StringBuilder reverseStringRev = Stream.of(reverseString.split(""))
                .collect(StringBuilder::new,(a,b)->a.insert(0,b),StringBuilder::append);
        System.out.println(reverseStringRev);

        //Reverse String sentence and remove extra spaces in between
        String ft = "Sky is    Blue";
        String fRev = Stream.of(ft.trim().split("\\s+")).reduce((a,b)->(b+" "+a)).stream().collect(Collectors.joining(" "));
        System.out.println(fRev);

        // 23. First 10 natural numbers
        int naturalNumberLimit = 10;
        IntStream.rangeClosed(1,naturalNumberLimit).forEach(System.out::println);
        int sumOfnaturalNum = IntStream.rangeClosed(1,naturalNumberLimit).sum();
        System.out.println(sumOfnaturalNum);

        // 24. Reverse integer array
        int[] reverseArray = {1,2,3,4,5};
        List<Integer> reverseList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        int[] array=IntStream.range(0,reverseArray.length).map(i->reverseArray[reverseArray.length-1-i]).toArray();
        System.out.println(Arrays.toString(array));
        List<Integer> list = IntStream.range(0,reverseList.size()).mapToObj(i->reverseList.get(reverseList.size()-1-i)).collect(Collectors.toList());
        System.out.println(list);

        // 25. First 10 even numbers
        int evenLimit = 10;
        IntStream.rangeClosed(1,10).map(i->i*2).forEach(System.out::println);

        // 26. Most repeated element
        int[] repeatedArray = {1,2,3,2,4,2,5};
        Map<Integer,Long> repeatedArrayMap = Arrays.stream(repeatedArray).boxed().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        Map.Entry<Integer,Long> mostRepEle = repeatedArrayMap.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(mostRepEle);

        // 27. Palindrome check
        String palindrome = "madadm";
        boolean isPalindrome = IntStream.rangeClosed(1,palindrome.length()/2)
                .allMatch(i->palindrome.charAt(i)==palindrome.charAt(palindrome.length()-i-1));
        if(isPalindrome){
            System.out.println("String is palindrome");
        }else{
            System.out.println("String is not palindrome");
        }

        // 28. Prime number
        int primeNumber = 17;
        boolean isprime =primeNumber>1&&IntStream.rangeClosed(2,(int)Math.sqrt(primeNumber)).noneMatch(i->primeNumber%i==0);
        if(isprime){
            System.out.println("is prime number");
        }else{
            System.out.println("is not prime number ");
        }

        // 29. Armstrong number
        int armstrong = 153;
        int length = String.valueOf(armstrong).length();
        int sumForArmstrong = String.valueOf(armstrong)
                .chars()
                .map(c->c-'0')
                .map(i->(int)Math.pow(i,length))
                .sum();
        System.out.println(armstrong==sumForArmstrong ? "ArmStrong Number ": "Not ArmStrong Number");

        // 30. Strings starting with number
        List<String> numberStrings = Arrays.asList("1apple","banana","3cat","dog");
        numberStrings.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);

        // 31. Extract duplicate elements
        int[] duplicateArray = {1,2,3,2,4,5,1,6};
        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateint = Arrays.stream(duplicateArray).boxed().filter(i->!uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateint);

        // 32. Duplicate characters
        String duplicateCharString = "programming is relevant for application development ".replaceAll("\\s+","").toLowerCase();
       Set<String> uniqueStr = new HashSet<>();
       Set<String> duplicateStr = Stream.of(duplicateCharString.split("")).filter(i->!uniqueStr.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateStr);



        // 33. First repeated character
        Map<String,Long> duplicateCharStringMap = Stream.of(duplicateCharString.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        System.out.println(duplicateCharStringMap);
        String firstRepChar = duplicateCharStringMap.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
        System.out.println("firstRepChar : "+firstRepChar);

        // 34. First non repeated character
        String nonFirstRepChar = duplicateCharStringMap.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
        System.out.println("nonFirstRepChar : "+nonFirstRepChar);

        // 35. Fibonacci series
        int fibonacciLimit = 10;
        Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[1]+f[0]}).limit(10).map(f->f[0]).forEach(System.out::println);

        // 36. First 10 odd numbers
        int oddLimit = 10;
        IntStream.rangeClosed(1,oddLimit).map(i->i*2+1).forEach(System.out::println);

        // 37. Last element of array
        int[] lastElementArray = {10,20,30,40,50};
        int lastEle = Arrays.stream(lastElementArray).boxed().skip(lastElementArray.length-1).findFirst().get();
        System.out.println("lastEle : "+lastEle);

        // 38. Calculate age
        LocalDate dob = LocalDate.of(2000,5,15);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(dob,today));

        Period period = Period.between(dob,today);
        System.out.println(period.getYears()+" years "+period.getMonths()+" months");


        // 39. Date format
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        System.out.println(formatter.format(dob));


        // 40. String immutability example
        String immutable = "Hello";
         String imm = immutable.concat("World ");
        System.out.println(immutable);
        System.out.println(imm);

        // 41. Move zeros to end
        int[] zeroArray = {1,0,2,0,3,4,0,5};

        int[] move = IntStream.concat(Arrays.stream(zeroArray).filter(i->i!=0),Arrays.stream(zeroArray).filter(i->i==0)).toArray();
        System.out.println(Arrays.toString(move));

        // 42. Sort map by value
        Map<String,Integer> map = new HashMap<>();
        map.put("A",5);
        map.put("B",2);
        map.put("C",8);
        map.put("D",1);

        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);

        // 43. Special function input
        int specialInput1 = 7;
        int specialInput2 = 0;
        int result = Stream.of(specialInput1,specialInput2).mapToInt(Integer::intValue).reduce(18,(a,b)->a-b);
        System.out.println(result);

        // 44. Change String list to Character
        List<String> stringList = Arrays.asList("Java","Stream");
        List<Character> stringListnn = stringList.stream().flatMap(i->i.chars().mapToObj(c->(char)c)).collect(Collectors.toList());
        System.out.println(stringListnn);

        // 45. Group words by length
        List<String> wordList = Arrays.asList("Java","is","fun","Stream","API");
        Map<Integer,List<String>> wordListMap = wordList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(wordListMap);

        String longest = wordList.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longest);

        // 46. Missing number
        int[] missingNumberArray = {1,2,3,5,6};

        int lengh = missingNumberArray.length+1;
        int missingNumber = IntStream.rangeClosed(1,lengh).sum()-Arrays.stream(missingNumberArray).sum();
        System.out.println(missingNumber);


    }
}
