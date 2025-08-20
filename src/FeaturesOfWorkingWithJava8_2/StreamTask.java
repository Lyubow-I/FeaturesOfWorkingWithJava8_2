package FeaturesOfWorkingWithJava8_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

//Создать коллекцию класса ArrayList наполнить ее элементами типа Integer. С помощью
//Stream'ов:
//- Удалить дубликаты
//- Оставить только четные элементы
//- Вывести сумму оставшихся элементов в стриме
public class StreamTask {
    public static void main(String[] args) {
        // Создаем коллекцию и наполняем её
        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 4, 5, 6, 6, 7, 8, 9, 10));

        // Обработка через Stream
        long sum = numbers.stream()
                .distinct()     // Удаляем дубликаты
                .filter(n -> n % 2 == 0)  // Оставляем только четные
                .peek(System.out::println)  // Выводим промежуточные значения
                .mapToInt(Integer::intValue)
                .sum();  // Считаем сумму

        System.out.println("Сумма четных уникальных элементов: " + sum);
    }
}
