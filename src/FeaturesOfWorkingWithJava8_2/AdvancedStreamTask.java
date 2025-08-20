package FeaturesOfWorkingWithJava8_2;

import java.util.*;
import java.util.stream.Collectors;

//Создать набор данных в формате id-name, сохраненный в Map. Необходимо отобрать из
//этого набора только те данные, id которых попадает в числовой диапазон 1/2/5/8/9/13.
//Среди отобранных значений отобрать только те, которые имеют нечетное количество
//букв в имени. После чего вернуть список List имен, записанных буквами задом наперед
public class AdvancedStreamTask {
    public static void main(String[] args) {
        // Создаем исходную Map
        Map<Integer, String> data = new HashMap<>();
        data.put(1, "Анна");
        data.put(2, "Борис");
        data.put(3, "Виктор");
        data.put(4, "Галина");
        data.put(5, "Дмитрий");
        data.put(6, "Елена");
        data.put(7, "Жанна");
        data.put(8, "Зина");
        data.put(9, "Ирина");
        data.put(10, "Катя");
        data.put(11, "Лена");
        data.put(12, "Маша");
        data.put(13, "Нина");

        // Набор допустимых ID
        Set<Integer> allowedIds = new HashSet<>(Arrays.asList(1, 2, 5, 8, 9, 13));

        // Обработка через Stream
        List<String> result = data.entrySet().stream()
                .filter(entry -> allowedIds.contains(entry.getKey()))  // Фильтруем по ID
                .filter(entry -> entry.getValue().length() % 2 != 0)  // Фильтруем по нечетной длине
                .map(entry -> new StringBuilder(entry.getValue()).reverse().toString())  // Переворачиваем строку
                .toList();

        System.out.println("Результат: " + result);
    }
}
