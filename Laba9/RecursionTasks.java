package laba9;

import java.util.Scanner;

public class RecursionTasks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Задание 2: Перевод в двоичную систему
        System.out.println("Задание 2: Десятичное в двоичное");
        System.out.print("Введите число: ");
        int num = sc.nextInt();
        System.out.print("Результат: ");
        decToBin(num);
        System.out.println("\n");

        // Задание 3: Рекурсивный массив
        System.out.println("Задание 3: Рекурсивный ввод/вывод массива");
        System.out.print("Введите размер массива: ");
        int size = sc.nextInt();
        int[] arr = new int[size];
        inputArray(arr, 0, sc);
        System.out.print("Массив: ");
        printArray(arr, 0);
        System.out.println("\n");

        // Задание 5: Обход дерева Фибоначчи
        System.out.println("Задание 5: Обход дерева Фибоначчи");
        System.out.print("Введите n: ");
        int f = sc.nextInt();
        System.out.print("Последовательность вызовов: ");
        fib(f);
        System.out.println();
    }

    public static void decToBin(int n) {
        if (n > 1) decToBin(n / 2);
        System.out.print(n % 2);
    }

    public static void inputArray(int[] arr, int i, Scanner sc) {
        if (i < arr.length) {
            System.out.print("Элемент [" + i + "]: ");
            arr[i] = sc.nextInt();
            inputArray(arr, i + 1, sc);
        }
    }

    public static void printArray(int[] arr, int i) {
        if (i < arr.length) {
            System.out.print(arr[i] + " ");
            printArray(arr, i + 1);
        }
    }

    public static int fib(int n) {
        System.out.print(n + " ");
        if (n <= 1) return n;
        return fib(n - 2) + fib(n - 1);
    }
}