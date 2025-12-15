import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class CompressNumbersTest {
    @Test
    @DisplayName("Тест на проверку базового позитивного " +
            "сценария - удаление нескольких дубликатов" +
            "дубликаты идут только подряд" +
            " (из примера к заданию)")
    void testRemoveDuplicatesBase() {
        int[] input = {1,1,2,2,3};
        int[] expected = {1,2,3};

        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест на проверку базового позитивного " +
            "сценария - удаление нескольких дубликатов" +
            "дубликаты встречаются не только подряд" +
            " (из примера к заданию)")
    void testRemoveDuplicatesNotInARow() {
        int[] input = {0,0,1,1,0};
        int[] expected = {0,1,0};

        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест при получении массива без дуликатов")
    void testForArrayWithNoDuplicates() {
        int[] input = {1,2,5,6,7,8,9,0};
        int[] expected = {1,2,5,6,7,8,9,0};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест при получении массива из дуликатов одного числа")
    void testForArrayWithAllDuplicates() {
        int[] input = {1,1,1,1,1,1,1};
        int[] expected = {1};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест при получении массива из одного числа")
    void testForArrayWithSingleElement() {
        int[] input = {22};
        int[] expected = {22};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест на проверку базового позитивного " +
            "сценария - удаление нескольких дубликатов" +
            "дубликаты идут только подряд, но числа негативные")
    void testArrayWithNegativesElements() {
        int[] input = {-1,-1,-2,-2,-3};
        int[] expected = {-1,-2,-3};

        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест при получении массива из элементов" +
            "с плюсом и минусом, но оинаковых по модулю")
    void testForArrayWithPositiveAndNegativeElements() {
        int[] input = {1,-1};
        int[] expected = {1,-1};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }

    @Test
    @DisplayName("Тест на работу при пустом массиве")
    void testForEmptyArray() {
        int[] input = {};
        int[] expected = {};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    @Test
    @DisplayName("Тест на работу при отсутствии массива")
    void testForNull() {
        int[] input = null;
        int[] expected = {};
        assertArrayEquals(expected, CompressNumbers.compressNumbers(input));
    }
    // не уверен, что имеет смысл проверять работу при негативных
    // сценариях (неверные типы данных в массиве, попытка ввести
    // аргумент с другим типом и тд) - попытка провернуть такое
    // в этой функции не привдет к началу её выполнения
    //Думаю, это и так очевидно, но решил уточнить)
}
