package coding;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_04_16 {

    public static void main(String[] args) {


        // Q1. Check if a string is a palindrome
        String palindromeInput = "madam";
        boolean isPalindrome = IntStream.rangeClosed(1, palindromeInput.length() / 2)
                .allMatch(i -> palindromeInput.charAt(i) == palindromeInput.charAt(palindromeInput.length() - i - 1));
        if (isPalindrome) {
            System.out.println("Is palindrome");
        } else {
            System.out.println("Is not palindrome");
        }


        // Q2. Separate odd and even numbers from a list
        List<Integer> oddEvenList = Arrays.asList(10, 15, 20, 25, 30, 35);
        Map<Boolean, List<Integer>> oddEvenListMap = oddEvenList.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even : " + oddEvenListMap.get(true));
        System.out.println("Odd : " + oddEvenListMap.get(false));

        // Q3. Find the second largest number in an array
        int[] secondLargestArray = {10, 20, 5, 30, 25};
        Integer secondLargestEle = Arrays.stream(secondLargestArray)
                .boxed()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .get();
        System.out.println("secondLargestEle : " + secondLargestEle);

        // Q4. Check if two strings are anagrams
        String anagram1 = "listen";
        String anagram2 = "silent";
        anagram1 = Stream.of(anagram1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        anagram2 = Stream.of(anagram2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if (anagram1.equals(anagram2)) {
            System.out.println("strings are anagrams ");
        } else {
            System.out.println("strings are not anagrams");
        }

        // Q5. Find frequency of each element in a list of Strings
        List<String> duplicateStringList = Arrays.asList("apple", "banana", "apple", "orange", "banana");
        Map<String, Long> frequencyEle = duplicateStringList.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyEle);

        // Q6. Find factorial of an integer
        int factorialNumber = 5;
        int factorialNum = IntStream.rangeClosed(1, factorialNumber).reduce(1, (a, b) -> a * b);
        System.out.println(factorialNum);

        // Q7. Find maximum and minimum values in a list
        List<Integer> maxMinList = Arrays.asList(10, 5, 30, 2, 50);
        int minN = maxMinList.stream().min(Comparator.naturalOrder()).get();
        int maxN = maxMinList.stream().max(Comparator.naturalOrder()).get();
        System.out.println(minN);
        System.out.println(maxN);

        // Q8. Reverse string sentence and remove extra spaces
        String reverseSentenceInput = "  Java   Stream   API  ".trim().replaceAll("\\s+", " ");
        String reverseSentenceInputR = new StringBuffer(reverseSentenceInput).reverse().toString();
        System.out.println(reverseSentenceInputR);

        // Q9. Remove duplicate elements from a list
        List<Integer> duplicateList = Arrays.asList(1, 2, 2, 3, 4, 4, 5);
        List<Integer> distinctL = duplicateList.stream().distinct().collect(Collectors.toList());
        System.out.println(distinctL);
        // Q10. Find the most repeated element in an array
        int[] repeatedArray = {1, 2, 2, 3, 3, 3, 4};
        Map.Entry<Integer, Long> mostRepEle = Arrays.stream(repeatedArray)
                .boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .get();
        System.out.println(mostRepEle);


        // Q11. Find frequency of each character in a string
        String charFrequencyInput = "java stream api practice";
        Map<Character, Long> frequencyChar = charFrequencyInput.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyChar);
        // Q12. Check if list contains only odd numbers
        List<Integer> onlyOddList = Arrays.asList(1, 3, 5, 7, 9);
        boolean isAllOdd = onlyOddList.stream().allMatch(i -> i % 2 != 0);
        if (isAllOdd) {
            System.out.println("All odd Ele");
        } else {
            System.out.println("Even Odd Ele ");
        }
        // Q13. Sort a list of decimals in reverse order
        List<Double> decimalList = Arrays.asList(10.5, 3.2, 7.8, 1.1);
        List<Double> deci = decimalList.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(deci);
        // Q14. Check if the number is prime
        int primeNumber = 17;
        boolean isPrime = primeNumber>1&&IntStream.rangeClosed(2,(int)Math.sqrt(primeNumber)).noneMatch(i->primeNumber%i==0);
        if(isPrime){
            System.out.println("Prime Number");
        }else{
            System.out.println("Not Prime");
        }

        // Q15. Reverse a string word
        String reverseStringInput = "Java";
        StringBuilder revI = Stream.of(reverseStringInput.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append);
        System.out.println(revI);
        // Q16. Merge two unsorted lists into a sorted list
        List<Integer> mergeList1 = Arrays.asList(5, 2, 8);
        List<Integer> mergeList2 = Arrays.asList(1, 9, 3);
        List<Integer> mer = Stream.concat(mergeList1.stream(), mergeList2.stream()).sorted().distinct().toList();
        System.out.println(mer);
        // Q17. Merge two arrays into sorted list without duplicates


        // Q18. Print duplicate characters in a string
        String duplicateCharInput = "programming";
        Set<String > uniqueStr = new HashSet<>();
        Set<String> duplicateStr = Stream.of(duplicateCharInput.split("")).filter(i->!uniqueStr.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateStr);

        // Q19. Check if the number is Armstrong number
        int armstrongNumber = 153;
        int length = String.valueOf(armstrongNumber).length();
        int sum = Stream.of(String.valueOf(armstrongNumber).split(""))
                .mapToInt(Integer::parseInt)
                .map(i->(int)Math.pow(i,length))
                .sum();
        if(armstrongNumber==sum){
            System.out.println("Number is armSTrong");
        }else{
            System.out.println("Not armStrong");
        }

        // Q20. Generate Fibonacci series
        int fibonacciLimit = 10;
        Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[1]+f[0]}).limit(10).map(f->f[0]).forEach(System.out::println);

        // Q21. Find the first repeated character
        // Q22. Find the first non-repeated character
        String CharInput = "swiss stress is amazing".replaceAll("\\s+","");
        String firstRepEle = Stream.of(CharInput.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();

        String firstNonRepEle = Stream.of(CharInput.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(i -> i.getValue()== 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firstRepEle);
        System.out.println(firstNonRepEle);


        // Q23. Print first 10 odd numbers
        int oddLimit = 10;
        IntStream.rangeClosed(0,oddLimit).map(i->i*2+1).forEach(System.out::println);

        // Q24. Print first 10 even numbers
        int evenLimit = 10;
        IntStream.rangeClosed(1,evenLimit).map(i->i*2).forEach(System.out::println);

        // Q25. Get the last element of a list
        List<Integer> lastElementList = Arrays.asList(10, 20, 30, 40);
        Integer lastE = lastElementList.stream().skip(lastElementList.size() - 1).findFirst().get();
        System.out.println(lastE);
        // Q26. Calculate age of a person in years
        LocalDate dob = LocalDate.of(1995,8,5);
        LocalDate today = LocalDate.now();
        System.out.println(ChronoUnit.YEARS.between(dob,today));

        // Q27. Print date in specific format
        DateTimeFormatter formatters = DateTimeFormatter.ofPattern("YYYY-MMMM-dd");
        System.out.println(dob.format(formatters));
        // Q28. Prove String immutability
        String immutableString = "Java";
        String inn = immutableString.concat(" World");
        System.out.println(immutableString);
        System.out.println(inn);

        // Q29. Move zero elements to end
        List<Integer> zeroMoveList = Arrays.asList(1, 0, 2, 0, 3, 4, 0, 5);
        List<Integer> zeroEnd = Stream.concat(zeroMoveList.stream().filter(i -> i != 0), zeroMoveList.stream().filter(i -> i == 0))
                .toList();
        System.out.println(zeroEnd);
        // Q30. Sort a Map by value
        Map<String, Integer> sortMap = new HashMap<>();
        sortMap.put("A", 5);
        sortMap.put("B", 2);
        sortMap.put("C", 8);
        sortMap.put("D", 1);
        sortMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).forEach(System.out::println);
        sortMap.entrySet().stream().sorted(Map.Entry.<String,Integer>comparingByValue().reversed()).forEach(System.out::println);


        // Q31. Change String list to Character
        List<String> stringCharList = Arrays.asList("Java", "Code");
        List<Character> CharStr = stringCharList.stream()
                .flatMap(i -> i.chars().mapToObj(c -> (char) c))
                .collect(Collectors.toList());
        System.out.println(CharStr);
        // Q32. Group words as per their length
        List<String> groupByLengthList = Arrays.asList("Java", "API", "Stream", "Code");
        Map<Integer, List<String>> stringL = groupByLengthList.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(stringL);
        // Q33. Find longest string from list
        List<String> longestStringList = Arrays.asList("Java", "StreamAPI", "Code");
        String longestStr = longestStringList.stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .findFirst()
                .get();
        System.out.println(longestStr);
        // Q34. Find missing number from array
        int[] missingNumberArray = {1, 2, 3, 5};
        int missingNum = IntStream.rangeClosed(1, missingNumberArray.length+1).sum() - Arrays.stream(missingNumberArray).sum();
        System.out.println(missingNum);
        // Q35. Convert List to Map
        List<String> listToMapInput = Arrays.asList("A", "B", "C");
        Map<String, Integer> MalLi = IntStream.range(0, listToMapInput.size()).boxed().collect(Collectors.toMap(listToMapInput::get, i -> i));
        System.out.println(MalLi);
        // Q36. Convert Stream to Array
        List<Integer> streamArrayInput = Arrays.asList(1, 2, 3, 4);
        Object[] arrayL = streamArrayInput.stream().toArray();
        System.out.println(Arrays.toString(arrayL));
        // Q37. Flatten Nested List
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5, 6)
        );
        List<Integer> Li = nestedList.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(Li);


        // Q38. Count digits in a number
        int digitCountNumber = 123456;
int LengthD= String.valueOf(digitCountNumber).length();
        System.out.println(LengthD);
        // Q39. Count vowels and consonants
        String vowelConsonantInput = "Hello Java".toLowerCase().replaceAll("\\s+","");
        List<String> vowelC = Stream.of(vowelConsonantInput.split("")).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.toList());
        System.out.println(vowelC);
        List<String> constantC = Stream.of(vowelConsonantInput.split("")).filter(i -> "aeiou".indexOf(i) == -1).collect(Collectors.toList());
        System.out.println(constantC);
        // Q40. Capitalize first letter of each word
        String capitalizeInput = "java stream api";
        String newSub = Arrays.stream(capitalizeInput.split(" "))
                .map(word->word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase())
                        .collect(Collectors.joining(" "));
        System.out.println(newSub);
        // Q41. Remove vowels from string
        String removeVowelInput = "Hello World".replaceAll("[aeiou]"," ");
        System.out.println(removeVowelInput);

        // Q42. Rotate array left and right
        int[] rotateArray = {1, 2, 3, 4, 5};

        // Q43. Find uppercase, lowercase, digits, special characters
        String charTypeInput = "Java123@#";
        Map<String, Long> InputType = charTypeInput.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(ch ->
                {
                    if (Character.isLetter(ch)) return "Character";
                    else if (Character.isDigit(ch)) return "Digit";
                    else return "Special Character";
                }, Collectors.counting()));

        System.out.println(InputType);
        // Q44. Find sum and average of integer list
        List<Integer> sumAvgList = Arrays.asList(10, 20, 30, 40);
        int sum1 = sumAvgList.stream().mapToInt(Integer::intValue).sum();
        double avg = sumAvgList.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println(sum1);
        System.out.println(avg);
        // Q45. Find common elements between two lists
        List<Integer> commonList1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> commonList2 = Arrays.asList(3, 4, 5, 6);
        commonList1.stream().filter(commonList2::contains).forEach(System.out::println);
        // Q46. Reverse each word of a sentence
        String reverseWordsInput = "Java Stream API";
        String rev = new StringBuffer(reverseWordsInput).reverse().toString();
        System.out.println(rev);
        // Q47. Find sum of all digits of a number
        int digitSumNumber = 12345;
        Integer summ = Stream.of(String.valueOf(digitSumNumber).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(summ);
        // Q48. Find strings that start with a number
        List<String> numberStartList = Arrays.asList("1abc", "abc", "2xyz");
        numberStartList.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);
        // Q49. Join strings with prefix, suffix and delimiter
        List<String> joinList = Arrays.asList("A", "B", "C");
        String joinedList = joinList.stream().collect(Collectors.joining(",", "[", "]"));
        System.out.println(joinedList);
        // Q50. Reverse an integer array
        int[] reverseArray = {1, 2, 3, 4, 5};
        int[] revAr = IntStream.range(0, reverseArray.length).map(i -> reverseArray[reverseArray.length - 1 - i]).toArray();
        System.out.println(Arrays.toString(revAr));
    }


}
