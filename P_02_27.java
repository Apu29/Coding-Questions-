import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class P_02_27 {
    public static void main(String[] args) {

        List<Integer> integerList = Arrays.asList(42, 17, 89, 23, 56, 42, 91, 8, 17, 64, 33, 77, 56, 12, 89, 5, 23, 64);
        Map<Boolean,List<Integer>> integerListMap = integerList.stream().sorted().collect(Collectors.partitioningBy(i->i%2==0));
        System.out.println("Even Number : ");
        integerListMap.get(true).forEach(System.out::println);
        System.out.println("Odd Number : ");
        integerListMap.get(false).forEach(System.out::println);


        List<Integer> oddEle = Arrays.asList(3,5,7,9,13);
        boolean isALlOdd = oddEle.stream().allMatch(i->i%2!=0);
        if(isALlOdd){
            System.out.println("Contains all Odd Elements");
        }else{
            System.out.println("Contains Even & Odd Elements");
        }

        System.out.println("Remove duplicate elements from a list");
        integerList.stream().sorted().distinct().forEach(System.out::println);

        String inputString = "Strength grows in the moments you think you can’t go on but you keep going";
        Map<Character,Long> inputStringMap = inputString.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(inputStringMap);

        List<String> brandNames = Arrays.asList("7Eleven", "Nike", "Adidas", "Pepsi", "CocaCola", "Apple", "Samsung", "3M", "Sony", "Dell", "Nike", "Tesla", "Microsoft", "Nike", "Intel", "Oracle", "2Go", "Amazon");
        Map<String,Long> brandNamesMap = brandNames.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(brandNamesMap);

        List<Double> decimalList = Arrays.asList(12.5, 43.7, 89.2, 56.8, 77.1, 34.9, 65.3, 28.4, 92.6, 11.1, 49.5, 73.2, 8.9, 61.7, 25.4, 38.6);
        decimalList.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        String joinedBrandList = brandNames.stream().distinct().collect(Collectors.joining(",","[","]"));
        String joinedInputString = Stream.of(inputString.split(" ")).collect(Collectors.joining(",","[","]"));

        System.out.println(joinedBrandList);
        System.out.println(joinedInputString);

        System.out.println("Print numbers that are multiples of 5");
        integerList.stream().filter(i->i%5==0).forEach(System.out::println);

        String g = "Geetika";
        boolean isVowelpresent = g.chars().mapToObj(c->(char)c).anyMatch(i->"aeiou".indexOf(i)!=-1);
        if(isVowelpresent){
            System.out.println("Vowel is present");
            Map<Character,Long> isVowelpresentMap = g.chars().mapToObj(c->(char)c).filter(i->"aeiou".indexOf(i)!=-1).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
            long count = isVowelpresentMap.values().stream().mapToLong(Long::longValue).sum();
            System.out.println(isVowelpresentMap);
            System.out.println(count);
        }else{
            System.out.println("Vowel is not present");
        }

        int minValueFromList = integerList.stream().min(Comparator.naturalOrder()).get();
        int maxValueFromList = integerList.stream().max(Comparator.naturalOrder()).get();
        System.out.println("minValueFromList : "+minValueFromList);
        System.out.println("maxValueFromList : "+maxValueFromList);

        List<Number> mergedList = Stream.concat(integerList.stream(),decimalList.stream()).sorted(Comparator.comparingDouble(Number::doubleValue)).distinct().collect(Collectors.toList());
        System.out.println(mergedList);

        System.out.println("three minimum numbers");
        integerList.stream().sorted().distinct().limit(3).forEach(System.out::println);
        System.out.println("three maximum numbers");
        integerList.stream().sorted(Comparator.reverseOrder()).distinct().limit(3).forEach(System.out::println);

        String s1="Tones";
        String s2="Stone";
        s1=Stream.of(s1.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        s2=Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());
        if(s1.equals(s2)){
            System.out.println("two strings are anagrams");
        }else{
            System.out.println("two strings are not anagrams");
        }

        int h = 1646;
        int sumOfAllDigitsOfNumber = Stream.of(String.valueOf(h).split("")).collect(Collectors.summingInt(Integer::parseInt));
        System.out.println("sumOfAllDigitsOfNumber : "+sumOfAllDigitsOfNumber);


        int r = 7;
        int factorialOfInt = IntStream.rangeClosed(1,r).reduce(1,(a,b)->a*b);
        System.out.println("factorialOfInt : "+factorialOfInt);

        int secondLargestNum = integerList.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().get();
        System.out.println("secondLargestNum : "+secondLargestNum);

        System.out.println("list of strings by increasing length ");
        brandNames.stream().sorted(Comparator.comparing(String::length)).distinct().forEach(System.out::println);

        int sumOfAllEle = integerList.stream().mapToInt(Integer::intValue).sum();
        double averageOfAllEle =integerList.stream().mapToDouble(Integer::intValue).average().orElse(0);
        System.out.println("sumOfAllEle : "+sumOfAllEle);
        System.out.println("averageOfAllEle : "+averageOfAllEle);

        System.out.println("common elements between two arrays ");
        mergedList.stream().filter(integerList::contains).forEach(System.out::println);

        String revInputStr = Stream.of(inputString.split(" ")).map(j->new StringBuffer(j).reverse()).collect(Collectors.joining(" "));
        System.out.println(revInputStr);

        List<StringBuffer> revBrandNames = brandNames.stream().distinct().map(word->new StringBuffer(word).reverse()).collect(Collectors.toList());
        System.out.println(revBrandNames);

        String revG = g.chars().mapToObj(c->(char)c).collect(StringBuilder::new,(a,b)->a.insert(0,b),StringBuilder::append).toString();
        System.out.println(revG);

        int sumOfNaturalNum = IntStream.rangeClosed(1,10).sum();
        System.out.println("sumOfNaturalNum : "+sumOfNaturalNum);

        List<Integer> numList =Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> revNumList = IntStream.range(0,numList.size()).mapToObj(i->numList.get(numList.size()-1-i)).collect(Collectors.toList());
        System.out.println(revNumList);

        System.out.println("first 10 even numbers");
        IntStream.rangeClosed(1,10).map(i->i*2).forEach(System.out::println);

        java.util.Map.Entry<String,Long> mostRepEle = brandNamesMap.entrySet().stream().max(Map.Entry.comparingByValue()).get();
        System.out.println("mostRepEle "+mostRepEle);

        String j = "Radar";
        boolean isItPalindrome = IntStream.rangeClosed(1,j.length()/2).noneMatch(i->j.charAt(i)!=j.charAt(j.length()-i-1));
        if(isItPalindrome){
            System.out.println("string is a palindrome");
        }else{
            System.out.println("string is not palindrome");
        }

        boolean isItPrime = r>1&&IntStream.rangeClosed(2,(int)Math.sqrt(r)).noneMatch(i->i%r==0);
        if(isItPrime){
            System.out.println("number is prime");
        }else{
            System.out.println("number is not prime");
        }

        System.out.println("strings in a list that start with a number");
        brandNames.stream().filter(i->Character.isDigit(i.charAt(0))).forEach(System.out::println);

        Set<Integer> uniqueInt = new HashSet<>();
        Set<Integer> duplicateInt = integerList.stream().filter(i->!uniqueInt.add(i)).collect(Collectors.toSet());
        System.out.println("duplicateInt : "+duplicateInt);

        String inpStr = "Clarity comes not from knowing everything, but from daring to face the unknown".replaceAll("\\s+","").toLowerCase();
        Set<String> uniqueStr = new HashSet<>();
        Set<String> duplicateStr = Stream.of(inpStr.split("")).filter(i->!uniqueStr.add(i)).collect(Collectors.toSet());
        System.out.println("duplicateStr : "+duplicateStr);

        Map<String,Long> inpStrMap =Stream.of(inpStr.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        System.out.println(inpStrMap);

        String firstRepChar = inpStrMap.entrySet().stream().filter(i->i.getValue()>1).map(i->i.getKey()).findFirst().get();
        System.out.println("firstRepChar : "+firstRepChar);

        String firstNonRepChar = inpStrMap.entrySet().stream().filter(i->i.getValue()==1).map(i->i.getKey()).findFirst().get();
        System.out.println("firstNonRepChar : "+firstNonRepChar);

        System.out.println("Fibonacci series");
        Stream.iterate(new int[]{0,1},f->new int[]{f[1],f[1]+f[0]}).limit(10).map(f->f[0]).forEach(System.out::println);

        System.out.println("first 10 odd numbers");
        Stream.iterate(new int[]{1,3},f->new int[]{f[1],f[1]+2}).limit(10).map(f->f[0]).forEach(System.out::println);

        int lastEle = numList.stream().skip(numList.size()-1).findFirst().get();
        System.out.println("lastEle "+lastEle);

        LocalDate birthday = LocalDate.of(1995,12,29);
        LocalDate today = LocalDate.now();
        Period period = Period.between(birthday,today);
        System.out.println(period.getYears()+" years "+period.getMonths()+" months");

        List<LocalDate> dates = Arrays.asList(LocalDate.of(1995,12,29),LocalDate.of(1995,11,18));
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        dates.stream().map(d->d.format(formatter)).forEach(System.out::println);

        String q = "Apoorva";
        String w = q;
        q="Geetika";
        System.out.println(q==w);
        System.out.println(q);
        System.out.println(w);

    }
}
