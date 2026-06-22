package coding.may;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentMap;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Practise_19 {


    public static void main(String[] args) throws Exception {

        // 1. Find the Sum of All Elements in a List
        List<Integer> q1 = List.of(1, 2, 3, 4, 5);
        // Output: 15
        int sum = q1.stream().mapToInt(Integer::intValue).sum();
        System.out.println(sum);


        // 2. Find the Product of All Elements in a List
        List<Integer> q2 = List.of(1, 2, 3, 4, 5);
        // Output: 120
        int productOfAll = q2.stream().reduce(1, (a, b) -> a * b);
        System.out.println(productOfAll);

        // 3. Find the Average of All Elements in a List
        List<Integer> q3 = List.of(1, 2, 3, 4, 5);
        // Output: 3.0
        Double average = q3.stream().mapToDouble(Integer::doubleValue).average().orElse(0.0);
        System.out.println(average);

        DoubleSummaryStatistics doubleSummaryStatistics = q3.stream().mapToDouble(Integer::doubleValue).summaryStatistics();
        double average1 = doubleSummaryStatistics.getAverage();
        System.out.println(average1);

        // 4. Find the Maximum Element in a List
        List<Integer> q4 = List.of(1, 2, 3, 4, 5);
        // Output: 5
        IntSummaryStatistics intSummaryStatistics = q4.stream().mapToInt(Integer::intValue).summaryStatistics();
        int max = intSummaryStatistics.getMax();
        System.out.println(max);

        // 5. Find the Minimum Element in a List
        List<Integer> q5 = List.of(1, 2, 3, 4, 5);
        // Output: 1
        Integer minimumGet = q5.stream().min(Comparator.naturalOrder()).get();
        System.out.println(minimumGet);

        // 6. Count the Number of Elements in a List
        List<Integer> q6 = List.of(1, 2, 3, 4, 5);
        // Output: 5
        long countOfnumberInList = q6.stream().count();
        System.out.println(countOfnumberInList);

        // 7. Check if a List Contains a Specific Element
        List<Integer> q7 = List.of(1, 2, 3, 4, 5);
        int target7 = 3;
        // Output: true
        boolean contains = q7.stream().anyMatch(i -> i == target7);
        if (contains) {
            System.out.println("Element is present");
        } else {
            System.out.println("Element is not present ");
        }

        // 8. Filter Out Even Numbers from a List
        List<Integer> q8 = List.of(1, 2, 3, 4, 5);
        // Output: [2, 4]
        List<Integer> evenNumList = q8.stream().filter(i -> i % 2 == 0).collect(Collectors.toList());
        System.out.println(evenNumList);

        // 9. Filter Out Odd Numbers from a List
        List<Integer> q9 = List.of(1, 2, 3, 4, 5);
        // Output: [1, 3, 5]
        List<Integer> oddNumList = q9.stream().filter(i -> i % 2 != 0).collect(Collectors.toList());
        System.out.println(oddNumList);

        // 10. Convert a List of Strings to Uppercase
        List<String> q10 = List.of("hello", "world");
        // Output: [HELLO, WORLD]
        List<String> upperCaseList = q10.stream().map(word -> word.toUpperCase()).collect(Collectors.toList());
        System.out.println(upperCaseList);

        // 11. Convert a List of Integers to Their Squares
        List<Integer> q11 = List.of(1, 2, 3, 4, 5);
        // Output: [1, 4, 9, 16, 25]
        List<Integer> squareList = q11.stream().map(i -> i * i).collect(Collectors.toList());
        System.out.println(squareList);

        // 12. Find the First Element in a List
        List<Integer> q12 = List.of(1, 2, 3, 4, 5);
        // Output: 1
        Integer findFirstEle = q12.stream().findFirst().get();
        System.out.println(findFirstEle);

        // 13. Find the Last Element in a List
        List<Integer> q13 = List.of(1, 2, 3, 4, 5);
        // Output: 5
        Integer findLastEle = q13.stream().skip(q13.size() - 1).findFirst().get();
        Integer lastEle = q13.stream().reduce((a, b) -> b).get();
        System.out.println(findLastEle);
        System.out.println(lastEle);

        // 14. Check if All Elements are Even
        List<Integer> q14 = List.of(1, 2, 3, 4, 5);
        // Output: false
        boolean ifAllEleAreEven = q14.stream().allMatch(i -> i % 2 == 0);
        if (ifAllEleAreEven) {
            System.out.println("true - contains all ele ");
        } else {
            System.out.println("false - contains odd even ele ");
        }

        // 15. Check if Any Element is Even
        List<Integer> q15 = List.of(1, 2, 3, 4, 5);
        // Output: true
        boolean ifAnyEleIsEven = q15.stream().anyMatch(i -> i % 2 == 0);
        if (ifAnyEleIsEven) {
            System.out.println("true - some elements are even");
        } else {
            System.out.println(" false - all elements are odd");
        }

        // 16. Remove Duplicate Elements
        List<Integer> q16 = List.of(1, 2, 2, 3, 4, 4, 5);
        // Output: [1, 2, 3, 4, 5]
        List<Integer> distinctEle = q16.stream().distinct().collect(Collectors.toList());
        System.out.println(distinctEle);

        // 17. Sort Integers in Ascending Order
        List<Integer> q17 = List.of(5, 3, 1, 4, 2);
        // Output: [1, 2, 3, 4, 5]
        List<Integer> ascendingOrderList = q17.stream().sorted().collect(Collectors.toList());
        System.out.println(ascendingOrderList);

        // 18. Sort Integers in Descending Order
        List<Integer> q18 = List.of(5, 3, 1, 4, 2);
        // Output: [5, 4, 3, 2, 1]
        List<Integer> descendingOrderList = q18.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
        System.out.println(descendingOrderList);

        // 19. Sort Strings Alphabetically
        List<String> q19 = List.of("banana", "apple", "cherry");
        // Output: [apple, banana, cherry]
        List<String> sortAlphabetically = q19.stream().sorted().collect(Collectors.toList());
        System.out.println(sortAlphabetically);

        // 20. Sort Strings by Length
        List<String> q20 = List.of("apple", "banana", "kiwi");
        // Output: [kiwi, apple, banana]
        final List<String> stringStream = q20.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList());
        System.out.println(stringStream);

        // 21. Find Sum of Digits
        int q21 = 12345;
        // Output: 15
        final Integer sumOfDigits = Stream.of(String.valueOf(q21).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println(sumOfDigits);

        // 22. Find Factorial
        int q22 = 5;
        // Output: 120
        final int factorial = IntStream.rangeClosed(1, q22).reduce(1, (a, b) -> a * b);
        System.out.println(factorial);

        // 23. Find Second Largest Element
        List<Integer> q23 = List.of(1, 2, 3, 4, 5);
        // Output: 4
        final Integer secondLargestNUm = q23.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
        System.out.println(secondLargestNUm);


        // 24. Find Second Smallest Element
        List<Integer> q24 = List.of(1, 2, 3, 4, 5);
        // Output: 2
        final Integer secondSmallestNum = q24.stream().sorted().distinct().skip(1).findFirst().get();
        System.out.println(secondSmallestNum);


        // 25. Find Longest String
        List<String> q25 = List.of("apple", "banana", "kiwi");
        // Output: banana
        final String longestString = q25.stream().sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestString);


        // 26. Find Shortest String
        List<String> q26 = List.of("apple", "banana", "kiwi");
        // Output: kiwi
        final String firstShortestString = q26.stream().sorted(Comparator.comparing(String::length)).findFirst().get();
        System.out.println(firstShortestString);


        // 27. Group Strings by Length
        List<String> q27 = List.of("apple", "banana", "kiwi");
        // Output: {4=[kiwi], 5=[apple], 6=[banana]}
        final Map<Integer, List<String>> groupByLength = q27.stream().collect(Collectors.groupingBy(String::length));
        System.out.println(groupByLength);

        // 28. Group Objects by Age

        class Person {
            String name;
            int age;
            // Constructor, getters, and setters

            public Person(String name, int age) {
                this.name = name;
                this.age = age;
            }

            public String getName() {
                return name;
            }

            public void setName(String name) {
                this.name = name;
            }

            public int getAge() {
                return age;
            }

            public void setAge(int age) {
                this.age = age;
            }

            @Override
            public String toString() {
                return "Person{" +
                        "name='" + name + '\'' +
                        ", age=" + age +
                        '}';
            }
        }
        List<Person> q28 = List.of(
                new Person("Alice", 25),
                new Person("Bob", 30),
                new Person("Charlie", 25)
        );
        // Output: {25=[Alice, Charlie], 30=[Bob]}
        Map<Integer, List<Person>> byAgeCollection = q28.stream()
                .collect(Collectors.groupingBy(Person::getAge));
        System.out.println(byAgeCollection);

        // 29. Partition Even and Odd Numbers
        List<Integer> q29 = List.of(1, 2, 3, 4, 5);
        // Output: {false=[1,3,5], true=[2,4]}
        Map<Boolean, List<Integer>> evenOddMap = q29.stream().collect(Collectors.partitioningBy(i -> i % 2 == 0));
        System.out.println("Even :" + evenOddMap.get(true));
        System.out.println("Odd : " + evenOddMap.get(false));

        // 30. Merge Two Lists
        List<Integer> q30a = List.of(1, 2, 3);
        List<Integer> q30b = List.of(4, 5, 6);
        // Output: [1,2,3,4,5,6]
        List<Integer> mergedList = Stream.concat(q30a.stream(), q30b.stream()).sorted().collect(Collectors.toList());
        System.out.println(mergedList);

        // 31. Find Intersection of Two Lists
        List<Integer> q31a = List.of(1, 2, 3, 4);
        List<Integer> q31b = List.of(3, 4, 5, 6);
        // Output: [3,4]
        List<Integer> intersectipnOfTwoList = q31a.stream().filter(i -> q31b.stream().anyMatch(j -> i == j)).collect(Collectors.toList());
        System.out.println(intersectipnOfTwoList);

        // 32. Find Union of Two Lists
        List<Integer> q32a = List.of(1, 2, 3);
        List<Integer> q32b = List.of(3, 4, 5);
        // Output: [1,2,3,4,5]
        List<Integer> unionOfList = Stream.concat(q32a.stream(), q32b.stream()).sorted().distinct().collect(Collectors.toList());
        System.out.println(unionOfList);

        // 33. Find Difference Between Two Lists
        List<Integer> q33a = List.of(1, 2, 3, 4);
        List<Integer> q33b = List.of(3, 4, 5, 6);
        // Output: [1,2]
        List<Integer> differenceBetween = q33a.stream().filter(i -> !q33b.contains(i)).collect(Collectors.toList());
        System.out.println(differenceBetween);

        // 34. Count Occurrences of Elements
        List<String> q34 = List.of("apple", "banana", "apple", "orange");
        // Output: {orange=1, banana=1, apple=2}
        Map<String, Long> occurenceCount = q34.stream().collect(Collectors.groupingBy(s -> s, Collectors.counting()));
        System.out.println(occurenceCount);

        // 35. Count Occurrences of Characters
        String q35 = "hello";
        // Output: {h=1, e=1, l=2, o=1}
        Map<Character, Long> charCOuntOccurence = q35.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        Map<String, Long> occurenceCountChar = Stream.of(q35.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(occurenceCountChar);
        System.out.println(charCOuntOccurence);

        // 36. Count Occurrences of Words
        String q36 = "hello world hello";
        // Output: {hello=2, world=1}
        Map<String, Long> occurenceCountword = Stream.of(q36.split(" ")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        Map<String, Long> wordCountOccurence = Arrays.stream(q36.split(" ")).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(occurenceCountword);
        System.out.println(occurenceCountword);

        // 37. Count Occurrences of Vowels
        String q37 = "hello world".replaceAll("\\s+", "");
        // Output: {e=1, o=2}
        final Map<Character, Long> vowelsCountOccurence = q37.chars().mapToObj(c -> (char) c).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        final Map<String, Long> vowelsOccurence = Stream.of(q37.split("")).filter(i -> "aeiou".indexOf(i) != -1).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(vowelsOccurence);
        System.out.println(vowelsCountOccurence);

        // 38. Count Occurrences of Digits
        String q38 = "hello 123 world 456".replaceAll("\\s+", "");
        // Output: {1=1,2=1,3=1,4=1,5=1,6=1}
        final Map<Character, Long> digitCountOccurence = q38.chars().mapToObj(c -> (char) c).filter(Character::isDigit).collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        Map<String, Long> digitOccurence = Stream.of(q38.split("")).filter(i -> Character.isDigit(i.charAt(0)))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(digitOccurence);
        System.out.println(digitCountOccurence);

        // 39. Reverse a List
        List<Integer> q39 = List.of(1, 2, 3, 4, 5);
        // Output: [5,4,3,2,1]
        List<Integer> reverseQ39 = IntStream.range(0, q39.size()).mapToObj(i -> q39.get(q39.size() - 1 - i)).collect(Collectors.toList());
        System.out.println(reverseQ39);

        // 40. Reverse a String
        String q40 = "hello";
        // Output: olleh
        String q40Reve = new StringBuffer(q40).reverse().toString();
        String sq40Reve = Stream.of(q40.split("")).collect(StringBuilder::new, (a, b) -> a.insert(0, b), StringBuilder::append).toString();
        System.out.println(q40Reve);
        System.out.println(sq40Reve);

        // 41. Find Most Frequent Element
        List<String> q41 = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        // Output: apple
        final Map.Entry<String, Long> mostRepEle = q41.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get();
        System.out.println(mostRepEle);

        // 42. Find Least Frequent Element
        List<String> q42 = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        // Output: orange
        final Map.Entry<String, Long> leastFrequentEle = q42.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .get();
        System.out.println(leastFrequentEle);

        // 43. First Non-Repeated Character
        String q43 = "hello";
        // Output: h
        final Character characterNonRep = q43.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() == 1)
                .map(i -> i.getKey())
                .findFirst()
                .get();
        System.out.println(characterNonRep);

        // 44. First Repeated Character
        String q44 = "hello";
        // Output: l
        final Character characterFirstRep = q44.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .findFirst().get();
        System.out.println(characterFirstRep);

        // 45. Check Palindrome
        String q45 = "Madam";
        // Output: true
        boolean isPalindrome = IntStream.rangeClosed(1, q45.length() / 2)
                .noneMatch(i -> q45.charAt(i) != q45.charAt(q45.length() - i - 1));
        if (isPalindrome) {
            System.out.println("isPalindrome");
        } else {
            System.out.println("is not Palindrome");
        }

        // 46. Find All Anagrams
        List<String> q46 = List.of("listen", "silent", "enlist", "google", "inlets");
        String target46 = "silent";
        // Output: [silent, enlist, inlets]
        List<String> anagarmWords = q46.stream()
                .filter(word -> Arrays.equals(word.chars().sorted().toArray(), target46.chars().sorted().toArray()))
                .collect(Collectors.toList());
        System.out.println(anagarmWords);


        // 47. Generate Fibonacci Sequence
        int q47 = 10;
        // Output: 0 1 1 2 3 5 8 13 21 34

        Stream.iterate(new int[]{0, 1}, f -> new int[]{f[1], f[1] + f[0]}).limit(10).map(f -> f[0]).forEach(System.out::println);

        // 48. Generate Random Numbers
        int q48 = 10;
        // Output: Random numbers list
        List<Integer> randomEle = Stream.generate(() -> new Random().nextInt(100))
                .limit(10)
                .collect(Collectors.toList());
        System.out.println(randomEle);

        // 49. Flatten Nested List
        List<List<Integer>> q49 = List.of(
                List.of(1, 2, 3),
                List.of(4, 5, 6),
                List.of(7, 8, 9)
        );
        // Output: [1,2,3,4,5,6,7,8,9]
        List<Integer> flattenNestedList = q49.stream().flatMap(List::stream).collect(Collectors.toList());
        System.out.println(flattenNestedList);

        // 50. Sum of Even Numbers in Nested List
        List<List<Integer>> q50 = q49;
        // Output: 20
        int sumOfEvenNum = q49.stream().flatMap(List::stream).filter(i -> i % 2 == 0).mapToInt(Integer::intValue).sum();
        System.out.println(sumOfEvenNum);

        // 51. Sum of Odd Numbers in Nested List
        List<List<Integer>> q51 = q49;
        // Output: 25
        int sumOfOddNum = q49.stream().flatMap(List::stream).filter(i -> i % 2 != 0).mapToInt(Integer::intValue).sum();
        System.out.println(sumOfOddNum);

        // 52. Longest Palindrome
        List<String> q52 = List.of("madam", "racecar", "apple", "banana", "level");
        // Output: racecar
        String longestPalindrome = q52.stream()
                .filter(word -> word.equals(new StringBuilder(word).reverse().toString()))
                .max(Comparator.comparingInt(String::length))
                .orElse("");
        System.out.println(longestPalindrome);

        // 53. Shortest Palindrome
        List<String> q53 = List.of("madam", "racecar", "apple", "banana", "level");
        // Output: madam
        String shortestPlaindrome = q53.stream()
                .filter(word -> word.equals(new StringBuilder(word).reverse().toString()))
                .min(Comparator.comparing(String::length))
                .orElse(" ");
        System.out.println(shortestPlaindrome);

        // 54. Longest Word in String
        String q54 = "hello world this is a test";
        // Output: hello
        String longestWord = Arrays.stream(q54.split(" ")).sorted(Comparator.comparing(String::length).reversed()).findFirst().get();
        System.out.println(longestWord);

        // 55. Shortest Word in String
        String q55 = "hello world this is a test";
        // Output: a
        String shortestWord = Stream.of(q55.split(" ")).sorted(Comparator.comparing(String::length)).findFirst().get();
        System.out.println(shortestWord);

        // 56. Count Number of Words
        String q56 = "hello world this is a test";
        // Output: 6
        long countOfWords = Arrays.stream(q56.split(" ")).count();
        System.out.println(countOfWords);

        // 57. Count Number of Lines in File
        Path q57 = Paths.get("sample.txt");
        // Output: 10

        // 58. Count Characters in File
        Path q58 = Paths.get("sample.txt");
        // Output: 100

        // 59. Count Words in File
        Path q59 = Paths.get("sample.txt");
        // Output: 50

        // 60. Count Unique Words in File
        Path q60 = Paths.get("sample.txt");
        // Output: 30

        System.out.println("Practice all questions by writing stream logic yourself.");



        // 61. Process CSV and Calculate Average Salary by Department
        Path q61 = Paths.get("data.csv");
// Output: {HR=50000.0, IT=60000.0, Sales=45000.0}

        // 62. Filter Employees with Salary > 50000 and Group by Department
    List<Employee> q62 = List.of(
            new Employee("Alice", "HR", 50000),
            new Employee("Bob", "IT", 60000),
            new Employee("Charlie", "IT", 70000)
    );
// Output: {IT=[Bob, Charlie]}
        Map<String, List<Employee>> collect = q62.stream().filter(i -> i.getSalary() > 50000)
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(collect);


        // 63. Parse JSON and Filter Age > 25
        String q63 = "[{\"name\":\"Alice\",\"age\":25},{\"name\":\"Bob\",\"age\":30}]";
// Output: [Bob]

        // 64. Combine Multiple Async Tasks
        List<Integer> q64a = List.of(1, 2, 3);
        List<Integer> q64b = List.of(4, 5, 6);
// Output: [1,2,3,4,5,6]

//    // 65. Process Large Dataset in Parallel
//    List<Integer> q65 = IntStream.rangeClosed(1, 1000000)
//            .boxed()
//            .collect(Collectors.toList());
//// Output: 500000500000

        // 66. Handle Exceptions in Streams
        List<String> q66 = List.of("1", "2", "three", "4");
// Output: [1,2,4]

        // 67. Calculate Statistics
        List<Integer> q67 = List.of(1, 2, 3, 4, 5);
// Output: count=5,sum=15,min=1,max=5,avg=3
        IntSummaryStatistics intSummaryStatistics1 = q67.stream()
                .mapToInt(Integer::intValue)
                .summaryStatistics();

        DoubleSummaryStatistics doubleSummaryStatistics1 = q67.stream()
                .collect(Collectors.summarizingDouble(Integer::intValue));
        System.out.println(doubleSummaryStatistics1);

        // 68. Group Employees by Department and Average Salary
    List<Employee> q68 = List.of(
            new Employee("Alice", "HR", 50000),
            new Employee("Bob", "IT", 60000),
            new Employee("Charlie", "HR", 55000)
    );
// Output: {HR=52500.0, IT=60000.0}

        Map<String, Double> empByDeptAvgSal = q68.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(empByDeptAvgSal);

        //   69. Find Top N Highest Paid Employees
    List<Employee> q69 = List.of(
            new Employee("Alice", "HR", 50000),
            new Employee("Bob", "IT", 60000),
            new Employee("Charlie", "HR", 55000)
    );
       int topN69 = 2;
// Output: [Bob, Charlie]
        List<Employee> collectHighestpaidEmployees = q69.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(topN69)
                .collect(Collectors.toList());
        System.out.println(collectHighestpaidEmployees);


        // 70. Find Top N Frequent Words
        Path q70 = Paths.get("sample.txt");
// Output: [the, and, of]

        // 71. Remove Vowels from String
        String q71 = "hello world";
// Output: hll wrld
        String newwithoutVowels = q71.chars()
                .filter(i -> !"aeiou".contains(String.valueOf((char) i)))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(newwithoutVowels);


        // 72. Remove Consonants from String
        String q72 = "hello world";
// Output: eoo
        String withoutComsonants = q72.chars()
                .filter(i -> "aeiou".contains(String.valueOf((char)i)))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(withoutComsonants);

        // 73. Remove Digits from String
        String q73 = "hello 123 world";
// Output: hello  world
        String newWord = q73.chars()
                .filter(c -> !Character.isDigit(c))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(newWord);

        // 74. Remove Special Characters
        String q74 = "hello@world!";
// Output: hello world
        String cleanWord = q74.chars()
                .filter(c -> Character.isLetterOrDigit(c) || Character.isWhitespace(c))
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());
        System.out.println(cleanWord);

        // 75. Extract Digits and Sum
        String q75 = "hello 123 world 456";
// Output: 21
        int sum1OfExtractedDigits = q75.chars()
                .filter(Character::isDigit)
                .map(Character::getNumericValue)
                .sum();
        System.out.println(sum1OfExtractedDigits);
        // 76. Count Word Occurrences
        String q76 = "hello world hello";
// Output: {hello=2, world=1}
        Map<String, Long> wordOvccurenceCount = Arrays.stream(q76.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(wordOvccurenceCount);


        // 77. Extract Unique Words
        String q77 = "hello world hello";
// Output: [hello, world]
        List<String> uniqueWords = Arrays.stream(q77.split(" "))
                .distinct()
                .collect(Collectors.toList());
        System.out.println(uniqueWords);

        // 78. Extract Palindrome Words
        String q78 = "madam racecar apple banana level";
// Output: [madam, racecar, level]
        List<String> palindromeWords = Arrays.stream(q78.split(" "))
                .filter(word -> word.equals(new StringBuffer(word).reverse().toString()))
                .collect(Collectors.toList());
        System.out.println(palindromeWords);

        // 79. Extract Words Starting with 't'
        String q79 = "hello world this is a test";
// Output: [this, test]
        List<String> wordStartingwitht = Arrays.stream(q79.split(" "))
                .filter(i -> i.startsWith("t"))
                .collect(Collectors.toList());
        System.out.println(wordStartingwitht);

        // 80. Extract Words Ending with 'd'
        String q80 = "hello world this is a test";
// Output: [world]
        List<String> wordEndingwithd = Arrays.stream(q80.split(" "))
                .filter(word -> word.endsWith("d"))
                .collect(Collectors.toList());
        System.out.println(wordEndingwithd);


        // 81. Find Standard Deviation
        List<Double> q81 = List.of(1.0, 2.0, 3.0, 4.0, 5.0);
// Output: 1.4142135623730951
        double avergaeOf = q81.stream()
                .mapToDouble(Double::doubleValue)
                .average()
                .orElse(0);
        double variance = q81.stream()
                .mapToDouble(i -> Math.pow(i-avergaeOf, 2))
                .average()
                .orElse(0);
        double standardDeviation = Math.sqrt(variance);
        System.out.println(standardDeviation);


        // 82. Find Median
        List<Integer> q82 = List.of(1, 2, 3, 4, 5);
// Output: 3.0
        double medianEle = q82.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0);
        System.out.println(medianEle);

        // 83. Find Mode
        //mode means the element that appears most in the list
        List<Integer> q83 = List.of(1, 2, 2, 3, 4, 4, 4);
// Output: 4
        Integer modeElement = q83.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(0);
        System.out.println(modeElement);

        // 84. Sum of Squares
        List<Integer> q84 = List.of(1, 2, 3, 4, 5);
// Output: 55
        int sum1OfSquares = q84.stream()
                .map(i -> i * i)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum1OfSquares);

        // 85. Sum of Cubes
        List<Integer> q85 = List.of(1, 2, 3, 4, 5);
// Output: 225
        int sum1OfCubes = q85.stream()
                .map(i -> i * i * i)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum1OfCubes);

        // 86. Sum of Prime Numbers
        List<Integer> q86 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Output: 17
        int sum1OfPrimeNumber = q86.stream()
                .filter(i -> i > 1 && IntStream.rangeClosed(2, (int) Math.sqrt(i)).noneMatch(j -> i % j == 0))
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum1OfPrimeNumber);

        // 87. Sum of Fibonacci Numbers
        List<Integer> q87 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Output: 20
        List<Integer> fibonacciNum = Stream.iterate(new int[]{1, 1}, f -> new int[]{f[1], f[0] + f[1]}).limit(10).map(f -> f[0]).collect(Collectors.toList());
        int sum1OfFibonacciNum = q87.stream()
                .filter(fibonacciNum::contains)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sum1OfFibonacciNum);

        // 88. Sum of Even Indexed Elements
        List<Integer> q88 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Output: 25
        int sum1OfEvenIndexed = IntStream.range(0, q88.size())
                .filter(i -> i % 2 == 0)
                .map(q88::get)
                .sum();
        System.out.println(sum1OfEvenIndexed);

        // 89. Sum of Odd Indexed Elements
        List<Integer> q89 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
// Output: 30
        int sum1OfOddIndexed = IntStream.range(0, q89.size())
                .filter(i -> i % 2 != 0)
                .map(q89::get)
                .sum();
        System.out.println(sum1OfOddIndexed);

        // 90. Sum of Elements Greater Than Threshold
        List<Integer> q90 = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        int threshold90 = 5;
// Output: 40
        int sumGreaterThanThresHold = q90.stream()
                .filter(i -> i > threshold90)
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sumGreaterThanThresHold);

        // 91. Parallel Stream Sum Large List
    List<Integer> q91 = IntStream.rangeClosed(1,1000000)
            .boxed()
            .collect(Collectors.toList());
    // Output: 500000500000
        long sumOfLargeNum = q91.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        System.out.println(sumOfLargeNum);

        // 92. Parallel Stream Sum
        List<Integer> q92 = List.of(1, 2, 3, 4, 5);
// Output: 15
        int sumOfAll = q92.parallelStream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sumOfAll);

        // 93. Parallel Stream Max
        List<Integer> q93 = List.of(1, 2, 3, 4, 5);
// Output: 5
        Integer maxOfNumber = q93.parallelStream()
                .max(Integer::compare)
                .orElse(0);
        System.out.println(maxOfNumber);

        // 94. Parallel Stream Min
        List<Integer> q94 = List.of(1, 2, 3, 4, 5);
// Output: 1
        Integer minNum = q94.parallelStream()
                .min(Comparator.naturalOrder())
                .orElse(0);
        System.out.println(minNum);

        // 95. Parallel Stream Sort
        List<Integer> q95 = List.of(5, 3, 1, 4, 2);
// Output: [1,2,3,4,5]
        List<Integer> sortedP = q95.parallelStream()
                .sorted()
                .collect(Collectors.toList());
        System.out.println(sortedP);


        // 96. Parallel Stream Filter Strings word length should be greater than 4
        List<String> q96 = List.of("apple", "banana", "kiwi", "mango");
// Output: [apple, banana, mango]
        List<String> greaterthan4Len = q96.parallelStream()
                .filter(word -> word.length() > 4)
                .collect(Collectors.toList());
        System.out.println(greaterthan4Len);


        // 97. Parallel Stream Count Occurrences
        List<String> q97 = List.of("apple", "banana", "apple", "orange");
// Output: {orange=1, banana=1, apple=2}
        Map<String, Long> countOcc = q97.parallelStream().collect(Collectors.groupingBy(c -> c, Collectors.counting()));
        System.out.println(countOcc);

        // 98. Parallel Stream Group Employees
    List<Employee> q98 = List.of(
            new Employee("Alice", "HR", 50000),
            new Employee("Bob", "IT", 60000),
            new Employee("Charlie", "HR", 55000)
    );
 //Output: {HR=[Alice, Charlie], IT=[Bob]}
        Map<String, List<Employee>> groupByDept = q98.parallelStream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        System.out.println(groupByDept);


        // 99. Merge Two Lists Using Parallel Streams
        List<Integer> q99a = List.of(1, 2, 3);
        List<Integer> q99b = List.of(4, 5, 6);
// Output: [1,2,3,4,5,6]
        List<Integer> mergedTwoList = Stream.concat(q99a.parallelStream(), q99b.parallelStream()).collect(Collectors.toList());
        System.out.println(mergedTwoList);

        // 100. Find Intersection Using Parallel Streams
        List<Integer> q100a = List.of(1, 2, 3, 4);
        List<Integer> q100b = List.of(3, 4, 5, 6);
// Output: [3,4]
        List<Integer> intersactionOftwoList = q100a.parallelStream()
                .filter(q100b::contains)
                .collect(Collectors.toList());
        System.out.println(intersactionOftwoList);



    }
}

