package pl.gornik;

import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("Podaj rozmiar tablicy: ");
        int size = Integer.parseInt(SC.nextLine());
        System.out.println("Podaj minimalną wartość jaka może się w niej znaleźć: ");
        int min = Integer.parseInt(SC.nextLine());
        System.out.println("Podaj maksymalną wartość jaka może się w niej znaleźć: ");
        int max = Integer.parseInt(SC.nextLine());

        int[] arr = generateArray(size, min, max);
        System.out.println("Nieposortowana tablica: ");
        for (int element : arr) {
            System.out.print(element + ", ");
        }

        System.out.println();

        int[] sortedArr = countingSort(arr, max);
        System.out.println("Posortowana tablica: ");
        for (int element : sortedArr) {
            System.out.print(element + ", ");
        }
    }

    private static int[] generateArray(int size, int min, int max) {
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = (int) (Math.random() * (max - min + 1) + min);
        }

        return arr;
    }

    private static int[] countingSort(int[] arr, int max) {
        int[] counters = new int[max + 1];
        for (int i = 0; i < arr.length; i++) {
            counters[arr[i]]++;
        }

        int arrIndex = 0;
        for (int i = 0; i < counters.length; i++) {
            while (counters[i] > 0) {
                arr[arrIndex] = i;
                counters[i]--;
                arrIndex++;
            }
        }

        return arr;
    }
}
