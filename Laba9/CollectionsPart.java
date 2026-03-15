package laba9;

import java.util.*;

public class CollectionsPart {
    public static void main(String[] args) {
        // Задание 6: Работа с HashMap
        Map<Integer, String> map = new HashMap<>();
        map.put(1, "Слон");
        map.put(2, "Бегемот");
        map.put(-5, "Крокодил");
        map.put(10, "Лев");

        System.out.println("Задание 6: Ключи > 0 и длина > 5");
        int product = 1;
        for (var entry : map.entrySet()) {
            if (entry.getValue().length() > 5 && entry.getKey() > 0) {
                System.out.println("Найдено: " + entry.getValue());
                product *= entry.getKey();
            }
        }
        System.out.println("Произведение ключей: " + product);

        // Задание 7: Считалочка (удаление каждого второго)
        List<Integer> list = new LinkedList<>();
        for (int i = 1; i <= 10; i++) list.add(i);

        int pos = 0;
        while (list.size() > 1) {
            pos = (pos + 1) % list.size();
            list.remove(pos);
        }
        System.out.println("\nЗадание 7: Последний выживший №" + list.get(0));
    }
}