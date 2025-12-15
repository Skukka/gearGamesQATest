import java.util.ArrayList;
import java.util.List;

public class CompressNumbers {
    public static int[] compressNumbers(int[] rawArray) {
        //Обработка исключений при полчении пустого массива или
        // отсутствия значения
        if (rawArray == null || rawArray.length == 0) {
            return new int[0];
        }
        // заводим массив для вывода, вносим значение
        // для первого его элемента
        List<Integer> result = new ArrayList<>();
        result.add(rawArray[0]);

        //проходим полученный массив в поисках
        // повторябщихся значений - уникальные вносим
        // в результирующий массив
        for (int i = 1; i < rawArray.length; i++) {
            if (rawArray[i] != rawArray[i - 1]) {
                result.add(rawArray[i]);
            }
        }

        //преобразуем в массив int[] и выводим
        return result.stream()
                .mapToInt(Integer::intValue)
                .toArray();
    }
}
