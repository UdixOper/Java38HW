package org.example;

import java.util.Random;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Random rand = new Random();
    // Задание 1
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // Задание 2
    public static void checkSumSign() {

        int a = rand.nextInt(-10, 10);
        int b = rand.nextInt(-10, 10);
        if (a + b > 0)
            System.out.println("Сумма положительная");
        else
            System.out.println("Сумма отрицательная");
    }

    //Задание 3
    public static void printColor() {
        int value = rand.nextInt(-4, 120);
        if (value < 0)
            System.out.println("Красный");
        else if (value > 100)
            System.out.println("Зеленый");
        else
            System.out.println("Желтый");
    }

    // Задание 4
    public static void compareNumbers() {

        int a = rand.nextInt(-10, 10);
        int b = rand.nextInt(-10, 10);
        if (a >= b)
            System.out.println("a >= b");
        else
            System.out.println("a < b");
    }

    // Задание 5
    public static boolean twoNumeruc(int a, int b) {
        int sums = a + b;
        if (sums >= 10 && sums <= 20)
            return true;
        else
            return false;
    }

    // Задание 6
    public static void polNumeric(int a) {
        if (a >= 0)
            System.out.println("Число положительное");
        else
            System.out.println("Число отрицательное");
    }

    // Задание 7
    public static boolean polnegNumeric(int a) {
        if (a >= 0)
            return false;
        else
            return true;
    }

    // Задание 8
    public static void strFull(String a, int count) {
        for (int i = 0; i < count; i++)
            System.out.println(a);
    }

    // Задание 9
    public static boolean visokosYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0)
            return true;
        else
            return false;
    }

    // Задание 10
    public static int[] oneTwoMass() {
        int count = rand.nextInt(5, 12);
        int[] mass = new int[count];
        System.out.println("Исходный массив");
        for (int i = 0; i < count; i++) {
            mass[i] = rand.nextInt(0, 2);
            System.out.print(mass[i] + " ");
        }

        for  (int i = 0; i < count; i++)
            if (mass[i] == 0)
                mass[i] = 1;
            else
                mass[i] = 0;
        return mass;
    }

    // Задание 11
    public static void fullMass() {
        int[] arr = new int[101];
        for (int i = 1; i <= 100; i++) {
            arr[i] = i;
            System.out.print(arr[i] + " ");
        }
    }

    // Задание 12
    public static void updateArr() {
        int[]  arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        System.out.println("Исходный массив");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            if (arr[i] < 6)
                arr[i] *= 2;
        }
        System.out.println("\nКонечный массив");
        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");
    }

    // Задание 13
    public static void diagonaMas() {
        int[][] arr = new int[10][10];
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (i == j || arr.length - i == j + 1)
                    arr[i][j] = 1;
                else
                    arr[i][j] = 0;
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Задание 14
    public static int[] initVal(int len, int initialValue) {
        int[] arr = new int[len];
        for (int i = 0; i < arr.length; i++)
            arr[i] = initialValue;
        return arr;
    }


    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("Задание 1");
        printThreeWords();
        System.out.println("\nЗадание 2");
        checkSumSign();
        System.out.println("\nЗадание 3");
        printColor();
        System.out.println("\nЗадание 4");
        compareNumbers();
        System.out.println("\nЗадание 5");
        int a = rand.nextInt(-10, 10);
        int b = rand.nextInt(-10, 10);
        System.out.println(twoNumeruc(a, b));
        System.out.println("\nЗадание 6");
        a = rand.nextInt(-10, 10);
        polNumeric(a);
        System.out.println("\nЗадание 7");
        a = rand.nextInt(-10, 10);
        System.out.println(polnegNumeric(a));
        System.out.println("\nЗадание 8");
        strFull("Hello world", 5);
        System.out.println("\nЗадание 9");
        a = rand.nextInt(1900, 2030);
        System.out.println(visokosYear(a));
        System.out.println("\nЗадание 10");
        int[] mass = oneTwoMass();
        System.out.println("\nКонечный массив");
        for (int i = 0; i < mass.length; i++)
            System.out.print(mass[i] + " ");
        System.out.println("\n\nЗадание 11");
        fullMass();
        System.out.println("\n\nЗадание 12");
        updateArr();
        System.out.println("\n\nЗадание 13");
        diagonaMas();
        System.out.println("\nЗадание 14");
        a = rand.nextInt(6, 14);
        int initV = rand.nextInt(6, 14);
        mass = initVal(a, initV);
        for (int i = 0; i < mass.length; i++)
            System.out.print(mass[i] + " ");
    }
}