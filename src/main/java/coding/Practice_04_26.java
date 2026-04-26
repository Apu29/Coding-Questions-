package coding;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practice_04_26 {


    public static void main(String[] args) {

        // Q1. Move all zeros to end of array
        int[] zeroArray = {0, 1, 0, 3, 12};
        int[] toArray = IntStream.concat(Arrays.stream(zeroArray).filter(i -> i != 0), Arrays.stream(zeroArray).filter(i -> i == 0)).toArray();
        System.out.println(Arrays.toString(toArray));

        // Q2. Find first non-repeating character in string
        String firstUniqueChar = "stress";
        String first_non_repeating_char = Stream.of(firstUniqueChar.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(i -> i.getValue() == 1).map(i -> i.getKey()).findFirst().get();
        System.out.println("first_non_repeating_char : " + first_non_repeating_char);

        // Q3. Reverse each word in a sentence
        String reverseWords = "Java Stream API";
        String toString = new StringBuffer(reverseWords).reverse().toString();
        System.out.println(toString);

        // Q4. Check if two strings are anagrams
        String str1 = "Listen";
        String str2 = "Silent";
        str1 = Stream.of(str1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        str2 = Stream.of(str2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (str1.equals(str2)) {
            System.out.println("two strings are anagram");
        } else {
            System.out.println("two string ae not anagram");
        }

        // Q5. Find duplicate elements in array
        int[] duplicateArray = {1, 2, 3, 2, 4, 5, 1};
        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateInt = Arrays.stream(duplicateArray).boxed().filter(i -> !uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println("duplicateInt : " + duplicateInt);

        // Q6. Find frequency of characters in string
        String freqString = "java interview preparation";
        Map<Character, Long> characterLongMap = freqString.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(characterLongMap);

        // Q7. Find second largest number in array
        int[] secondLargest = {10, 20, 4, 45, 99};
        Integer secondLargestInt = Arrays.stream(secondLargest).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargestInt);

        // Q8. Check if string is palindrome
        String palindrome = "madam";
        boolean isPalindrome = IntStream.rangeClosed(1, palindrome.length() / 2)
                .noneMatch(i -> palindrome.charAt(i) != palindrome.charAt(palindrome.length() - i - 1));
        System.out.println(isPalindrome);

        // Q9. Merge two sorted arrays
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};
        int[] mergedArray = IntStream.concat(Arrays.stream(arr1), Arrays.stream(arr2)).sorted().distinct().toArray();
        System.out.println(Arrays.toString(mergedArray));

        // Q10. Find missing number (1 to N)
        int[] missingNumber = {1, 2, 3, 5};
        int len = missingNumber.length + 1;
        int missNum = IntStream.rangeClosed(1, len).sum() - Arrays.stream(missingNumber).sum();
        System.out.println(missNum);


        // Q11. Find longest substring without repeating characters
        String longestSubstring = "abcabcbb";

        // Q12. Count vowels and consonants
        String vowelConsonant = "Hello Java";
        List<Character> vowelList = vowelConsonant.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.toList());
        List<Character> constantList = vowelConsonant.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) == -1).collect(Collectors.toList());
        System.out.println(vowelList);
        System.out.println(constantList);

        // Q13. Find common elements between two lists
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6);
        List<Integer> collectList = list1.stream().filter(list2::contains).collect(Collectors.toList());
        System.out.println(collectList);

        // Q14. Rotate array by K positions
        int[] rotateArray = {1, 2, 3, 4, 5};
        int k = 2;

        // Q15. Find most frequent element in array
        int[] frequentArray = {1, 2, 2, 3, 3, 3, 4};
        Map<Integer, Long> collectEle = Arrays.stream(frequentArray).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map.Entry<Integer, Long> mostFreqELe = collectEle.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println(mostFreqELe);

        // Q16. Reverse a string
        String reverseString = "Java";
        String reverseStr = Stream.of(reverseString.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append).toString();
        System.out.println(reverseStr);

        // Q17. Check if list contains only odd numbers
        List<Integer> onlyOdd = Arrays.asList(1, 3, 5, 7);
        boolean isOddPresent = onlyOdd.stream().allMatch(i -> i % 2 != 0);
        System.out.println(isOddPresent);

        // Q18. Sort list using Java Streams
        List<Integer> sortList = Arrays.asList(5, 3, 8, 1, 2);
        List<Integer> sortedList = sortList.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(sortedList);
        // Q19. Group words by length
        List<String> words = Arrays.asList("Java", "API", "Stream", "Code");
        Map<Integer, List<String>> wordsByLen = words.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(wordsByLen);
        // Q20. Find factorial of number
        int factorial = 5;
        int factorialResult = IntStream.rangeClosed(1, factorial).reduce(1, (a, b) -> a * b);
        System.out.println(factorialResult);

        // Q21. Find sum of digits
        int digitSum = 12345;
        Integer smOfDig = Stream.of(String.valueOf(digitSum).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(smOfDig);

        // Q22. Print Fibonacci series
        int fibLimit = 10;
        List<Integer> fibonacciSeries = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10)
                .map(i -> i[0]).collect(Collectors.toList());
        System.out.println(fibonacciSeries);
        // Q23. Find duplicate characters in string
        String duplicateChars = "programming";
        Set<String> uniqueStr = new HashSet<>();
        Set<String> duplicateStr = Stream.of(duplicateChars.split("")).filter(i -> !uniqueStr.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateStr);

        // Q24. Find first repeated character
        String firstRepeat = "swiss";
        String firstRepataedChhar = Stream.of(firstRepeat.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(i -> i.getValue() > 1).map(i -> i.getKey()).findFirst().get();
        System.out.println(firstRepataedChhar);

        // Q25. Find first non-repeated character
        String firstNonRepeat = "success";
        String firstNonRepataedChhar = Stream.of(firstNonRepeat.split("")).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream().filter(i -> i.getValue() == 1).map(i -> i.getKey()).findFirst().get();
        System.out.println(firstNonRepataedChhar);

        // Q26. Find max and min in list
        List<Integer> maxMin = Arrays.asList(10, 20, 5, 30);
        Integer minimun = maxMin.stream().min(Comparator.naturalOrder()).get();
        System.out.println(minimun);
        Integer maximum = maxMin.stream().max(Comparator.naturalOrder()).get();
        System.out.println(maximum);

        // Q27. Flatten nested list
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4)
        );
        List<Integer> oneList = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(oneList);

        // Q28. Convert List to Map
        List<String> listToMap = Arrays.asList("A", "B", "C");
        Map<String, Integer> collectMap = IntStream.range(0, listToMap.size()).boxed().collect(Collectors.toMap(listToMap::get, i -> i));
        System.out.println(collectMap);

        // Q29. Convert Stream to Array
        List<Integer> streamList = Arrays.asList(1, 2, 3, 4);
        Object[] toArray1 = streamList.stream().toArray();
        System.out.println(Arrays.toString(toArray1));
        // Q30. Remove duplicates using Streams
        List<Integer> removeDuplicates = Arrays.asList(1, 2, 2, 3, 4);
        List<Integer> integerList = removeDuplicates.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(integerList);
        // Q31. Find strings starting with digit
        List<String> startWithDigit = Arrays.asList("1abc", "abc", "2xyz");
        List<String> digitString = startWithDigit.stream().filter(i -> Character.isDigit(i.charAt(0))).collect(Collectors.toList());
        System.out.println(digitString);
        // Q32. Reverse integer array
        int[] reverseArray = {1, 2, 3, 4, 5};
        int[] revAr = IntStream.range(0, reverseArray.length).map(i -> reverseArray[reverseArray.length - 1 - i]).toArray();
        System.out.println(Arrays.toString(revAr));

        // Q33. Check if number is prime
        int primeNumber = 17;
        boolean isPrime = primeNumber > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(primeNumber)).noneMatch(i -> primeNumber % i == 0);

        // Q34. Check Armstrong number
        int armstrong = 153;
        int length = String.valueOf(armstrong).length();
        int sum = Stream.of(String.valueOf(armstrong))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, length))
                .sum();
        if (length == sum) {
            System.out.println("Armstrong");
        } else {
            System.out.println("not Amstrong");
        }

        // Q35. Find sum and average of list
        List<Integer> sumAvg = Arrays.asList(10, 20, 30, 40);
        int sum1 = sumAvg.stream().mapToInt(Integer::intValue).sum();
        double average = sumAvg.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println(sum1);
        System.out.println(average);
        // Q36. Join strings with delimiter
        List<String> joinList = Arrays.asList("A", "B", "C");
        String joined = joinList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joined);

        // Q37. Sort map by value
        Map<String, Integer> map = new HashMap<>();
        map.put("A", 5);
        map.put("B", 2);
        map.put("C", 8);
        map.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);
        // Q38. Find longest string in list
        List<String> longestString = Arrays.asList("Java", "StreamAPI", "Code");
        String longest = longestString.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longest);

        // Q39. Count digits in number
        int digitCount = 123456;
        int count = String.valueOf(digitCount).length();
        System.out.println(count);

        // Q40. Capitalize first letter of each word
        String capitalize = "java stream api";
        String captilizeCollect = Stream.of(capitalize.split(" ")).map(i -> i.substring(0, 1).toUpperCase() + i.substring(1).toLowerCase()).collect(Collectors.joining(" "));
        System.out.println(captilizeCollect);
        // Q41. Remove vowels from string
        String removeVowels = "Hello World".toLowerCase().replaceAll("[(aeiou]", "");
        System.out.println(removeVowels);

        // Q42. Check if string contains vowels
        String vowelCheck = "Interview";
        boolean vowelsPre = vowelCheck.toLowerCase().chars().mapToObj(c -> (char) c).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (vowelsPre) {
            System.out.println("vowelsPre");
        } else {
            System.out.println("Vowels not present");
        }
        // Q43. Extract duplicate elements from list
        List<Integer> duplicateList = Arrays.asList(1, 2, 2, 3, 3, 4);
        Set<Integer> uniqueInte = new HashSet<>();
        Set<Integer> duplicateInteger = duplicateList.stream().filter(i -> !uniqueInte.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateInteger);

        // Q44. Print multiples of 5
        List<Integer> multiples = Arrays.asList(3, 5, 10, 12, 15);
        List<Integer> multipleOf5 = multiples.stream().filter(i -> i % 5 == 0).collect(Collectors.toList());
        System.out.println(multipleOf5);
        // Q45. Get last element of list
        List<Integer> lastElement = Arrays.asList(10, 20, 30, 40);
        Integer lastEle = lastElement.stream().skip(lastElement.size() - 1).findFirst().get();
        System.out.println(lastEle);
        // Q46. Calculate age from DOB
        LocalDate dob = LocalDate.of(1995, 8, 15);
        LocalDate today = LocalDate.now();
        Period period = Period.between(dob, today);
        System.out.println(ChronoUnit.YEARS.between(dob, today));
        System.out.println(period.getYears() + "years" + period.getMonths() + "months");
        DateTimeFormatter fopr = DateTimeFormatter.ofPattern("MMMM-YYYY-dd");
        System.out.println(dob.format(fopr));
        // Q47. Format date
        String date = "2024-01-01";

        // Q48. Prove String immutability
        String immutable = "Java";
        String newImu = immutable.concat(" World");
        System.out.println(immutable.hashCode());
        System.out.println(newImu.hashCode());
        System.out.println(newImu);
        System.out.println(immutable);

        // Q49. Separate odd and even numbers
        List<Integer> oddEven = Arrays.asList(1, 2, 3, 4, 5, 6);
        Map<Boolean, List<Integer>> booleanListMap = oddEven.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(booleanListMap.get(true));
        System.out.println(booleanListMap.get(false));
        // Q50. Find three max and three min numbers
        List<Integer> threeMaxMin = Arrays.asList(10, 40, 20, 5, 60, 1);
        threeMaxMin.stream().sorted().limit(3).forEach(System.out::println);
        threeMaxMin.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);
    }
}
