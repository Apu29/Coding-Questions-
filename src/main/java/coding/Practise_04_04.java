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

public class Practise_04_04 {
    public static void main(String[] args) {


        // Fibonacci series
        int fibLimit = 15;
        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).forEach(System.out::println);

        // Sort decimals in reverse order
        java.util.List<Double> decimalList = java.util.List.of(8.9, 2.3, 5.6, 1.1);
        decimalList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
        // Reverse each word of a sentence
        String sentence1 = "Java Stream Practice";
        String revSentence1 = Stream.of(sentence1.split(" ")).map(word -> new StringBuffer(word).reverse()).collect(Collectors.joining(" "));
        System.out.println(revSentence1);

        // Find common elements
        int[] common1 = {2, 4, 6, 8};
        int[] common2 = {1, 2, 3, 4};
        int[] commonEle = Arrays.stream(common1).filter(i -> Arrays.stream(common2).anyMatch(j -> i == j)).toArray();
        System.out.println(Arrays.toString(commonEle));

        // Uppercase, lowercase, digits, special chars
        String mixed = "Java8@Stream#2026";
        Map<String, List<Character>> mixedMap = mixed.chars().mapToObj(i -> (char) i).collect(Collectors.groupingBy(ch ->
                {
                    if (Character.isDigit(ch)) return "Number";
                    else if (Character.isLetter(ch)) return "Character";
                    else return "Special Character";
                }
        ));
        System.out.println(mixedMap);

        // Move zeroes to end
        int[] zeroArr = {0, 5, 0, 3, 9, 0, 1};
        int[] xeroAr = IntStream.concat(Arrays.stream(zeroArr).filter(i -> i != 0), Arrays.stream(zeroArr).filter(i -> i == 0)).toArray();
        System.out.println(Arrays.toString(xeroAr));

        // Check palindrome
        String palindrome = "level";
        boolean isPalindrome = IntStream.rangeClosed(1, palindrome.length() / 2).allMatch(i -> palindrome.charAt(i) == palindrome.charAt(palindrome.length() - i - 1));
        if (isPalindrome) {
            System.out.println("palimdro,e");
        } else {
            System.out.println("not palindrome");
        }

        // Missing number
        int[] missingArr = {21, 22, 23, 25, 26};
        int lengthh = missingArr[missingArr.length - 1];
        int missing = IntStream.rangeClosed(missingArr[0], lengthh).sum() - Arrays.stream(missingArr).sum();
        System.out.println(missing);

        // Capitalize first letter
        String title = "java stream api interview questions";
        String titleN = Stream.of(title.split(" "))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                .collect(Collectors.joining(" "));
        System.out.println(titleN);


        // First 10 even numbers
        int evenLimit = 10;
        IntStream.rangeClosed(1, evenLimit).map(i -> i * 2).forEach(System.out::println);

        // Frequency of characters
        String freqString = "programming";
        Map<Character, Long> charFreq = freqString.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(charFreq);

        // Flatten nested list
        java.util.List<java.util.List<Integer>> nested = java.util.List.of(
                java.util.List.of(1, 2),
                java.util.List.of(3, 4),
                java.util.List.of(5, 6)
        );
        List<Integer> nestedN = nested.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(nestedN);

        // Second largest number
        int[] secondLargest = {100, 400, 200, 900, 700};
        int secondLargestN = Arrays.stream(secondLargest).boxed().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargestN);

        // Only odd numbers check
        java.util.List<Integer> oddCheck = java.util.List.of(11, 13, 15, 17);
        boolean isAllOdd = oddCheck.stream().allMatch(i -> i % 2 != 0);
        System.out.println(isAllOdd + " -> all ELements are odd");

        // Reverse string
        String word = "Streams";
        String rWord = new StringBuffer(word).reverse().toString();
        System.out.println(rWord);

        // Anagram strings
        String ana1 = "listen";
        String ana2 = "silent";
        ana1 = Stream.of(ana1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        ana2 = Stream.of(ana2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (ana1.equals(ana2)) {
            System.out.println("String is anagram");
        } else {
            System.out.println("String is not anagram ");
        }

        // Group words by length
        java.util.List<String> wordsByLength = java.util.List.of("cat", "elephant", "dog", "tiger");
        Map<Integer, List<String>> wordsByLengthMap = wordsByLength.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(wordsByLengthMap);

        // Prime number
        int prime = 37;
        boolean isPrime = prime > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(prime)).noneMatch(i -> prime % i == 0);
        if (isPrime) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }

        // Armstrong number
        int armstrong = 9474;
        int len = String.valueOf(armstrong).length();
        int sum = Stream.of(String.valueOf(armstrong).split(" "))
                .mapToInt(Integer::parseInt)
                .map(i -> (int) Math.pow(i, len))
                .sum();
        if (armstrong == sum) {
            System.out.println("Armstrong");
        } else {
            System.out.println("Not armstrong");
        }


        // Count vowels and consonants
        String vcSentence = "Functional Java".toLowerCase().replaceAll("s//+", "");
        Map<Character, Long> vcSentenceMAp = vcSentence.chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(vcSentenceMAp);

        Map<Character, Long> constsnts = vcSentence.chars().mapToObj(c -> (char) c).filter(i -> Character.isLetter(i) && "aeiou".indexOf(i) == -1)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(constsnts);

        // Sort strings by length
        java.util.List<String> fruits = java.util.List.of("apple", "kiwi", "banana", "fig");
        fruits.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);
        // Merge arrays without duplicates
        int[] merge1 = {1, 2, 3, 4};
        int[] merge2 = {3, 4, 5, 6};

        // Duplicate elements from list
        java.util.List<Integer> dupList = java.util.List.of(5, 7, 5, 8, 9, 7, 10);
        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateInt = dupList.stream().filter(i -> !uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateInt);

        // Reverse sentence and trim spaces
        String messySentence = "   Learn   Streams   Fast   ".trim().replaceAll("\\s+", " ");
        String reverseMSentence = new StringBuffer(messySentence).reverse().toString();
        System.out.println(reverseMSentence);

        // Last element from list
        java.util.List<Integer> lastList = java.util.List.of(10, 20, 30, 40);
        int lastEle = lastList.stream().skip(lastList.size() - 1).findFirst().get();
        System.out.println(lastEle);

        // Strings starting with number
        java.util.List<String> startsWithNum = java.util.List.of("9java", "code", "1stream");
        startsWithNum.stream().filter(i -> Character.isDigit(i.charAt(0))).forEach(System.out::println);

        // Sum and average
        java.util.List<Integer> avgList = java.util.List.of(12, 14, 16, 18, 20);
        int sumOf = avgList.stream().mapToInt(Integer::intValue).sum();
        double averageOf = avgList.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println(sumOf);
        System.out.println(averageOf);

        // Factorial
        int fact = 6;
        int factorial = IntStream.rangeClosed(1, fact).reduce(1, (a, b) -> a * b);
        System.out.println(factorial);

        // Rotate array
        int[] rotateArr = {9, 8, 7, 6, 5};
        int k = 2;

        // Join strings with prefix/suffix
        java.util.List<String> joinList = java.util.List.of("A", "B", "C");
        String joinListL = joinList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinListL);
        // Remove vowels
        String removeVowel = "OpenAI Java".toLowerCase().replaceAll("[(aeiou)]", " ");
        System.out.println(removeVowel);

        // Most repeated element
        int[] repeated = {4, 4, 2, 2, 2, 9};
        Arrays.stream(repeated)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get();


        // Change String list to Character
        java.util.List<String> charList = java.util.List.of("abc", "de");
        List<Character> charList1 = charList.stream().flatMap(i -> i.chars().mapToObj(c -> (char) c)).collect(Collectors.toList());
        System.out.println(charList1);

        // Multiples of 5
        java.util.List<Integer> multFive = java.util.List.of(5, 12, 15, 18, 20, 25);
        multFive.stream().filter(i -> i % 5 == 0).forEach(System.out::println);

        // Reverse integer array
        int[] reverseArray = {11, 22, 33, 44, 55};
        int[] reverseArray1 = IntStream.range(0, reverseArray.length)
                .map(i -> reverseArray[reverseArray.length - 1 - i])
                .toArray();
        System.out.println(Arrays.toString(reverseArray1));

        // Count digits in integer
        int digitNum = 908172;
        int digitLen = String.valueOf(digitNum).length();
        System.out.println(digitLen);

        // Max and min values
        java.util.List<Integer> minMax = java.util.List.of(99, 12, 45, 67, 5);
        minMax.stream().sorted().limit(3).forEach(System.out::println);
        minMax.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

        // Convert list to map
        java.util.List<String> mapList = java.util.List.of("Java", "Python", "Go");
        Map<String, Integer> collect = IntStream.range(0, mapList.size()).boxed().collect(Collectors.toMap(mapList::get, i -> i));
        System.out.println(collect);

        // Frequency of string elements
        java.util.List<String> colorList = java.util.List.of("red", "blue", "red", "green", "blue");
        Map<String, Long> colorListMap = colorList.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(colorListMap);

        // Separate odd and even
        java.util.List<Integer> oddEven = java.util.List.of(14, 15, 16, 17, 18, 19);
        Map<Boolean, List<Integer>> oddEvenMap = oddEven.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        oddEvenMap.get(true).forEach(System.out::println);
        oddEvenMap.get(false).forEach(System.out::println);

        // Sort map by value
        java.util.Map<String, Integer> scoreMap = java.util.Map.of("Ram", 90, "Sam", 75, "John", 85);
        scoreMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Comparator.reverseOrder())).forEach(System.out::println);

        // Longest string
        java.util.List<String> techList = java.util.List.of("Java", "SpringBoot", "Microservices", "API");
        String LongestStr = techList.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(LongestStr);

        // Sum of digits
        int sumDigits = 56789;
        int sumDigits1 = Stream.of(String.valueOf(sumDigits).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumDigits1);

        // First repeated character
        String firstRepeat = "committee";

        // First non repeated character
        String firstNonRepeat = "success";

        // Remove duplicates
        java.util.List<Integer> uniqueList = java.util.List.of(9, 9, 8, 7, 7, 6);
        uniqueList.stream().sorted().distinct().forEach(System.out::println);

        // Sum first 10 natural numbers
        int natural = 10;
        int sum1 = IntStream.rangeClosed(1, natural).sum();
        System.out.println(sum1);

        // Merge unsorted arrays into sorted
        int[] unsorted1 = {9, 3, 1};
        int[] unsorted2 = {8, 2, 4};
        int[] un = IntStream.concat(Arrays.stream(unsorted1), Arrays.stream(unsorted2)).sorted().distinct().toArray();
        System.out.println(un);

        // Three max and three min
        java.util.List<Integer> topBottom = java.util.List.of(3, 9, 1, 6, 8, 2, 5);
        topBottom.stream().sorted().limit(3).forEach(System.out::println);
        topBottom.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

        // Date format
        java.time.LocalDate date = java.time.LocalDate.of(2026, 4, 4);
        DateTimeFormatter formatters = DateTimeFormatter.ofPattern("MMMM-yyyy-dd");
        System.out.println(date.format(formatters));

        // Calculate age
        java.time.LocalDate dob = java.time.LocalDate.of(1999, 8, 21);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(dob, today));

        // Convert stream to array
        java.util.List<String> streamArray = java.util.List.of("X", "Y", "Z");
        Object[] strAr = streamArray.stream().toArray();
        System.out.println(Arrays.toString(strAr));

        // Print duplicate characters
        String dupChars = "engineering";
        Set<String> uniqueChar = new HashSet<>();
        Set<String> duplicateChar = Stream.of(dupChars.split("")).filter(i -> !uniqueChar.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateChar);

        // Check vowels and count
        String vowelSentence = "Education";
        boolean isVowelpre = vowelSentence.toLowerCase().chars().mapToObj(c -> (char) c).anyMatch(i -> "aeiou".indexOf(i) != -1);
        if (isVowelpre) {
            System.out.println("Present ");
            Map<Character, Long> vowelSentenceMap = vowelSentence.toLowerCase().chars().mapToObj(c -> (char) c)
                    .filter(i -> "aeiou".indexOf(i) != -1)
                    .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
            System.out.println(vowelSentenceMap);
            long count = vowelSentenceMap.values().stream().mapToLong(Long::longValue).sum();
            System.out.println(count);

        } else {
            System.out.println("Not vowels presents");
        }


        // String immutability
        String immutable = "Immutable";
        String newImm = immutable.concat(" List ");
        System.out.println(immutable);
        System.out.println(newImm);

        // First 10 odd numbers
        int oddLimit = 10;
        IntStream.rangeClosed(0, oddLimit).map(i -> i * 2 + 1).forEach(System.out::println);

    }
}
