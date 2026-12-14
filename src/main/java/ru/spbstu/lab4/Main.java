package ru.spbstu.lab4;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        StreamOperations operations = new StreamOperations();

        List<Integer> numbers = List.of(1, 2, 2, 3, 4, 4, 5);
        List<String> words = List.of("apple", "banana", "cherry");
        int[] array = {1, 2, 3, 4, 5, 6};

        System.out.println("Исходный список чисел: " + numbers);
        System.out.println("Исходный список строк: " + words);

        System.out.println("\n1. Среднее значение:");
        System.out.println(operations.average(numbers));

        System.out.println("\n2. Преобразование строк:");
        System.out.println(operations.transformStrings(words));

        System.out.println("\n3. Квадраты уникальных элементов:");
        System.out.println(operations.uniqueSquares(numbers));

        System.out.println("\n4. Последний элемент коллекции:");
        System.out.println(operations.lastElement(words));

        System.out.println("\n5. Сумма чётных чисел массива:");
        System.out.println(operations.sumEven(array));

        System.out.println("\n6. Преобразование строк в Map:");
        System.out.println(operations.stringsToMap(words));
    }
}
