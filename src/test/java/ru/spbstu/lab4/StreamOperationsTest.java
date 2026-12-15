package ru.spbstu.lab4;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class StreamOperationsTest {

    private final StreamOperations operations = new StreamOperations();

    @Test
    void calculatesAverage() {
        assertEquals(2.5, operations.average(List.of(1, 2, 3, 4)));
    }

    @Test
    void rejectsAverageOfEmptyList() {
        assertThrows(NoSuchElementException.class, () -> operations.average(List.of()));
    }

    @Test
    void transformsStrings() {
        assertEquals(List.of("_new_APPLE", "_new_BANANA"), operations.transformStrings(List.of("apple", "Banana")));
    }

    @Test
    void transformsEmptyList() {
        assertTrue(operations.transformStrings(List.of()).isEmpty());
    }

    @Test
    void calculatesSquaresOfUniqueElements() {
        assertEquals(List.of(1, 9, 25), operations.uniqueSquares(List.of(1, 2, 2, 3, 4, 4, 5)));
    }

    @Test
    void excludesAllRepeatedElements() {
        assertTrue(operations.uniqueSquares(List.of(1, 1, 2, 2)).isEmpty());
    }

    @Test
    void calculatesSquaresOfNegativeNumbers() {
        assertEquals(List.of(9, 4), operations.uniqueSquares(List.of(-3, -2, 1, 1)));
    }

    @Test
    void returnsLastElement() {
        assertEquals("cherry", operations.lastElement(List.of("apple", "banana", "cherry")));
    }

    @Test
    void returnsLastInteger() {
        assertEquals(3, operations.lastElement(List.of(1, 2, 3)));
    }

    @Test
    void rejectsEmptyCollection() {
        assertThrows(NoSuchElementException.class, () -> operations.lastElement(List.of()));
    }

    @Test
    void sumsEvenNumbers() {
        assertEquals(12, operations.sumEven(new int[]{1, 2, 3, 4, 5, 6}));
    }

    @Test
    void returnsZeroWhenNoEvenNumbers() {
        assertEquals(0, operations.sumEven(new int[]{1, 3, 5}));
    }

    @Test
    void sumsNegativeEvenNumbers() {
        assertEquals(-6, operations.sumEven(new int[]{-4, -2, 1, 3}));
    }

    @Test
    void handlesEmptyArray() {
        assertEquals(0, operations.sumEven(new int[]{}));
    }

    @Test
    void convertsStringsToMap() {
        assertEquals(
                Map.of('a', "pple", 'b', "anana", 'c', "herry"),
                operations.stringsToMap(List.of("apple", "banana", "cherry")));
    }

    @Test
    void handlesDuplicateKeys() {
        assertEquals(Map.of('a', "pricot"), operations.stringsToMap(List.of("apple", "apricot")));
    }

    @Test
    void handlesSingleCharacterString() {
        assertEquals(Map.of('a', ""), operations.stringsToMap(List.of("a")));
    }

    @Test
    void convertsEmptyListToMap() {
        assertTrue(operations.stringsToMap(List.of()).isEmpty());
    }
}
