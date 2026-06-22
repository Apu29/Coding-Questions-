package coding.may;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Array;
import java.sql.SQLOutput;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_25 {
    public static void main(String[] args) {


        // 1. Find the Sum of All Elements in a List
        List<Integer> q1 = List.of(12, 8, 5, 10, 15);
        // Output: 50
        int sumOfAllElements = q1.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sumOfAllElements);


        // 2. Find the Product of All Elements in a List
        List<Integer> q2 = List.of(2, 4, 3, 5);
        // Output: 120
        Integer reduce = q2.stream().reduce(1, (a, b) -> a * b);
        System.out.println(reduce);

        // 3. Find the Average of All Elements in a List
        List<Integer> q3 = List.of(20, 30, 40, 50, 60);
        // Output: 40.0
        double average = q3.stream().mapToDouble(Integer::doubleValue).average().orElse(0);
        System.out.println(average);

        // 4. Find the Maximum Element in a List
        List<Integer> q4 = List.of(45, 67, 12, 89, 34);
        // Output: 89
        Integer maxEle = q4.stream().max(Comparator.naturalOrder()).get();
        System.out.println(maxEle);

        // 5. Find the Minimum Element in a List
        List<Integer> q5 = List.of(45, 67, 12, 89, 34);
        // Output: 12
        Integer minEle = q5.stream().min(Comparator.naturalOrder()).get();
        System.out.println(minEle);

        // 6. Count the Number of Elements in a List
        List<Integer> q6 = List.of(11, 22, 33, 44, 55, 66, 77);
        // Output: 7
        long countOfNumber = q6.stream().count();
        System.out.println(countOfNumber);

        // 7. Check if a List Contains a Specific Element
        List<Integer> q7 = List.of(10, 20, 30, 40, 50);
        int target7 = 25;
        // Output: false
        boolean isPre = q7.stream().anyMatch(i -> i == target7);
        System.out.println(isPre);

        // 8. Filter Out Even Numbers from a List
        List<Integer> q8 = List.of(11, 12, 13, 14, 15, 16);
        // Output: [12, 14, 16]
        List<Integer> evenNum = q8.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(evenNum);

        // 9. Filter Out Odd Numbers from a List
        List<Integer> q9 = List.of(20, 21, 22, 23, 24, 25);
        // Output: [21, 23, 25]
        List<Integer> oddEle = q9.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
        System.out.println(oddEle);

        // 10. Convert a List of Strings to Uppercase
        List<String> q10 = List.of("java", "stream", "practice");
        // Output: [JAVA, STREAM, PRACTICE]
        List<String> upperStringLetter = q10.stream().map(word -> word.toUpperCase()).collect(Collectors.toList());
        System.out.println(upperStringLetter);

        // 11. Convert a List of Integers to Their Squares
        List<Integer> q11 = List.of(6, 7, 8, 9);
        // Output: [36, 49, 64, 81]
        List<Integer> listOfSquares = q11.stream().map(i -> i * i).collect(Collectors.toList());
        System.out.println(listOfSquares);

        // 12. Find the First Element in a List
        List<Integer> q12 = List.of(99, 88, 77, 66);
        // Output: 99
        Integer findFirstEle = q12.stream().findFirst().get();
        System.out.println(findFirstEle);

        // 13. Find the Last Element in a List
        List<Integer> q13 = List.of(99, 88, 77, 66);
        // Output: 66
        Integer lastEle = q13.stream().skip(q13.size() - 1).findFirst().get();
        System.out.println(lastEle);

        // 14. Check if All Elements are Even
        List<Integer> q14 = List.of(2, 4, 6, 8, 10);
        // Output: true
        boolean ifAllEleAreEven = q14.stream().allMatch(i -> i % 2 == 0);
        System.out.println(ifAllEleAreEven);

        // 15. Check if Any Element is Even
        List<Integer> q15 = List.of(1, 3, 5, 7, 8);
        // Output: true
        boolean anyEvenElePre = q15.stream().anyMatch(i -> i % 2 == 0);
        System.out.println(anyEvenElePre);

        // 16. Remove Duplicate Elements
        List<Integer> q16 = List.of(5, 5, 10, 15, 15, 20, 25);
        // Output: [5, 10, 15, 20, 25]
        List<Integer> distinctEle = q16.stream().distinct().collect(Collectors.toList());
        System.out.println(distinctEle);

        // 17. Sort Integers in Ascending Order
        List<Integer> q17 = List.of(45, 12, 78, 34, 9);
        // Output: [9, 12, 34, 45, 78]
        List<Integer> ascendingOrderList = q17.stream().sorted().collect(Collectors.toList());
        System.out.println(ascendingOrderList);

        // 18. Sort Integers in Descending Order
        List<Integer> q18 = List.of(45, 12, 78, 34, 9);
        // Output: [78, 45, 34, 12, 9]
        List<Integer> decOrder = q18.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(decOrder);

        // 19. Sort Strings Alphabetically
        List<String> q19 = List.of("orange", "apple", "grapes", "banana");
        // Output: [apple, banana, grapes, orange]
        List<String> alphabetAsc = q19.stream().sorted().collect(Collectors.toList());
        System.out.println(alphabetAsc);

        // 20. Sort Strings by Length
        List<String> q20 = List.of("elephant", "cat", "dog", "tiger");
        // Output: [cat, dog, tiger, elephant]
        List<String> stringByLen = q20.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        System.out.println("Implement stream logic yourself.");
        System.out.println(stringByLen);


        // 21. Find Sum of Digits
        int q21 = 987654;
// Output: 39
        Integer sumOdDigits = Stream.of(String.valueOf(q21).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumOdDigits);

// 22. Find Factorial
        int q22 = 7;
// Output: 5040
        int reduce1 = IntStream.rangeClosed(1, q22).reduce(1, (a, b) -> a * b);
        System.out.println(reduce1);

// 23. Find Second Largest Element
        List<Integer> q23 = List.of(90, 12, 45, 67, 88, 100);
// Output: 90
        Integer secondLargest = q23.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
        System.out.println(secondLargest);

// 24. Find Second Smallest Element
        List<Integer> q24 = List.of(90, 12, 45, 67, 88, 100);
// Output: 45
        Integer secondSmallestNum = q24.stream().sorted().skip(1).findFirst().get();
        System.out.println(secondSmallestNum);

// 25. Find Longest String
        List<String> q25 = List.of("java", "microservices", "spring", "api");
// Output: microservices
        String longestStr = q25.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestStr);

// 26. Find Shortest String
        List<String> q26 = List.of("java", "microservices", "spring", "api");
// Output: api
        String shortestString = q26.stream().sorted(Comparator.comparing(String::length)).findFirst().get();
        System.out.println(shortestString);

// 27. Group Strings by Length
        List<String> q27 = List.of("red", "blue", "green", "yellow", "pink");
// Output: {3=[red], 4=[blue,pink], 5=[green], 6=[yellow]}
        Map<Integer, List<String>> stringByLen1 = q27.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(stringByLen1);


// 28. Group Objects by Age
        List<Person> q28 = List.of(new Person("John", 22), new Person("Emma", 25), new Person("David", 22), new Person("Sophia", 30));
// Output: {22=[John, David], 25=[Emma], 30=[Sophia]}
        Map<Integer, List<Person>> groupByAge = q28.stream().collect(Collectors.groupingBy(Person::getAge));
        System.out.println(groupByAge);

// 29. Partition Even and Odd Numbers
        List<Integer> q29 = List.of(10, 15, 20, 25, 30, 35);
// Output: {true=[10,20,30], false=[15,25,35]}
        Map<Boolean, List<Integer>> evenoddNum = q29.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println(evenoddNum.get(false));
        System.out.println(evenoddNum.get(true));


// 30. Merge Two Lists
        List<Integer> q30a = List.of(100, 200, 300);
        List<Integer> q30b = List.of(400, 500, 600);
// Output: [100,200,300,400,500,600]
        List<Integer> mergedList = Stream.concat(q30a.stream(), q30b.stream()).collect(Collectors.toList());
        System.out.println(mergedList);

// 31. Find Intersection of Two Lists
        List<Integer> q31a = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> q31b = List.of(4, 5, 6, 7, 8, 9);
// Output: [4,5,6]
        List<Integer> commonEle = q31a.stream().filter(q31b::contains).collect(Collectors.toList());
        System.out.println(commonEle);

// 32. Find Union of Two Lists
        List<Integer> q32a = List.of(1, 2, 3, 4);
        List<Integer> q32b = List.of(3, 4, 5, 6);
// Output: [1,2,3,4,5,6]
        List<Integer> unionOfLists = Stream.concat(q32a.stream(), q32b.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(unionOfLists);

// 33. Find Difference Between Two Lists
        List<Integer> q33a = List.of(10, 20, 30, 40);
        List<Integer> q33b = List.of(20, 40, 60);
// Output: [10,30]
        List<Integer> difference = q33a.stream().filter(i -> !q33b.contains(i)).collect(Collectors.toList());
        System.out.println(difference);

// 34. Count Occurrences of Elements
        List<String> q34 = List.of("java", "spring", "java", "sql", "spring", "java");
// Output: {java=3, spring=2, sql=1}
        Map<String, Long> occurenceCount = q34.stream().collect(Collectors.groupingBy(c -> c, LinkedHashMap::new , Collectors.counting()));
        System.out.println(occurenceCount);

// 35. Count Occurrences of Characters
        String q35 = "programming";
// Output: {p=1,r=2,o=1,g=2,a=1,m=2,i=1,n=1}
        Map<Object, Long> charCountOccurence = q35.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(charCountOccurence);

// 36. Count Occurrences of Words
        String q36 = "java spring java sql spring java";
// Output: {java=3, spring=2, sql=1}
        Map<String, Long> occurenceOfwords = Stream.of(q36.split(" ")).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(occurenceOfwords );
// 37. Count Occurrences of Vowels
        String q37 = "beautiful coding";
// Output: {a=1,e=1,i=2,o=1,u=2}
        Map<Object, Long> collect1 = q37.chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(collect1);

// 38. Count Occurrences of Digits
        String q38 = "abc112233445566xyz";
// Output: {1=2,2=2,3=2,4=2,5=2,6=2}
        Object collect = q38.chars().mapToObj(c -> (char) c).filter(Character::isDigit)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

// 39. Reverse a List
        List<Integer> q39 = List.of(100, 200, 300, 400, 500);
// Output: [500,400,300,200,100]
        List<Integer> reverseList = IntStream.range(0, q39.size()).mapToObj(i -> q39.get(q39.size() - 1 - i)).collect(Collectors.toList());
        System.out.println(reverseList);

// 40. Reverse a String
        String q40 = "developer";
// Output: repoleved
        String reverseQ40 = new StringBuffer(q40).reverse().toString();
        System.out.println(reverseQ40);

// 41. Find Most Frequent Element
        List<String> q41 = List.of("A", "B", "A", "C", "A", "B", "D");
// Output: A
        String mostFrequentEle = q41.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(i -> i.getKey())
                .get();
        System.out.println(mostFrequentEle);

// 42. Find Least Frequent Element
        List<String> q42 = List.of("A", "B", "A", "C", "A", "B", "D");
// Output: C or D
        String leastFrequentEle = q42.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .get();
        System.out.println(leastFrequentEle);

// 43. First Non-Repeated Character
        String q43 = "swiss";
// Output: w
        String firstNonRepEle = Arrays.stream(q43.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() == 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firstNonRepEle);

// 44. First Repeated Character
        String q44 = "programming";
// Output: r
        String firstRepEle = Arrays.stream(q44.split(""))
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(firstRepEle);


// 45. Check Palindrome
        String q45 = "racecar";
// Output: true
        boolean isPalindrome = IntStream.rangeClosed(1, q45.length()-1)
                .allMatch(i -> q45.charAt(i) == q45.charAt(q45.length()-i - 1));
        System.out.println(isPalindrome);

// 46. Find All Anagrams
        List<String> q46 = List.of("dusty", "study", "night", "thing", "cat");
        String target46 = "study";
// Output: [dusty, study]
        List<String> anagramWords = q46.stream()
                .filter(i -> Arrays.equals(i.chars().sorted().toArray(), target46.chars().sorted().toArray()))
                .collect(Collectors.toList());
        System.out.println(anagramWords);

// 47. Generate Fibonacci Sequence
        int q47 = 15;
// Output: [0,1,1,2,3,5,8,13,21,34,55,89,144,233,377]
        List<Integer> fibonacciSeries = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]})
                .limit(q47)
                .map(f -> f[0])
                .collect(Collectors.toList());
        System.out.println(fibonacciSeries);

// 48. Generate Random Numbers
        int q48 = 20;
// Output: Any 20 random integers
        List<Integer> randomEle = Stream.generate(() -> new Random().nextInt(500)).limit(10).collect(Collectors.toList());
        System.out.println(randomEle);

// 49. Flatten Nested List
        List<List<Integer>> q49 = List.of(List.of(10, 20), List.of(30, 40), List.of(50, 60));
// Output: [10,20,30,40,50,60]
        List<Integer> flattenList = q49.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flattenList);

// 50. Sum of Even Numbers in Nested List
        List<List<Integer>> q50 = List.of(List.of(11, 12, 13), List.of(14, 15, 16), List.of(17, 18, 19));
// Output: 60
        Integer sumOfEvenNum = q50.stream().flatMap(List::stream).filter(i -> i % 2 == 0).collect(Collectors.summingInt(Integer::intValue));
        System.out.println(sumOfEvenNum);

        // 51. Sum of Odd Numbers in Nested List
        List<List<Integer>> q51 = List.of(List.of(11, 12, 13), List.of(14, 15, 16), List.of(17, 18, 19));
// Output: 75
        Integer sumOfOddNum = q51.stream().flatMap(List::stream).filter(i -> i % 2 != 0).collect(Collectors.summingInt(Integer::intValue));
        System.out.println(sumOfOddNum);


// 52. Longest Palindrome
        List<String> q52 = List.of("madam", "racecar", "apple", "banana", "level");
// Output: racecar
        String longestPlaindrome = q52.stream()
                .filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .max(Comparator.comparing(String::length))
                .get();
        System.out.println(longestPlaindrome);

// 53. Shortest Palindrome
        List<String> q53 = List.of("madam", "racecar", "apple", "banana", "level");
// Output: level
        String shortesPlaindrome = q53.stream()
                .filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .min(Comparator.comparing(String::length))
                .get();
        System.out.println(shortesPlaindrome);

// 54. Longest Word in String
        String q54 = "java springboot microservices kafka";
// Output: microservices
        String longestString = Arrays.stream(q54.split(" "))
                .sorted(Comparator.comparing(String::length).reversed())
                .findFirst()
                .get();
        System.out.println(longestString);

// 55. Shortest Word in String
        String q55 = "java springboot microservices kafka";
// Output: java
        String shortestWord = Arrays.stream(q55.split(" "))
                .sorted(Comparator.comparing(String::length))
                .findFirst()
                .get();
        System.out.println(shortestWord);

// 56. Count Number of Words
        String q56 = "java springboot microservices kafka";
// Output: 4
        long countOfWords = Arrays.stream(q56.split(" "))
                .count();
        System.out.println(countOfWords);

// 57. Count Number of Lines in File
        Path q57 = Paths.get("employees.txt");
// Output: 15

// 58. Count Characters in File
        Path q58 = Paths.get("employees.txt");
// Output: 420

// 59. Count Words in File
        Path q59 = Paths.get("employees.txt");
// Output: 78

// 60. Count Unique Words in File
        Path q60 = Paths.get("employees.txt");
// Output: 42

// 61. Process CSV and Calculate Average Salary by Department
        Path q61 = Paths.get("employees.csv");
/*
Employee,Department,Salary
John,IT,70000
Emma,HR,50000
David,IT,90000
Sophia,HR,60000
*/
// Output: {IT=80000.0, HR=55000.0}

// 62. Filter Employees with Salary > 60000 and Group by Department
        List<Employee> q62 = List.of(new Employee("John", "IT", 70000), new Employee("Emma", "HR", 50000), new Employee("David", "IT", 90000), new Employee("Sophia", "HR", 60000));
// Output: {IT=[John, David]}
        Map<String, List<Employee>> employeByDep = q62.stream()
                .filter(i -> i.getSalary() > 60000)
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(employeByDep);


// 63. Parse JSON and Filter Age > 25
        String q63 = """
                [
                 {"name":"John","age":22},
                 {"name":"Emma","age":28},
                 {"name":"David","age":35}
                ]
                """;
// Output: [Emma, David]

// 64. Combine Multiple Async Tasks
        List<Integer> q64a = List.of(10, 20, 30);
        List<Integer> q64b = List.of(40, 50, 60);
// Output: [10,20,30,40,50,60]
        List<Integer> collect2 = Stream.concat(q64a.stream(), q64b.stream()).collect(Collectors.toList());
        System.out.println(collect2);

// 65. Process Large Dataset in Parallel
        List<Integer> q65 = IntStream.rangeClosed(1, 1_000_000).boxed().collect(Collectors.toList());
// Output: 500000500000

// 66. Handle Exceptions in Streams
        List<String> q66 = List.of("10", "20", "abc", "30", "xyz", "40");
// Output: [10,20,30,40]

// 67. Calculate Statistics
        List<Integer> q67 = List.of(10, 20, 30, 40, 50);
// Output: count=5,sum=150,min=10,max=50,avg=30
        IntSummaryStatistics intSummaryStatistics = q67.stream().mapToInt(Integer::intValue).summaryStatistics();
        System.out.println(intSummaryStatistics);

// 68. Group Employees by Department and Average Salary
        List<Employee> q68 = List.of(new Employee("John", "IT", 70000), new Employee("Emma", "HR", 50000), new Employee("David", "IT", 90000), new Employee("Sophia", "HR", 60000));
// Output: {IT=80000.0, HR=55000.0}
        Map<String, Double> collect3 = q68.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(collect3);

// 69. Find Top N Highest Paid Employees
        List<Employee> q69 = List.of(new Employee("John", "IT", 70000), new Employee("Emma", "HR", 50000), new Employee("David", "IT", 90000), new Employee("Sophia", "HR", 60000));
        int topN69 = 2;
// Output: [David, John]
        List<Employee> top2HightestPaidEmloyee = q69.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(topN69)
                .collect(Collectors.toList());
        System.out.println(top2HightestPaidEmloyee);

// 70. Find Top N Frequent Words
        String q70 = "java spring java kafka spring java sql kafka java";
        int topN70 = 3;
// Output: [java, spring, kafka]
        List<String> top3Limitwords = Arrays.stream(q70.split(" "))
                .sorted(Comparator.comparing(String::length))
                .distinct()
                .filter(word -> word.length() > 3)
                .collect(Collectors.toList());
        System.out.println(top3Limitwords);


// 71. Remove Vowels from String
        String q71 = "beautiful coding";
// Output: btfl cdng
        String newWithoutVowel = q71.chars()
                .filter(i -> !"aeiou".contains(String.valueOf((char) i)))
                .mapToObj(i -> String.valueOf((char) i))
                .collect(Collectors.joining());
        System.out.println(newWithoutVowel);





// 72. Remove Consonants from String
        String q72 = "beautiful coding";
// Output: eauiuoi
        String collect4 = q72.chars()
                .filter(word -> "aeiou".contains(String.valueOf((char) word)))
                .mapToObj(word -> String.valueOf((char) word))
                .collect(Collectors.joining());
        System.out.println(collect4);

// 73. Remove Digits from String
        String q73 = "java17 spring6 boot3";
// Output: java spring boot
        String collect5 = q73.chars()
                .filter(i -> !Character.isDigit(i))
                .mapToObj(word -> String.valueOf((char) word))
                .collect(Collectors.joining());
        System.out.println(collect5);

// 74. Remove Special Characters
        String q74 = "java@17#spring$boot!";
// Output: java17springboot
        String collect6 = q74.chars()
                .filter(i -> Character.isLetterOrDigit(i) || Character.isWhitespace(i))
                .mapToObj(i -> String.valueOf((char) i))
                .collect(Collectors.joining());
        System.out.println(collect6);


// 75. Extract Digits and Sum
        String q75 = "order123 amount456 tax789";
// Output: 45
// (1+2+3+4+5+6+7+8+9)
        int sumOfExtractedDigits = q75.chars().filter(i -> Character.isDigit(i))
                .mapToObj(i -> String.valueOf((char) i))
                .mapToInt(Integer::parseInt)
                .sum();
        System.out.println(sumOfExtractedDigits);


        // 76. Count Word Occurrences
        String q76 = "java spring java kafka spring java";
// Output: {java=3, spring=2, kafka=1}
        Map<String, Long> collect7 = Arrays.stream(q76.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect7);

// 77. Extract Unique Words
        String q77 = "java spring java kafka spring java";
// Output: [java, spring, kafka]
        List<String> uniqueWords = Arrays.stream(q77.split(" "))
                .distinct()
                .collect(Collectors.toList());
        System.out.println(uniqueWords);

// 78. Extract Palindrome Words
        String q78 = "madam racecar apple level java civic";
// Output: [madam, racecar, level, civic]
        List<String> collect8 = Arrays.stream(q78.split(" "))
                .filter(i -> i.equals(new StringBuffer(i).reverse().toString()))
                .collect(Collectors.toList());
        System.out.println(collect8);

// 79. Extract Words Starting with 's'
        String q79 = "java spring boot kafka stream security";
// Output: [spring, stream, security]
        List<String> collect9 = Arrays.stream(q79.split(" "))
                .filter(i -> i.startsWith("s"))
                .collect(Collectors.toList());
        System.out.println(collect9);

// 80. Extract Words Ending with 'a'
        String q80 = "java spring kafka scala react";
// Output: [java, kafka, scala]
        List<String> collect10 = Arrays.stream(q80.split(" "))
                .filter(word -> word.endsWith("a"))
                .collect(Collectors.toList());
        System.out.println(collect10);

// 81. Find Standard Deviation
        List<Double> q81 = List.of(10.0, 20.0, 30.0, 40.0, 50.0);
// Output: 14.142135623730951
        double averageq = q81.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);

        double variance = q81.stream()
                .mapToDouble(i -> (int) Math.pow(i-averageq, 2))
                .average()
                .orElse(0);

        double standardDeviation = Math.sqrt(variance);
        System.out.println(standardDeviation);

// 82. Find Median
        List<Integer> q82 = List.of(7, 2, 10, 4, 15);
// Output: 7.0
        double medianAverage = q82.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println(medianAverage);

// 83. Find Mode
        List<Integer> q83 = List.of(2, 4, 4, 4, 6, 6, 8);
// Output: 4
        Integer integer = q83.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .get();
        System.out.println(integer);

// 84. Sum of Squares
        List<Integer> q84 = List.of(2, 3, 4, 5);
// Output: 54
// (4 + 9 + 16 + 25)
        Integer collect11 = q84.stream()
                .map(i -> i * i)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(collect11);

// 85. Sum of Cubes
        List<Integer> q85 = List.of(2, 3, 4, 5);
// Output: 224
// (8 + 27 + 64 + 125)
        Integer collect12 = q85.stream()
                .map(i -> i * i * i)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(collect12);

// 86. Sum of Prime Numbers
        List<Integer> q86 = List.of(2, 3, 4, 5, 6, 7, 8, 9, 10, 11);
// Output: 28
// (2+3+5+7+11)
        Integer collect13 = q86.stream()
                .filter(i -> i > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(i)).noneMatch(j -> i % j == 0))
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(collect13);


// 87. Sum of Fibonacci Numbers
        List<Integer> q87 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 21);
// Output: 53
// (1+2+3+5+8+13+21)

        List<Integer> fibonacciSeriew = Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f->f[0]).collect(Collectors.toList());
        System.out.println(fibonacciSeriew);
        Integer collect14 = q87.stream()
                .filter(fibonacciSeriew::contains)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(collect14);


// 88. Sum of Even Indexed Elements
        List<Integer> q88 = List.of(10, 20, 30, 40, 50, 60, 70, 80);
// Output: 160
// index 0+2+4+6 => 10+30+50+70
        int sumOfEvenIndex = IntStream.range(0, q88.size())
                .filter(i -> i % 2 == 0)
                .map(q88::get)
                .sum();
        System.out.println(sumOfEvenIndex);

// 89. Sum of Odd Indexed Elements
        List<Integer> q89 = List.of(10, 20, 30, 40, 50, 60, 70, 80);
// Output: 200
// index 1+3+5+7 => 20+40+60+80
        int sumOfOddIndexes = IntStream.range(0, q89.size())
                .filter(i -> i % 2 != 0)
                .map(q89::get)
                .sum();
        System.out.println(sumOfOddIndexes);

// 90. Sum of Elements Greater Than Threshold
        List<Integer> q90 = List.of(10, 20, 30, 40, 50, 60, 70);
        int threshold90 = 35;
// Output: 220
// (40+50+60+70)
        Integer collect15 = q90.stream().filter(i -> i > threshold90)
                .collect(Collectors.summingInt(Integer::intValue));
        System.out.println(collect15);

// 91. Parallel Stream Sum Large List
        List<Integer> q91 = IntStream.rangeClosed(1, 1_000_000).boxed().collect(Collectors.toList());
// Output: 500000500000

        long sumOfLargerBumber = q91.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        System.out.println(sumOfLargerBumber);

// 92. Parallel Stream Sum
        List<Integer> q92 = List.of(100, 200, 300, 400, 500);
// Output: 1500
        int sumofparallelStream = q92.parallelStream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sumofparallelStream);

// 93. Parallel Stream Max
        List<Integer> q93 = List.of(45, 67, 12, 99, 23, 88);
// Output: 99
        Integer maxParalle = q93.stream().max(Comparator.naturalOrder()).get();
        System.out.println(maxParalle);

// 94. Parallel Stream Min
        List<Integer> q94 = List.of(45, 67, 12, 99, 23, 88);
// Output: 12
        Integer minParallel = q94.parallelStream()
                .min(Comparator.naturalOrder())
                .get();
        System.out.println(minParallel);

// 95. Parallel Stream Sort
        List<Integer> q95 = List.of(45, 67, 12, 99, 23, 88);
// Output: [12,23,45,67,88,99]
        List<Integer> collect16 = q95.parallelStream().sorted().collect(Collectors.toList());
        System.out.println(collect16);

// 96. Parallel Stream Filter Strings
        List<String> q96 = List.of("java", "microservices", "spring", "api", "security", "kafka");
// Output: [microservices, spring, security, kafka]
// (length > 5)
        List<String> collect17 = q96.parallelStream()
                .filter(i -> i.length() > 5)
                .collect(Collectors.toList());
        System.out.println(collect17);

// 97. Parallel Stream Count Occurrences
        List<String> q97 = List.of("java", "spring", "java", "kafka", "spring", "java");
// Output: {java=3, spring=2, kafka=1}
        Map<String, Long> collect18 = q97.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect18);

// 98. Parallel Stream Group Employees
        List<Employee> q98 = List.of(new Employee("John", "IT", 70000), new Employee("Emma", "HR", 50000), new Employee("David", "IT", 90000), new Employee("Sophia", "HR", 60000), new Employee("James", "Finance", 80000));
// Output:
// {
//   IT=[John, David],
//   HR=[Emma, Sophia],
//   Finance=[James]
        Map<String, List<Employee>> collect19 = q98.parallelStream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(collect19);
// }

// 99. Merge Two Lists Using Parallel Streams
        List<Integer> q99a = List.of(10, 20, 30);
        List<Integer> q99b = List.of(40, 50, 60);
// Output: [10,20,30,40,50,60]
        List<Integer> collect20 = Stream.concat(q99a.parallelStream(), q99b.parallelStream()).collect(Collectors.toList());
        System.out.println(collect20);
// 100. Find Intersection Using Parallel Streams
        List<Integer> q100a = List.of(1, 2, 3, 4, 5, 6, 7);
        List<Integer> q100b = List.of(5, 6, 7, 8, 9, 10);
// Output: [5,6,7]
        List<Integer> collect21 = q100a.parallelStream().filter(q100b::contains).collect(Collectors.toList());
        System.out.println(collect21);
    }


}
