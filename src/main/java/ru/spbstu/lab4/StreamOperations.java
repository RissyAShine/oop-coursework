package ru.spbstu.lab4;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamOperations {

    public double average(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElseThrow(NoSuchElementException::new);
    }

    public List<String> transformStrings(List<String> strings) {
        return strings.stream()
                .map(value -> "_new_" + value.toUpperCase(Locale.ROOT))
                .toList();
    }

    public List<Integer> uniqueSquares(List<Integer> numbers) {
        Map<Integer, Long> frequencies = numbers.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return numbers.stream()
                .filter(number -> frequencies.get(number) == 1)
                .map(number -> number * number)
                .toList();
    }

    public <T> T lastElement(Collection<T> collection) {
        return collection.stream()
                .reduce((first, second) -> second)
                .orElseThrow(NoSuchElementException::new);
    }

    public int sumEven(int[] numbers) {
        return Arrays.stream(numbers)
                .filter(number -> number % 2 == 0)
                .sum();
    }

    public Map<Character, String> stringsToMap(List<String> strings) {
        return strings.stream()
                .collect(Collectors.toMap(
                        value -> value.charAt(0),
                        value -> value.substring(1),
                        (first, second) -> second
                ));
    }
}