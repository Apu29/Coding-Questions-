package coding;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_04_09 {


    public static void main(String[] args) {

        // 1. Find common elements between two arrays/list
        List<Integer> commonList1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> commonList2 = Arrays.asList(3, 4, 5, 6);
        List<Integer> commonEle = commonList1.stream().filter(commonList2::contains).collect(Collectors.toList());
        System.out.println(commonEle);

        // 2. Java Program to Remove Vowels from String
        String removeVowelInput = "Hello World".toLowerCase().replaceAll("[aeiou]", " ");
        System.out.println(removeVowelInput);

        // 3. Find the second largest number in an array
        int[] secondLargestArray = {10, 20, 5, 30, 25};
        Integer secondLargestNumber = Arrays.stream(secondLargestArray).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargestNumber);

        // 4. Print first 10 odd numbers
        int oddLimit = 10;
        IntStream.range(0, oddLimit).map(i -> i * 2 + 1).forEach(System.out::println);


        // 5. Group a list of words as per their length
        List<String> groupByLengthList = Arrays.asList("Java", "API", "Stream", "Code");
        Map<Integer, List<String>> group = groupByLengthList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(group);

        // 6. Find frequency of each character in a string sentence
        String charFrequencyInput = "java stream api practice";
        Map<Character, Long> characterMap = charFrequencyInput.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(characterMap);

        // 7. Reverse an integer array/list
        int[] reverseArray = {1, 2, 3, 4, 5};
        int[] reverseArrayy = IntStream.range(0, reverseArray.length).map(i -> reverseArray[reverseArray.length - 1 - i]).toArray();
        System.out.println(Arrays.toString(reverseArrayy));

        List<Integer> reverseArray1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> reverseArray1y = IntStream.range(0, reverseArray1.size()).mapToObj(i -> reverseArray1.get(reverseArray1.size() - 1 - i))
                .collect(Collectors.toList());
        System.out.println(reverseArray1y);

        // 8. Find strings in a list that start with a number
        List<String> numberStartList = Arrays.asList("1abc", "abc", "2xyz");
        numberStartList.stream().filter(i -> Character.isDigit(i.charAt(0))).forEach(System.out::println);

        // 9. Flatten Nested List example
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        List<Integer> listNumber = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(listNumber);

        // 10. Separate odd and even numbers
        List<Integer> oddEvenList = Arrays.asList(10, 15, 20, 25, 30, 35);
        Map<Boolean, List<Integer>> oddEvenListMap = oddEvenList.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("EvenNumber :" + oddEvenListMap.get(true));
        System.out.println("Odd Number : " + oddEvenListMap.get(false));

        // 11. Check if the string contains vowels
        String vowelInput = "Hello World Java";
        boolean isVowelPre = vowelInput.toLowerCase().chars().mapToObj(c -> (char) c).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (isVowelPre) {
            System.out.println("Vowel is Present");
            Map<Character, Long> isVowelPreMap = vowelInput.toLowerCase().chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(isVowelPreMap);
            long count = isVowelPreMap.values().stream().mapToLong(Long::longValue).sum();
            System.out.println(count);
        } else {
            System.out.println("Vowel is not present ");
        }

        // 12. Move zero elements to end
        List<Integer> zeroMoveList = Arrays.asList(1, 0, 2, 0, 3, 4, 0, 5);
        List<Integer> zeroMoveList1 = Stream.concat(zeroMoveList.stream().filter(i -> i != 0), zeroMoveList.stream().filter(i -> i == 0)).collect(Collectors.toList());
        System.out.println(zeroMoveList1);

        // 13. Find longest String from list
        List<String> longestStringList = Arrays.asList("Java", "StreamAPI", "Code");
        String longestStringList1 = longestStringList.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestStringList1);
        System.out.println("Length " + longestStringList1.length());

        // 14. Merge two arrays without duplicates
        List<Integer> mergeUnique1 = Arrays.asList(1, 2, 3);
        List<Integer> mergeUnique2 = Arrays.asList(2, 3, 4);
        List<Integer> newList = Stream.concat(mergeUnique1.stream(), mergeUnique2.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(newList);

        // 15. Java Program to Capitalize First Letter
        String capitalizeInput = "java stream api";
        String capitalizeInput1 = Stream.of(capitalizeInput.split(" "))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
        System.out.println(capitalizeInput1);

        // 16. Check if two strings are anagrams
        String anagram1 = "Listen";
        String anagram2 = "Silent";
        anagram1 = Stream.of(anagram1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        anagram2 = Stream.of(anagram2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (anagram1.equals(anagram2)) {
            System.out.println("Words are anagram");
        } else {
            System.out.println("Words are not anagram");
        }
        // 17. Print first 10 even numbers
        int evenLimit = 10;
        IntStream.rangeClosed(1, evenLimit).map(i -> i * 2).forEach(System.out::println);

        // 18. Find maximum and minimum values
        List<Integer> maxMinList = Arrays.asList(10, 5, 30, 2, 50);

        int maxN = maxMinList.stream().max(Comparator.naturalOrder()).get();
        int minN = maxMinList.stream().min(Comparator.naturalOrder()).get();
        System.out.println(maxN);
        System.out.println(minN);

        // 19. Reverse each word of a string sentence
        String reverseWordsInput = "Java Stream API";
        String reverseWordsInput1 = Stream.of(reverseWordsInput.split(" "))
                .map(i -> new StringBuffer(i).reverse())
                .collect(Collectors.joining(" "));
        System.out.println(reverseWordsInput1);

        // 20. Convert List to Map
        List<String> listToMapInput = Arrays.asList("A", "B", "C");
        Map<String, Integer> listToMapInput1 = IntStream.range(0, listToMapInput.size()).boxed().collect(Collectors.toMap(listToMapInput::get, i -> i));
        System.out.println(listToMapInput1);
        // 21. Find missing number from list/array
        int[] missingNumberArray = {1, 2, 3, 5};
        int missingNum1 = IntStream.rangeClosed(1, missingNumberArray.length + 1).sum() - Arrays.stream(missingNumberArray).sum();
        System.out.println(missingNum1);

        // 22. Remove duplicate elements
        List<Integer> duplicateList = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> duplicateList1 = duplicateList.stream().sorted().distinct().collect(Collectors.toList());
        System.out.println(duplicateList1);

        // 23. Check palindrome string
        String palindromeInput = "madam";
        boolean isPalindrome = IntStream.rangeClosed(1, palindromeInput.length() / 2)
                .noneMatch(i -> palindromeInput.charAt(i) != palindromeInput.charAt(palindromeInput.length() - i - 1));
        if (isPalindrome) {
            System.out.println("palindrome");
        } else {
            System.out.println("Not palindrome");
        }

        // 24. Generate Fibonacci series
        int fibonacciLimit = 10;
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).forEach(System.out::println);

        // 25. Find sum of digits
        int digitSumNumber = 12345;
        int digitSumNumber1 = Stream.of(String.valueOf(digitSumNumber).split(""))
                .collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(digitSumNumber1);

        // 26. Convert Stream to Array
        List<Integer> streamArrayInput = Arrays.asList(1, 2, 3, 4);
        int[] streamArrayInput1 = streamArrayInput.stream().mapToInt(Integer::intValue).toArray();
        System.out.println(Arrays.toString(streamArrayInput1));

        // 27. Find first repeated character
        String repeatedCharInput = "swiss bliss".replaceAll("\\s+", "");
        Character repeatedCharInputMap = repeatedCharInput.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1).map(i -> i.getKey())
                .findFirst().get();
        System.out.println(repeatedCharInputMap);

        // 28. Sort decimals in reverse order
        List<Double> decimalList = Arrays.asList(10.5, 3.2, 7.8, 1.1);
        List<Double> decimalListRev = decimalList.stream().sorted(Comparator.reverseOrder()).distinct().collect(Collectors.toList());
        System.out.println(decimalListRev);

        // 29. Java Program to Count digits in number
        int digitCountNumber = 123456;
        int digitCountNumber1 = String.valueOf(digitCountNumber).length();
        System.out.println(digitCountNumber1);
        // 30. Sort map by value
        Map<String, Integer> sortMap = new HashMap<>();
        sortMap.put("A", 5);
        sortMap.put("B", 2);
        sortMap.put("C", 8);
        sortMap.put("D", 1);
        sortMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);
        sortMap.entrySet().stream().sorted(Map.Entry.<String, Integer>comparingByValue().reversed()).forEach(System.out::println);


        // 31. Change String list to Character
        List<String> stringCharList = Arrays.asList("Java", "Code");
        List<Character> stringCharList1 = stringCharList.stream().flatMap(i -> i.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(stringCharList1);

        // 32. Find the most repeated element
        int[] repeatedArray = {1, 2, 2, 3, 3, 3, 4};
        Map.Entry<Integer, Long> integerLongEntry = Arrays.stream(repeatedArray)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .stream().findFirst().get();
        System.out.println(integerLongEntry);

        // 33. Reverse string word
        String reverseStringInput = "Java";
        String reverseStringInput1 = new StringBuffer(reverseStringInput).reverse().toString();
        System.out.println(reverseStringInput1);
        String reverseStringInput11 = Stream.of(reverseStringInput.split(""))
                .collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append).toString();
        System.out.println(reverseStringInput11);

        // 34. Calculate age of a person
        LocalDate dob = LocalDate.of(1995, 8, 15);
        LocalDate today = LocalDate.now();
        Period period = Period.between(dob, today);
        System.out.println(ChronoUnit.YEARS.between(dob, today));
        System.out.println(period);
        System.out.println(period.getYears() + " " + period.getMonths() + " " + period.getDays());

        // 35. Merge two unsorted arrays/list
        List<Integer> mergeList1 = Arrays.asList(5, 2, 8);
        List<Integer> mergeList2 = Arrays.asList(1, 9, 3);
        List<Integer> collect = Stream.concat(mergeList1.stream(), mergeList2.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(collect);

        // 36. Check prime number
        int primeNumber = 17;
        boolean isPrime = primeNumber > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(primeNumber)).noneMatch(j -> primeNumber % j == 0);
        if (isPrime) {
            System.out.println("Prime Number");
        } else {
            System.out.println("Not Prime Number");
        }

        // 37. Join strings with prefix/suffix
        List<String> joinList = Arrays.asList("A", "B", "C");
        String joinList1 = joinList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinList1);
        // 38. Reverse sentence and remove extra spaces
        String reverseSentenceInput = "  Java   Stream   API  ".trim().replaceAll("\\s+", " ");
        String reverseSentenceInput1 = new StringBuffer(reverseSentenceInput).reverse().toString();
        System.out.println(reverseSentenceInput1);

        // 39. Factorial of integer
        int factorialNumber = 5;

        int factorialNumber1 = IntStream.rangeClosed(1, factorialNumber).reduce(1, (a, b) -> a * b);

        System.out.println(factorialNumber1);

        // 40. Check Armstrong number
        int armstrongNumber = 153;
        int len = String.valueOf(armstrongNumber).length();
        int isArmstrong = Stream.of(String.valueOf(armstrongNumber).split(""))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, len))
                .sum();
        if (armstrongNumber == isArmstrong) {
            System.out.println("is armStrong");
        } else {
            System.out.println("Not armSTrong");
        }

        // 41. Find first non-repeated character
        String nonRepeatedInput = "stress";

        // 42. Get last element of list
        List<Integer> lastElementList = Arrays.asList(10, 20, 30, 40);
        int lastElementList1 = lastElementList.stream().skip(lastElementList.size() - 1).findFirst().get();
        System.out.println(lastElementList1);
        // 43. Rotate array left/right
        int[] rotateArray = {1, 2, 3, 4, 5};
        int k = 2;
        int lengthgg = rotateArray.length;
        int[] rotate = IntStream.range(0,lengthgg)
                .map(i->rotateArray[(i+lengthgg-k)%lengthgg])
                .toArray();
        System.out.println();

        // 44. Frequency of each element in String list
        // 44. Frequency of each element in String list
        List<String> stringFrequencyList = Arrays.asList("apple", "banana", "apple", "orange", "banana");
        Map<String, Long> stringFrequencyListMap = stringFrequencyList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(stringFrequencyListMap);
        // 45. Sort strings by increasing length
        List<String> sortLengthList = Arrays.asList("Java", "Stream", "API", "Code");
        sortLengthList.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);
        // 46. Count uppercase, lowercase, digits, special chars
        String charTypeInput = "Java123@#";
        Map<String, List<Character>> charTypeInputMap = charTypeInput.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(ch ->
                        {
                            if (Character.isDigit(ch)) return "Digits";
                            else if (Character.isLetter(ch)) return "Letters";
                            else return "Special Character";
                        }
                ));
        System.out.println(charTypeInputMap);
        // 47. Sum and average of integer list
        List<Integer> sumAvgList = Arrays.asList(10, 20, 30, 40);
        int sum = sumAvgList.stream().mapToInt(Integer::intValue).sum();
        double average = sumAvgList.stream().mapToDouble(Integer::doubleValue).average().orElse(0);
        System.out.println(average);
        // 48. Prove String immutability
        String immutableString = "Java";
        String newimmutableString = immutableString.concat(" World");
        System.out.println(immutableString);
        System.out.println(newimmutableString);

        // 49. Check only odd numbers
        List<Integer> onlyOddList = Arrays.asList(1, 3, 5, 7, 9);
        boolean ifAllOdd = onlyOddList.stream().anyMatch(i -> i % 2 != 0);
        if (ifAllOdd) {
            System.out.println("All odd Number ");
        } else {
            System.out.println("Not all Odd Number ");
        }

        // 50. Find duplicate characters
        String duplicateCharInput = "programming";
        Set<String> uniqueString = new HashSet<>();
        Set<String> duplicateString = Stream.of(duplicateCharInput.split("")).filter(i -> !uniqueString.add(i))
                .collect(Collectors.toSet());
        System.out.println(duplicateString);
    }
}

