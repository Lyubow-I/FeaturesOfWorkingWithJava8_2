package DefiningJavaStreams;

import java.util.Scanner;
//Пользователь вводит с клавиатуры значение в массив. После чего запускаются два
//потока. Первый поток находит максимум в массиве, второй — минимум. Результаты
//вычислений возвращаются в метод main().
public class MinMaxTask {
    private static int[] array;
    private static Integer max = Integer.MIN_VALUE;
    private static Integer min = Integer.MAX_VALUE;
    private static final Object lock = new Object();

    public static void main(String[] args) {
        // Ввод массива
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите размер массива: ");
        int size = scanner.nextInt();
        array = new int[size];

        System.out.println("Введите элементы массива:");
        for (int i = 0; i < size; i++) {
            array[i] = scanner.nextInt();
        }

        // Создание и запуск потоков
        Thread findMax = new Thread(() -> findMax());
        Thread findMin = new Thread(() -> findMin());

        findMax.start();
        findMin.start();

        try {
            findMax.join();
            findMin.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Максимум: " + max);
        System.out.println("Минимум: " + min);
    }

    private static synchronized void findMax() {
        for (int num : array) {
            synchronized (lock) {
                if (num > max) {
                    max = num;
                }
            }
        }
    }

    private static synchronized void findMin() {
        for (int num : array) {
            synchronized (lock) {
                if (num < min) {
                    min = num;
                }
            }
        }
    }
}

