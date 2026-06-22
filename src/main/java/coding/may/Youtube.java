package coding.may;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Youtube {
    public static void main(String[] args) {

        List<Integer> number = List.of(1, 2, 3, 4, 5, 6, 2, 4, 9);
//        Output:   [2,4]

        Set<Integer> uniqueSet = new HashSet<>();
        Set<Integer> duplicateSet = number.stream().filter(i->!uniqueSet.add(i)).collect(Collectors.toSet());
        System.out.println(duplicateSet);

        Set<Integer> integerSet = number.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(i -> i.getValue() > 1)
                .map(i -> i.getKey())
                .collect(Collectors.toSet());

        System.out.println(integerSet);

    }
}
