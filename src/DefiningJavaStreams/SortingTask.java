package DefiningJavaStreams;

import java.util.Arrays;

public class SortingTask {
    private static int[] array = {64, 34, 25, 12, 22, 11, 90};
    private static int[] insertionArray;
    private static int[] selectionArray;
    private static int[] bubbleArray;

    public static void main(String[] args) {
        // Создаем копии массива для каждой сортировки
        insertionArray = array.clone();
        selectionArray = array.clone();
        bubbleArray = array.clone();

        // Создаем и запускаем потоки
        Thread insertionThread = new Thread(() -> insertionSort(insertionArray));
        Thread selectionThread = new Thread(() -> selectionSort(selectionArray));
        Thread bubbleThread = new Thread(() -> bubbleSort(bubbleArray));

        insertionThread.start();
        selectionThread.start();
        bubbleThread.start();

        try {
            // Ждем завершения всех потоков
            insertionThread.join();
            selectionThread.join();
            bubbleThread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Выводим результаты
        System.out.println("Исходный массив: " + Arrays.toString(array));
        System.out.println("Сортировка вставками: " + Arrays.toString(insertionArray));
        System.out.println("Сортировка выбором: " + Arrays.toString(selectionArray));
        System.out.println("Сортировка пузырьком: " + Arrays.toString(bubbleArray));
    }

    // Сортировка вставками
    private static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }

    // Сортировка выбором
    private static void selectionSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[minIdx]) {
                    minIdx = j;
                }
            }
            // Меняем местами
            int temp = arr[minIdx];
            arr[minIdx] = arr[i];
            arr[i] = temp;
        }
    }

    // Сортировка пузырьком
    private static void bubbleSort(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // Меняем местами
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}