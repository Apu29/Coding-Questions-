import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Coding {
    public static void main(String[] args) {
        //		Given an input string s, reverse the order of the words.
        //		Note that s may contain leading or trailing spaces or multiple spaces between two words.
        //		The returned string should only have a single space separating the words.
        //		Do not include any extra spaces.
        //		Input: s = "the  sky is blue";
        //		Output: "blue is sky the"

        String s = "the  sky is blue";
        String ss = Arrays.stream(s.trim().split("\\s+"))
                .reduce((a,b)->b+" "+a).orElse("");
        System.out.println(ss);


       // Java code to print only those string whose frequency of appearence is even number of times
        String [] str1 = {"tgr","tgr","abc","xyz","abc","tgr","xyz"};

        Map<String,Long> str1Map = Stream.of(str1).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        List<String> list =   str1Map.entrySet().stream().filter(i->i.getValue()%2==0).map(i->i.getKey()).collect(Collectors.toList());

        System.out.println(str1Map);
        System.out.println(list);
    }
}
