package coding.may;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_14 {
    public static void main(String[] args) {


        // Q1. Find the first repeated character in a string
        String repeatedCharInput = "swiss";
        String frequencyChar = Stream.of(repeatedCharInput.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println("frequencyChar : " + frequencyChar);


        // Q2. Sort a list of decimals in reverse order
        List<Double> decimalList = Arrays.asList(10.5, 3.2, 7.8, 1.1);
        List<Double> doubles = decimalList.stream().sorted(Comparator.reverseOrder()).toList();
        System.out.println(doubles);

        // Q3. Find common elements between two arrays/lists
        List<Integer> commonList1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> commonList2 = Arrays.asList(3, 4, 5, 6);

        List<Integer> commonList = commonList1.stream().filter(commonList2::contains).toList();
        System.out.println(commonList);

        // Q4. Reverse a string word
        String reverseStringInput = "Java";
        String reverseStr = new StringBuffer(reverseStringInput).reverse().toString();
        System.out.println(reverseStr);

        StringBuilder reverse = Stream.of(reverseStringInput.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append);
        System.out.println(reverse);

        // Q5. Find the second largest number in an array
        int[] secondLargestArray = {10, 20, 5, 30, 25};
        Integer secondLargest = Arrays.stream(secondLargestArray)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println("secondLargest : " + secondLargest);

        // Q6. Print first 10 odd numbers
        int oddLimit = 10;
        int[] oddList = IntStream.rangeClosed(0, oddLimit).map(i -> i * 2 + 1).toArray();
        System.out.println(Arrays.toString(oddList));

        // Q7. Move zero elements to end using Java 8 features
        List<Integer> zeroMoveList = Arrays.asList(1, 0, 2, 0, 3, 4, 0, 5);
        List<Integer> moveZEro = Stream.concat(zeroMoveList.stream().filter(i -> i != 0), zeroMoveList.stream().filter(i -> i == 0)).collect(Collectors.toList());
        System.out.println(moveZEro);

        // Q8. Check if two strings are anagrams
        String anagram1 = "listen";
        String anagram2 = "silent";
        anagram1 = Stream.of(anagram1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        anagram2 = Stream.of(anagram2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (anagram1.equals(anagram2)) {
            System.out.println("two strings are anagrams");

        } else {
            System.out.println("two strings are not anagrams");
        }


        // Q9. Find frequency of each character in a string sentence
        String charFrequencyInput = "java stream api practice";
        Map<Character, Long> charFrequency = charFrequencyInput
                .chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charFrequency);

        // Q10. Print duplicate characters in a string
        String duplicateCharInput = "programming";
        Set<String> uniqueStr = new HashSet<>();
        Set<String> duplicateStr = Stream.of(duplicateCharInput.split(""))
                .filter(i -> !uniqueStr.add(i))
                .collect(Collectors.toSet());
        System.out.println(duplicateStr);

        // Q11. Generate Fibonacci series
        int fibonacciLimit = 10;
        List<Integer> fibonacciSeries = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).collect(Collectors.toList());
        System.out.println(fibonacciSeries);

        // Q12. Merge two arrays into a sorted array/list without duplicates
        List<Integer> mergeUnique1 = Arrays.asList(1, 2, 3);
        List<Integer> mergeUnique2 = Arrays.asList(2, 3, 4);
        List<Integer> mergedList = Stream.concat(mergeUnique1.stream(), mergeUnique2.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(mergedList);

        // Q13. Find the most repeated element in an array
        int[] repeatedArray = {1, 2, 2, 3, 3, 3, 4};
        Map.Entry<Integer, Long> mostRep = Arrays.stream(repeatedArray)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get();
        System.out.println(mostRep);

        // Q14. Reverse String sentence and remove extra spaces in between
        String reverseSentenceInput = "  Java   Stream   API  ".trim().replaceAll("\\s+", " ");
        String collectRev = new StringBuilder(reverseSentenceInput).reverse().toString();
        System.out.println(collectRev);

        // Q15. Find strings in a list that start with a number
        List<String> numberStartList = Arrays.asList("1abc", "abc", "2xyz");
        List<String> collectNum = numberStartList.stream().filter(i -> Character.isDigit(i.charAt(0))).collect(Collectors.toList());
        System.out.println(collectNum);

        // Q16. Find sum and average of elements in an integer List/array
        List<Integer> sumAvgList = Arrays.asList(10, 20, 30, 40);
        IntSummaryStatistics intSummaryStatistics = sumAvgList.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println("Sum : " + intSummaryStatistics.getSum());
        System.out.println("Average : " + intSummaryStatistics.getAverage());

        // Q17. Find the first non-repeated character in a string
        String nonRepeatedInput = "stress";
        String firstnonRepeatedInput = Stream.of(nonRepeatedInput.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(i -> i.getValue() == 1)
                .map((i -> i.getKey()))
                .findFirst()
                .get();
        System.out.println(firstnonRepeatedInput);

        // Q18. Print numbers that are multiples of 5 from a list
        List<Integer> multiplesList = Arrays.asList(3, 5, 10, 12, 15, 20);
        List<Integer> mutFive = multiplesList.stream().filter(i -> i % 5 == 0).collect(Collectors.toList());
        System.out.println(mutFive);

        // Q19. Find longest String from list of String
        List<String> longestStringList = Arrays.asList("Java", "StreamAPI", "Code");
        String longestStr = longestStringList.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestStr);
        // Q20. Reverse each word of a string sentence
        String reverseWordsInput = "Java Stream API";

        // Q21. Flatten Nested List example
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        List<Integer> nestedLi = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(nestedLi);

        // Q22. Convert Stream to Array
        List<Integer> streamArrayInput = Arrays.asList(1, 2, 3, 4);
        int[] arrayR = streamArrayInput.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(arrayR));

        // Q23. Remove duplicate elements from a list using streams
        List<Integer> duplicateList = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> uniqueL = duplicateList.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(uniqueL);
        // Q24. Find missing number from list/array
        int[] missingNumberArray = {1, 2, 3, 5};
        int len = missingNumberArray.length + 1;
        int missingNum = IntStream.rangeClosed(1, len).sum() - Arrays.stream(missingNumberArray).sum();
        System.out.println(missingNum);

        // Q25. Check if the string contains vowels or not and list the vowels and their total count
        String vowelInput = "Hello World Java";
        boolean ifVowel = vowelInput.toLowerCase().chars().mapToObj(c -> (char) c).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (ifVowel) {
            System.out.println("Vowel is Present");
            Map<Character, Long> vowelsAll = vowelInput.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(vowelsAll);
            long countoftotalvoewel = vowelsAll.values().stream().mapToLong(Long::longValue).sum();
            System.out.println(countoftotalvoewel);
        } else {
            System.out.println("Vowel is not present");
        }

        // Q26. Find maximum and minimum values in a list
        List<Integer> maxMinList = Arrays.asList(10, 5, 30, 2, 50);
        IntSummaryStatistics intSummaryStatistics1 = maxMinList.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(" min value " + intSummaryStatistics1.getMin());
        System.out.println(" max value " + intSummaryStatistics1.getMax());


        Integer integer1 = maxMinList.stream().min(Comparator.naturalOrder()).get();

        Integer integer = maxMinList.stream().max(Comparator.naturalOrder()).get();
        System.out.println(integer1);
        System.out.println(integer);
        // Q27. Print first 10 even numbers
        int evenLimit = 10;
        List<Integer> EvenNum = IntStream.rangeClosed(1, evenLimit).map(i -> i * 2).boxed().toList();
        System.out.println(EvenNum);

        // Q28. Java Program to Remove Vowels from String
        String removeVowelInput = "Hello World".toLowerCase().replaceAll("[(?aeiou)]", "  ");
        System.out.println(removeVowelInput);

        // Q29. Sort a Map with String key and Integer value by value using Java 8 streams
        Map<String, Integer> sortMap = new HashMap<>();
        sortMap.put("A", 5);
        sortMap.put("B", 2);
        sortMap.put("C", 8);
        sortMap.put("D", 1);
        sortMap.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByKey().reversed()).forEach(System.out::println);

        // Q30. Find frequency of each element in a list of Strings
        List<String> stringFrequencyList = Arrays.asList(
                "apple", "banana", "apple", "orange", "banana"
        );
        Map<String, Long> freqwncy = stringFrequencyList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(freqwncy);
        // Q31. Convert List to Map
        List<String> listToMapInput = Arrays.asList("A", "B", "C");
        Map<String, Object> collect = IntStream.rangeClosed(0, listToMapInput.size() - 1).boxed().collect(Collectors.toMap(listToMapInput::get, i -> i));
        System.out.println(collect);

        // Q32. Find sum of all digits of a number
        int digitSumNumber = 12345;
        Integer collect2 = Stream.of(String.valueOf(digitSumNumber).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(collect2);

        // Q33. Check if the number is Armstrong number
        int armstrongNumber = 153;
        int length = String.valueOf(armstrongNumber).length();
        int sum = Stream.of(String.valueOf(armstrongNumber).split(""))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, length))
                .sum();
        if (armstrongNumber == sum) {
            System.out.println("Number is armString");
        } else {
            System.out.println("Number not armStrong");
        }

        // Q34. How do you check if a list of integers contains only odd numbers in Java
        List<Integer> onlyOddList = Arrays.asList(1, 3, 5, 7, 9);
        boolean allOdd = onlyOddList.stream().allMatch(i -> i % 2 != 0);
        if (allOdd) {
            System.out.println("integers contains only odd numbers");
        } else {
            System.out.println("Odd Even Elements ");
        }

        // Q35. Reverse an integer array/list
        int[] reverseArray = {1, 2, 3, 4, 5};
        int[] rev = IntStream.range(0, reverseArray.length).map(i -> reverseArray[reverseArray.length - 1 - i]).toArray();
        System.out.println(Arrays.toString(rev));

        // Q36. Java Program to Rotate Array Elements Left and Right
        int[] rotateArray = {1, 2, 3, 4, 5};
        int k = 2;

        // Q37. Find sum of first 10 natural numbers
        int naturalLimit = 10;
        int sum1 = IntStream.rangeClosed(1, naturalLimit).sum();
        System.out.println(sum1);

        // Q38. Separate odd and even numbers from a list of integers
        List<Integer> oddEvenList = Arrays.asList(10, 15, 20, 25, 30, 35);
        Map<Boolean, List<Integer>> collect1 = oddEvenList.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even :" + collect1.get(true));
        System.out.println("Odd :" + collect1.get(false));

        // Q39. Java Program to Count Vowels and Consonants in a Sentence
        String vowelConsonantInput = "Hello Java";
        Map<Character, Long> vowels = vowelConsonantInput.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(vowels);
        Map<Character, Long> Consonants = vowelConsonantInput.toLowerCase().chars().mapToObj(c -> (char) c)
                .filter(i -> Character.isLetter(i) && "aeiou".indexOf(i) == -1)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(Consonants);
        // Q40. Change String list to Character
        List<String> stringCharList = Arrays.asList("Java", "Code");
        List<Character> collect3 = stringCharList.stream().flatMap(i -> i.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(collect3);

        // Q41. Check if the number is prime
        int primeNumber = 17;
        boolean isprime = primeNumber > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(primeNumber)).noneMatch(i -> primeNumber % i == 0);
        if (isprime) {
            System.out.println("Number is prime");
        } else {
            System.out.println("Number is not prime ");
        }

        // Q42. Java Program to Calculate the Number of Digits in an Integer
        int digitCountNumber = 123456;
        int length1 = String.valueOf(digitCountNumber).length();
        System.out.println(length1);

        // Q43. Get three maximum and three minimum numbers from a list
        List<Integer> threeMaxMinList = Arrays.asList(10, 40, 20, 5, 60, 1);
        List<Integer> threeMin = threeMaxMinList.stream().sorted().distinct().limit(3).toList();
        List<Integer> threeMax = threeMaxMinList.stream().sorted(Comparator.reverseOrder()).distinct().limit(3).toList();
        System.out.println(threeMin);
        System.out.println(threeMax);

        // Q44. Join strings with prefix [, suffix ], and delimiter ,
        List<String> joinList = Arrays.asList("A", "B", "C");
        String collect4 = joinList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(collect4);
        // Q45. Can you prove that a String object in Java is immutable programmatically
        String immutableString = "Java";
        String b = immutableString.concat(" World");
        System.out.println(immutableString);
        System.out.println(b);

        // Q46. Group a list of words as per their length
        List<String> groupByLengthList = Arrays.asList("Java", "API", "Stream", "Code");
        Map<Integer, List<String>> collect5 = groupByLengthList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(collect5);
        // Q47. Merge two unsorted arrays/list into a single sorted array
        List<Integer> mergeList1 = Arrays.asList(5, 2, 8);
        List<Integer> mergeList2 = Arrays.asList(1, 9, 3);
        List<Integer> integers = Stream.concat(mergeList1.stream(), mergeList2.stream()).sorted().toList();
        System.out.println(integers);
        // Q48. Calculate the age of a person in years
        LocalDate dob = LocalDate.of(1995, 8, 15);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(dob, today));

        // Q49. Check if a string is a palindrome
        String palindromeInput = "madam";
        boolean b1 = IntStream.rangeClosed(1, palindromeInput.length() / 2)
                .allMatch(i -> palindromeInput.charAt(i) == palindromeInput.charAt(palindromeInput.length() - i - 1));
        if (b1) {
            System.out.println("is Palindrome");
        } else {
            System.out.println("not palindrome");
        }

        // Q50. Get the last element of an array/list
        List<Integer> lastElementList = Arrays.asList(10, 20, 30, 40);
        Integer lastInt = lastElementList.stream().skip(lastElementList.size() - 1).findFirst().get();
        System.out.println(lastInt);

        // Q51. Sort a list of strings by increasing length
        List<String> sortLengthList = Arrays.asList("Java", "Stream", "API", "Code");
        List<String> collect6 = sortLengthList.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        System.out.println(collect6);

        // Q52. Java Program to Capitalize First Letter of Each Word in a String
        String capitalizeInput = "java stream api";
        String collect7 = Stream.of(capitalizeInput.split(" ")).map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
        System.out.println(collect7);

        // Q53. Extract duplicate elements from an array/list
        List<Integer> extractDuplicateList = Arrays.asList(1, 2, 2, 3, 3, 4);
        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateInt = extractDuplicateList.stream().filter(i -> !uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateInt);
        // Q54. How can you find the factorial of an integer in Java
        int factorialNumber = 5;
        int reduce = IntStream.rangeClosed(1, factorialNumber).reduce(1, (a, bb) -> a * bb);
        System.out.println(reduce);

        // Q55. To find uppercase, lowercase, digits and special characters in the given String
        String charTypeInput = "Java123@#";
        Map<String, Long> collect8 = charTypeInput.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(ch ->
                {
                    if (Character.isUpperCase(ch)) return "UpperCase ";
                    else if (Character.isLowerCase(ch)) return "LowerCase";
                    else if (Character.isDigit(ch)) return "Digits ";
                    else return "Special Character";
                }, Collectors.counting()));
        System.out.println(collect8);

        // Q56. How do you print a date in specific format in Java
        DateTimeFormatter form = DateTimeFormatter.ofPattern("YYYY-MMMM-dd");
        System.out.println(dob.format(form));

    }
}
