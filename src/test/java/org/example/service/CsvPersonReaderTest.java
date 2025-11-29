package org.example.service;

import org.example.model.Gender;
import org.example.model.Person;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Тесты для проверки правильности чтения данных.
 */
class CsvPersonReaderTest {

    /**
     * Тест 1: Проверка успешного чтения корректных данных.
     * Проверяет чтение, пропуск заголовка, корректное преобразование данных и объединение отделов.
     */
    @Test
    void testReadPeople_Success() throws IOException {
        String csvData = "id;name;gender;BirtDate;Division;Salary\n" +
                "28281;Aahan;Male;15.05.1970;IT_Dept;4800\n" +
                "28282;Aala;Female;07.02.1983;HR_Dept;2600\n" +
                "28283;Bob;Male;01.01.1990;IT_Dept;5000";

        List<Person> result = readCsvFromString(csvData);

        assertNotNull(result);
        assertEquals(3, result.size());

        // Проверка первого человека
        Person p1 = result.get(0);
        assertEquals(28281, p1.getId());
        assertEquals("Aahan", p1.getName());
        assertEquals(Gender.MALE, p1.getGender());

        // Проверка того, что для одного названия отдела используется один объект
        Person p3 = result.get(2); // Тоже IT_Dept
        assertSame(p1.getDepartment(), p3.getDepartment(), "Объекты подразделений должны совпадать");
    }

    /**
     * Тест 2: Проверка работы с пустым файлом.
     */
    @Test
    void testReadPeople_EmptyFile() throws IOException {
        String csvData = "id;name;gender;BirtDate;Division;Salary"; // Только заголовок

        List<Person> result = readCsvFromString(csvData);

        assertNotNull(result);
        assertTrue(result.isEmpty(), "Список должен быть пуст");
    }

    /**
     * Тест 3: Проверка устойчивости к ошибкам.
     * Программа должна пропустить строку с ошибкой, но прочитать остальные.
     */
    @Test
    void testReadPeople_WithBadData() throws IOException {
        String csvData = "id;name;gender;BirtDate;Division;Salary\n" +
                "28281;GoodUser;Male;15.05.1970;IT;4800\n" +
                "ERROR_ROW;NoId;Male;BAD_DATE;IT;1000\n" + // Строка с ошибкой
                "28283;AnotherGood;Female;01.01.1990;HR;5000";

        List<Person> result = readCsvFromString(csvData);

        assertEquals(2, result.size(), "Должно быть загружено 2 человека, ошибочная строка пропускается");
        assertEquals("GoodUser", result.get(0).getName());
        assertEquals("AnotherGood", result.get(1).getName());
    }

    // Вспомогательный метод
    private List<Person> readCsvFromString(String data) throws IOException {
        InputStream inputStream = new ByteArrayInputStream(data.getBytes(StandardCharsets.UTF_8));
        CsvPersonReader reader = new CsvPersonReader();
        return reader.readPeople(inputStream);
    }
}