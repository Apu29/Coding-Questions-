package coding.june;

import coding.may.Employee;
import coding.may.Person;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_03_06 {
    public static void main(String[] args) {
        // =========================
        // BASIC LEVEL (1–20)
        // =========================

        // 1. Find Sum of All Elements
        List<Integer> q1 = List.of(14, 7, 9, 21, 4);
        // Output: 55
        int sumOfAllEle = q1.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sumOfAllEle);

        // 2. Find Product of All Elements
        List<Integer> q2 = List.of(2, 3, 4, 5);
        // Output: 120
        Integer productOfAllEle = q2.stream().reduce(1, (a, b) -> a * b);
        System.out.println(productOfAllEle);

        // 3. Find Average of All Elements
        List<Integer> q3 = List.of(15, 25, 35, 45, 55);
        // Output: 35.0
        Double averageOfAllEle = q3.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println(averageOfAllEle);

        // 4. Find Maximum Element
        List<Integer> q4 = List.of(99, 12, 45, 67, 88);
        // Output: 99
        Integer maxEle = q4.stream().max(Comparator.naturalOrder()).get();
        System.out.println(maxEle);

        // 5. Find Minimum Element
        List<Integer> q5 = List.of(99, 12, 45, 67, 88);
        // Output: 12
        Integer minOfEle = q5.stream().min(Comparator.naturalOrder()).get();
        System.out.println(minOfEle);

        // 6. Count Number of Elements
        List<Integer> q6 = List.of(5, 10, 15, 20, 25, 30);
        // Output: 6
        long countNumOfEle = q6.stream().count();
        System.out.println(countNumOfEle);

        // 7. Check if List Contains Specific Element
        List<Integer> q7 = List.of(11, 22, 33, 44, 55);
        int target7 = 33;
        // Output: true
        boolean containsSpecificEle = q7.stream().anyMatch(i -> i == target7);
        System.out.println(containsSpecificEle);

        // 8. Filter Even Numbers
        List<Integer> q8 = List.of(13, 14, 15, 16, 17, 18);
        // Output: [14, 16, 18]
        List<Integer> evenNumber = q8.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(evenNumber);

        // 9. Filter Odd Numbers
        List<Integer> q9 = List.of(20, 21, 22, 23, 24, 25);
        // Output: [21, 23, 25]
        List<Integer> oddNumber = q9.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
        System.out.println(oddNumber);

        // 10. Convert Strings to Uppercase
        List<String> q10 = List.of("java", "docker", "kafka");
        // Output: [JAVA, DOCKER, KAFKA]
        List<String> upperCaseString = q10.stream().map(word -> word.toUpperCase()).collect(Collectors.toList());
        System.out.println(upperCaseString);

        // 11. Convert Integers to Squares
        List<Integer> q11 = List.of(3, 5, 7, 9);
        // Output: [9, 25, 49, 81]
        List<Integer> squareOfEle = q11.stream().map(i -> i * i).collect(Collectors.toList());
        System.out.println(squareOfEle);

        // 12. Find First Element
        List<Integer> q12 = List.of(77, 66, 55, 44);
        // Output: 77
        Integer firstEle = q12.stream().findFirst().get();
        System.out.println(firstEle);

        // 13. Find Last Element---------------------------------------------------------
        List<Integer> q13 = List.of(77, 66, 55, 44);
        // Output: 44
        Integer lastEle = q13.stream().skip(q13.size() - 1).findFirst().get();
        System.out.println(lastEle);

        // 14. Check if All Elements are Even
        List<Integer> q14 = List.of(2, 4, 6, 8, 10);
        // Output: true
        boolean ifAllEleAreEven = q14.stream().allMatch(i -> i % 2 == 0);
        System.out.println(ifAllEleAreEven);

        // 15. Check if Any Element is Even
        List<Integer> q15 = List.of(1, 3, 5, 8, 9);
        // Output: true
        boolean ifANyEleIsEven = q15.stream().anyMatch(i -> i % 2 == 0);
        System.out.println(ifANyEleIsEven);

        // 16. Remove Duplicate Elements
        List<Integer> q16 = List.of(1, 2, 2, 3, 3, 4, 5);
        // Output: [1, 2, 3, 4, 5]
        List<Integer> distinctEle = q16.stream().distinct().collect(Collectors.toList());
        System.out.println(distinctEle);

        // 17. Sort Ascending
        List<Integer> q17 = List.of(44, 11, 77, 22, 55);
        // Output: [11, 22, 44, 55, 77]
        List<Integer> ascendingOrder = q17.stream().sorted().collect(Collectors.toList());
        System.out.println(ascendingOrder);

        // 18. Sort Descending
        List<Integer> q18 = List.of(44, 11, 77, 22, 55);
        // Output: [77, 55, 44, 22, 11]
        List<Integer> descendingOrder = q18.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(descendingOrder);

        // 19. Sort Strings Alphabetically
        List<String> q19 = List.of("kiwi", "apple", "orange", "banana");
        // Output: [apple, banana, kiwi, orange]
        List<String> sortedString = q19.stream().sorted().collect(Collectors.toList());
        System.out.println(sortedString);

        // 20. Sort Strings by Length
        List<String> q20 = List.of("elephant", "cat", "tiger", "lion");
        // Output: [cat, lion, tiger, elephant]
        List<String> sortStringLen = q20.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        System.out.println(sortStringLen);

        // =========================
        // INTERMEDIATE LEVEL (21–40)
        // =========================

        // 21. Sum of Digits
        int q21 = 98765;
        // Output: 35
        Integer sumOfDigits = Stream.of(String.valueOf(q21).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumOfDigits);

        // 22. Factorial
        int q22 = 6;
        // Output: 720
        int factorial = IntStream.rangeClosed(1, q22).reduce(1, (a, b) -> a * b);
        System.out.println(factorial);

        // 23. Second Largest Element
        List<Integer> q23 = List.of(10, 20, 30, 40, 50);
        // Output: 40
        Integer secondLargestNum = q23.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargestNum);

        // 24. Second Smallest Element
        List<Integer> q24 = List.of(10, 20, 30, 40, 50);
        // Output: 20
        Integer secondSmallestNumber = q24.stream().sorted().skip(1).findFirst().get();
        System.out.println(secondSmallestNumber);

        // 25. Longest String
        List<String> q25 = List.of("java", "microservices", "api", "spring");
        // Output: microservices
        String longestString = q25.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestString);

        // 26. Shortest String
        List<String> q26 = List.of("java", "microservices", "api", "spring");
        // Output: api
        String shortestString = q26.stream().sorted(Comparator.comparing(String::length)).findFirst().get();
        System.out.println(shortestString);

        // 27. Group Strings by Length
        List<String> q27 = List.of("red", "blue", "green", "pink");
        // Output: {3=[red], 4=[blue,pink], 5=[green]}
        Map<Integer, List<String>> groupByLen = q27.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(groupByLen);


        // 28. Group Persons by Age
        List<Person> q28 = List.of(
                new Person("John", 25),
                new Person("Emma", 30),
                new Person("David", 25)
        );
        // Output: {25=[John, David], 30=[Emma]}
        Map<Integer, List<Person>> groupByAge = q28.stream().collect(Collectors.groupingBy(Person::getAge));
        System.out.println(groupByAge);

        // 29. Partition Even and Odd Numbers
        List<Integer> q29 = List.of(1, 2, 3, 4, 5, 6);
        // Output: {false=[1,3,5], true=[2,4,6]}
        Map<Boolean, List<Integer>> evenOddPartion = q29.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(evenOddPartion.get(true));
        System.out.println(evenOddPartion.get(false));

        // 30. Merge Two Lists
        List<Integer> q30a = List.of(100, 200, 300);
        List<Integer> q30b = List.of(400, 500, 600);
        // Output: [100,200,300,400,500,600]
        List<Integer> mergedList = Stream.concat(q30a.stream(), q30b.stream()).collect(Collectors.toList());
        System.out.println(mergedList);

        // 31. Find Intersection
        List<Integer> q31a = List.of(1, 2, 3, 4, 5);
        List<Integer> q31b = List.of(4, 5, 6, 7);
        // Output: [4,5]
        List<Integer> commonEle = q31a.stream().filter(q31b::contains).collect(Collectors.toList());
        System.out.println(commonEle);

        // 32. Find Union
        List<Integer> q32a = List.of(1, 2, 3);
        List<Integer> q32b = List.of(3, 4, 5);
        // Output: [1,2,3,4,5]
        List<Integer> union = Stream.concat(q32a.stream(), q32b.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(union);

        // 33. Find Difference----------------------------------------------------------------------
        List<Integer> q33a = List.of(10, 20, 30, 40);
        List<Integer> q33b = List.of(20, 40, 60);
        // Output: [10,30]
        List<Integer> difference = q33a.stream().filter(i->!q33b.contains(i)).collect(Collectors.toList());
        System.out.println(difference);

        // 34. Count Occurrences of Elements
        List<String> q34 = List.of("java", "spring", "java", "sql");
        // Output: {java=2, spring=1, sql=1}
        Map<String, Long> occurenceCount = q34.stream().collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new,Collectors.counting()));
        System.out.println(occurenceCount);

        // 35. Count Character Occurrences
        String q35 = "programming";
        // Output: {p=1,r=2,o=1,g=2,a=1,m=2,i=1,n=1}
        LinkedHashMap<Character, Long> charOccurence = q35.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(charOccurence);

        // 36. Count Word Occurrences
        String q36 = "java spring java sql";
        // Output: {java=2, spring=1, sql=1}
        LinkedHashMap<String, Long> countWordOccurence = Stream.of(q36.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));
        System.out.println(countWordOccurence);

        // 37. Count Vowel Occurrences
        String q37 = "beautiful coding";
        // Output: {a=1,e=1,i=2,o=1,u=2}
        Map<Character, Long> vowelOccurence = q37.chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                .collect(Collectors.groupingBy(Function.identity(),  Collectors.counting()));
        System.out.println(vowelOccurence);

        // 38. Count Digit Occurrences
        String q38 = "112233445566";
        // Output: {1=2,2=2,3=2,4=2,5=2,6=2}
        Map<String, Long> digitOccurence = Stream.of(q38.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(digitOccurence);

        // 39. Reverse List----------------------------------------------------------------
        List<Integer> q39 = List.of(1, 2, 3, 4, 5);
        // Output: [5,4,3,2,1]
        List<Integer> reverseList = IntStream.range(0, q39.size()).mapToObj(i -> q39.get(q39.size() - 1 - i)).collect(Collectors.toList());
        System.out.println(reverseList);

        // 40. Reverse String
        String q40 = "developer";
        // Output: repoleved
        String reverseString = new StringBuffer(q40).reverse().toString();
        System.out.println(reverseString);

        // =========================
        // ADVANCED LEVEL (41–60)
        // =========================

        // 41. Most Frequent Element
        List<String> q41 = List.of("A", "B", "A", "C", "A");
        // Output:
        String mostFrequentEle = q41.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .get();
        System.out.println(mostFrequentEle);

        // 42. Least Frequent Element
        List<String> q42 = List.of("A", "B", "A", "C", "A");
        // Output: B or C
        String leastFrequentEle = q42.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .get();
        System.out.println(leastFrequentEle);

        // 43. First Non-Repeated Character
        String q43 = "swiss";
        // Output: w
        String firtNonRepEle = Stream.of(q43.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() == 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firtNonRepEle);

        // 44. First Repeated Character
        String q44 = "programming";
        // Output: r
        Character firstRepCharcater = q44.chars().mapToObj(c->(char)c)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firstRepCharcater);


        // 45. Palindrome Check----------------------------------------------------------------------------
        String q45 = "racecar";
        // Output: true
        Boolean palindromeOrNot = Stream.of(q45).anyMatch(word -> word.equals(new StringBuffer(word).reverse().toString()));
        System.out.println(palindromeOrNot);

        // 46. Find All Anagrams
        List<String> q46 = List.of("dusty", "study", "night", "thing");
        String target46 = "study";
        // Output: [dusty, study]
        List<String> allAnagrams = q46.stream()
                .filter(word -> Arrays.equals(word.chars().sorted().toArray(), target46.chars().sorted().toArray()))
                .collect(Collectors.toList());
        System.out.println(allAnagrams);

        // 47. Generate Fibonacci Sequence
        int q47 = 10;
        // Output: [0,1,1,2,3,5,8,13,21,34]
        List<Integer> Fibonacci = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(q47).map(f -> f[0])
                .collect(Collectors.toList());
        System.out.println(Fibonacci);

        // 48. Generate Random Numbers------------------------------------------------
        int q48 = 10;
        // Output: Any 10 random numbers
        List<Integer> randomNum = Stream.generate(() -> new Random().nextInt(100))
                .limit(q48)
                .collect(Collectors.toList());
        System.out.println(randomNum);

        // 49. Flatten Nested List
        List<List<Integer>> q49 = List.of(
                List.of(1, 2),
                List.of(3, 4),
                List.of(5, 6)
        );
        // Output: [1,2,3,4,5,6]
        List<Integer> flattenList = q49.stream()
                .flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flattenList);

        // 50. Sum of Even Numbers in Nested List
        List<List<Integer>> q50 = List.of(
                List.of(10, 11),
                List.of(12, 13),
                List.of(14, 15)
        );
        // Output: 36
        Integer sumOfEven = q50.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList())
                .stream()
                .filter(i -> i % 2 == 0)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(sumOfEven);

        // 51. Sum of Odd Numbers in Nested List
        List<List<Integer>> q51 = q50;
        // Output: 39
        Integer sumOfOddNum = q51.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList())
                .stream()
                .filter(i -> i % 2 != 0)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(sumOfOddNum);

        // 52. Longest Palindrome
        List<String> q52 = List.of("madam", "racecar", "level", "apple");
        // Output: racecar
        String longestPalindrome = q52.stream()
                .filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .max(Comparator.comparing(String::length))
                .get();
        System.out.println(longestPalindrome);

        // 53. Shortest Palindrome
        List<String> q53 = List.of("madam", "racecar", "level", "apple");
        // Output: level
        String shortestPalindrome = q53.stream()
                .filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .min(Comparator.comparing(String::length))
                .get();
        System.out.println(shortestPalindrome);


        // 54. Longest Word in String
        String q54 = "java springboot microservices kafka";
        // Output: microservices
        String longestWordInString = Stream.of(q54.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .findFirst()
                .get();
        System.out.println(longestWordInString);

        // 55. Shortest Word in String
        String q55 = "java springboot microservices kafka";
        // Output: java
        String shortestWordInString = Stream.of(q55.split(" "))
                .sorted(Comparator.comparing(String::length))
                .findFirst()
                .get();
        System.out.println(shortestWordInString);

        // 56. Count Number of Words
        String q56 = "java springboot microservices kafka";
        // Output: 4
        long countOfWords = Stream.of(q56.split(" ")).count();
        System.out.println(countOfWords);

//        // 57. Count Lines in File
//        Path q57 = Paths.get("sample.txt");
//        // Output: 15
//
//        // 58. Count Characters in File
//        Path q58 = Paths.get("sample.txt");
//        // Output: 250
//
//        // 59. Count Words in File
//        Path q59 = Paths.get("sample.txt");
//        // Output: 70
//
//        // 60. Count Unique Words in File
//        Path q60 = Paths.get("sample.txt");
//        // Output: 35

        // =========================
        // REAL WORLD (61–70)
        // =========================

//        // 61. Average Salary by Department
//        Path q61 = Paths.get("employees.csv");
//        // Output: {IT=80000.0, HR=55000.0}

        // 62. Filter Employees by Salary gretaer than 60000 Salary > 50000 and Group by Department
        List<Employee> q62 = List.of(
                new Employee("John", "IT", 70000),
                new Employee("Emma", "HR", 50000),
                new Employee("David", "IT", 90000)
        );
        // Output: {IT=[John, David]}
        Map<String, List<Employee>> employeBySalaryAndDep = q62.stream().filter(i -> i.getSalary() > 60000).collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(employeBySalaryAndDep);

//        // 63. Parse JSON and Filter Age > 25
//        String q63 = "[{\"name\":\"John\",\"age\":22},{\"name\":\"Emma\",\"age\":30}]";
//        // Output: [Emma]

        // 64. Combine Async Tasks
        List<Integer> q64a = List.of(1, 2, 3);
        List<Integer> q64b = List.of(4, 5, 6);
        // Output: [1,2,3,4,5,6]
        List<Integer> asyncTask = Stream.concat(q64a.stream(), q64b.stream()).collect(Collectors.toList());
        System.out.println(asyncTask);

        // 65. Parallel Processing Large Dataset
        List<Integer> q65 = IntStream.rangeClosed(1, 1000000).boxed().collect(Collectors.toList());
        // Output: 500000500000

        // 66. Handle Exceptions in Streams
        List<String> q66 = List.of("1", "2", "abc", "4");
        // Output: [1,2,4]

        // 67. Calculate Statistics
        List<Integer> q67 = List.of(10, 20, 30, 40, 50);
        // Output: count=5,sum=150,min=10,max=50,avg=30
        IntSummaryStatistics intSummaryStatistics = q67.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(intSummaryStatistics);

        // 68. Group Employees by Department and Average Salary
        List<Employee> q68 = List.of(
                new Employee("Alice", "HR", 50000),
                new Employee("Bob", "IT", 70000),
                new Employee("Charlie", "IT", 90000)
        );
        // Output: {HR=50000.0, IT=80000.0}
        Map<String, Double> groupingBy = q68.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(groupingBy);


        // 69. Top N Highest Paid Employees
        List<Employee> q69 = q68;
        int topN69 = 2;
        // Output: [Charlie, Bob]
        List<Employee> topTwoHighest = q68.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(topTwoHighest);


        // 70. Top N Frequent Words
        String q70 = "java spring java kafka java spring";
        // Output: [java, spring]
        List<String> frequentWords = Stream.of(q70.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .collect(Collectors.toList());
        System.out.println(frequentWords);

        // =========================
        // STRING MANIPULATION (71–80)
        // =========================

        // 71. Remove Vowels------------------------------------------------------
        String q71 = "beautiful coding";
        // Output: btfl cdng
        String withoutVowels = q71.chars()
                .filter(i -> !"aeiou".contains(String.valueOf((char)i)))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(withoutVowels);

        // 72. Remove Consonants--------------------------------------
        String q72 = "beautiful coding";
        // Output: eauiuoi
        String removeConst = q72.chars()
                .filter(i -> "aeiou".contains(String.valueOf((char) i)))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(removeConst);

        // 73. Remove Digits----------------------------------------------
        String q73 = "java17 spring6";
        // Output: java spring
        String removeDigits = q73.chars()
                .filter(i -> !Character.isDigit(i))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(removeDigits);

        // 74. Remove Special Characters
        String q74 = "java@17#spring!";
        // Output: java17spring
        String removeSpecialChar = q74.chars()
                .filter(i -> Character.isLetterOrDigit(i) || Character.isWhitespace(i))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(removeSpecialChar);

        // 75. Extract Digits and Sum
        String q75 = "123abc456";
        // Output: 21
        int collect1 = q75.chars()
                .filter(i -> Character.isDigit(i))
                .mapToObj(c->String.valueOf((char)c))
                        .collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(collect1);

        // 76. Count Word Occurrences
        String q76 = "java spring java kafka";
        // Output: {java=2, spring=1, kafka=1}
        Map<String, Long> wordOcc = Stream.of(q76.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordOcc);

        // 77. Extract Unique Words
        String q77 = "java spring java kafka";
        // Output: [java, spring, kafka]
        List<String> uniqueWo = Stream.of(q77.split(" ")).distinct().collect(Collectors.toList());
        System.out.println(uniqueWo);

        // 78. Extract Palindrome Words
        String q78 = "madam level racecar apple";
        // Output: [madam, level, racecar]
        List<String> palinWords = Stream.of(q78.split(" ")).filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .collect(Collectors.toList());
        System.out.println(palinWords);

        // 79. Extract Words Starting with 's'
        String q79 = "spring java security stream";
        // Output: [spring, security, stream]
        List<String> startwiths = Stream.of(q79.split(" ")).filter(word -> word.startsWith("s")).collect(Collectors.toList());
        System.out.println(startwiths);

        // 80. Extract Words Ending with 'a'
        String q80 = "java scala react kafka";
        // Output: [java, scala, kafka]
        List<String> endswitha = Stream.of(q80.split(" ")).filter(word -> word.endsWith("a")).collect(Collectors.toList());
        System.out.println(endswitha);

        // =========================
        // MATHEMATICAL & PARALLEL STREAMS (81–100)
        // =========================

        // 81. Standard Deviation
        List<Double> q81 = List.of(10.0, 20.0, 30.0, 40.0, 50.0);
        // Output: 14.142135623730951

        // 82. Median
        List<Integer> q82 = List.of(2, 4, 6, 8, 10);
        // Output: 6.0

        // 83. Mode
        List<Integer> q83 = List.of(1, 2, 2, 3, 3, 3, 4);
        // Output: 3

        // 84. Sum of Squares
        List<Integer> q84 = List.of(1, 2, 3, 4, 5);
        // Output: 55

        // 85. Sum of Cubes
        List<Integer> q85 = List.of(1, 2, 3, 4, 5);
        // Output: 225

        // 86. Sum of Prime Numbers
        List<Integer> q86 = List.of(2, 3, 4, 5, 6, 7, 8, 9, 11);
        // Output: 28

        // 87. Sum of Fibonacci Numbers
        List<Integer> q87 = List.of(1, 2, 3, 5, 8, 13, 21);
        // Output: 53

        // 88. Sum of Even Indexed Elements
        List<Integer> q88 = List.of(10, 20, 30, 40, 50, 60);
        // Output: 90

        // 89. Sum of Odd Indexed Elements
        List<Integer> q89 = List.of(10, 20, 30, 40, 50, 60);
        // Output: 120

        // 90. Sum of Elements Greater Than Threshold
        List<Integer> q90 = List.of(5, 10, 15, 20, 25, 30);
        int threshold90 = 15;
        // Output: 75

        // 91. Parallel Stream Sum Large List
        List<Integer> q91 = IntStream.rangeClosed(1, 1000000).boxed().collect(Collectors.toList());
        // Output: 500000500000

        // 92. Parallel Stream Sum
        List<Integer> q92 = List.of(10, 20, 30, 40, 50);
        // Output: 150

        // 93. Parallel Stream Max
        List<Integer> q93 = List.of(12, 45, 67, 89, 23);
        // Output: 89

        // 94. Parallel Stream Min
        List<Integer> q94 = List.of(12, 45, 67, 89, 23);
        // Output: 12

        // 95. Parallel Stream Sort
        List<Integer> q95 = List.of(45, 12, 78, 23, 56);
        // Output: [12,23,45,56,78]

        // 96. Parallel Stream Filter Strings
        List<String> q96 = List.of("java", "microservices", "spring", "api");
        // Output: [microservices, spring]

        // 97. Parallel Stream Count Occurrences
        List<String> q97 = List.of("java", "spring", "java", "kafka");
        // Output: {java=2, spring=1, kafka=1}

        // 98. Parallel Stream Group Employees
        List<Employee> q98 = List.of(
                new Employee("John", "IT", 70000),
                new Employee("Emma", "HR", 50000),
                new Employee("David", "IT", 90000)
        );
        // Output: {IT=[John, David], HR=[Emma]}

        // 99. Merge Two Lists Using Parallel Streams
        List<Integer> q99a = List.of(1, 2, 3);
        List<Integer> q99b = List.of(4, 5, 6);
        // Output: [1,2,3,4,5,6]

        // 100. Find Intersection Using Parallel Streams
        List<Integer> q100a = List.of(1, 2, 3, 4, 5);
        List<Integer> q100b = List.of(4, 5, 6, 7);
        // Output: [4,5]

        System.out.println("Practice all stream problems yourself.");
    }


}

