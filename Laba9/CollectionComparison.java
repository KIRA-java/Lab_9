package laba9;

import java.util.*;

public class CollectionComparison {
    private static final int COUNT = 10000; // Количество операций для замера

    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        ArrayDeque<Integer> arrayDeque = new ArrayDeque<>();

        System.out.println("Сравнение производительности (время в наносекундах)");
        System.out.printf("%-20s | %-15s | %-15s | %-15s%n", "Операция", "ArrayList", "TreeMap", "ArrayDeque");
        System.out.println("---------------------------------------------------------------------------------------");

        // --- ДОБАВЛЕНИЕ ---
        long start, end;

        // ArrayList
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) arrayList.add(i);
        long addAL = System.nanoTime() - start;

        // TreeMap
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) treeMap.put(i, i);
        long addTM = System.nanoTime() - start;

        // ArrayDeque
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) arrayDeque.addLast(i);
        long addAD = System.nanoTime() - start;

        System.out.printf("%-20s | %-15d | %-15d | %-15d%n", "Добавление (add)", addAL / COUNT, addTM / COUNT, addAD / COUNT);

        // --- ПОИСК / ПОЛУЧЕНИЕ ---
        // ArrayList (по индексу)
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) arrayList.get(COUNT / 2);
        long getAL = System.nanoTime() - start;

        // TreeMap (по ключу)
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) treeMap.get(COUNT / 2);
        long getTM = System.nanoTime() - start;

        // ArrayDeque (peek - просмотр первого)
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) arrayDeque.peekFirst();
        long getAD = System.nanoTime() - start;

        System.out.printf("%-20s | %-15d | %-15d | %-15d%n", "Поиск/Получение", getAL / COUNT, getTM / COUNT, getAD / COUNT);

        // --- УДАЛЕНИЕ ---
        // ArrayList
        start = System.nanoTime();
        for (int i = COUNT - 1; i >= 0; i--) arrayList.remove(i);
        long remAL = System.nanoTime() - start;

        // TreeMap
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) treeMap.remove(i);
        long remTM = System.nanoTime() - start;

        // ArrayDeque
        start = System.nanoTime();
        for (int i = 0; i < COUNT; i++) arrayDeque.removeFirst();
        long remAD = System.nanoTime() - start;

        System.out.printf("%-20s | %-15d | %-15d | %-15d%n", "Удаление", remAL / COUNT, remTM / COUNT, remAD / COUNT);
    }
}