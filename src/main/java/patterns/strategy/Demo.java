package patterns.strategy;
import java.util.Random;

public class Demo {
    public static void main(String[] args) {
        ControllerOfSorting controller = new ControllerOfSorting();

        // НАСТРОЙКИ:
        int arraySize = 300_000;
        int maxValue  = 10_000;
        boolean printArray = arraySize <= 1000;  // печатаем массив только если он маленький

        int[] original = generateRandomArray(arraySize, maxValue);

        if (printArray) {
            System.out.println("Исходный массив (" + arraySize + " элементов):");
            printArray(original);
            System.out.println();
        } else {
            System.out.println("Исходный массив: " + arraySize + " случайных элементов [0.." + maxValue + "]\n");
        }

        System.out.println("=== Запуск сортировок (Strategy Pattern на JDK 25) ===\n");

        // SLOW — Bubble Sort
        demoSort(controller, original.clone(), Speed.SLOW, printArray);

        // MEDIUM — Insertion Sort
        demoSort(controller, original.clone(), Speed.MEDIUM, printArray);

        // QUICK — QuickSort
        demoSort(controller, original.clone(), Speed.QUICK, printArray);
    }

    private static int[] generateRandomArray(int size, int maxValue) {
        Random rnd = new Random(42); // фиксированный сид
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rnd.nextInt(maxValue);
        }
        return arr;
    }

    private static void demoSort(ControllerOfSorting controller, int[] data, Speed speed, boolean printResult) {
        long start = System.nanoTime();
        controller.sort(data, speed);
        long end = System.nanoTime();

        double timeMs = (end - start) / 1_000_000.0;

        System.out.printf("%-8s → %.3f мс", speed, timeMs);

        if (printResult) {
            System.out.print(" → ");
            printArray(data);
        } else {
            System.out.print(" → [отсортировано]");
        }
        System.out.println();
    }

    private static void printArray(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
            if (i > 30) {
                System.out.print("... ");
                break;
            }
        }
        System.out.print("]");
    }
}