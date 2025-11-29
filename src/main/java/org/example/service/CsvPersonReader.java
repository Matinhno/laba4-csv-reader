package org.example.service;

import com.opencsv.CSVParser;
import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;
import org.example.model.Department;
import org.example.model.Gender;
import org.example.model.Person;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Сервис для чтения данных о сотрудниках из CSV-файла.
 * <p>
 * Класс отвечает за преобразование текстовых строк файла в объекты {@link Person}.
 * </p>
 */
public class CsvPersonReader {

    /** Разделитель значений в CSV файле (точка с запятой). */
    private static final char SEPARATOR = ';';

    /** Формат даты, используемый в файле (например, 15.05.1970). */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /**
     * Считывает данные из входящего потока и формирует список людей.
     * <p>
     * Метод выполняет следующие действия:
     * 1. Пропускает заголовок файла.
     * 2. Читает файл построчно.
     * 3. Преобразует строки в объекты.
     * 4. Кэширует подразделения, чтобы исключить дублирование объектов Department.
     * </p>
     *
     * @param inputStream Поток ввода (например, файл из ресурсов).
     * @return Список сотрудников (List of Person).
     * @throws IOException Если возникла ошибка ввода-вывода или нарушения структуры CSV.
     */
    public List<Person> readPeople(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("Ошибка: Поток ввода не определен (null). Проверьте наличие файла.");
        }

        List<Person> people = new ArrayList<>();

        // Кэш для хранения уникальных подразделений (Название -> Объект)
        Map<String, Department> departmentCache = new HashMap<>();
        int nextDeptId = 1;

        // Настройка анализатора (CSVParser) с указанием разделителя
        CSVParser parser = new CSVParserBuilder()
                .withSeparator(SEPARATOR)
                .build();

        // Создание читателя (CSVReader) с использованием настроенного анализатора
        try (CSVReader reader = new CSVReaderBuilder(new InputStreamReader(inputStream))
                .withCSVParser(parser)
                .build()) {

            String[] line;

            // Пропуск первой строки (заголовка таблицы)
            reader.readNext();

            // Построчное чтение файла
            while ((line = reader.readNext()) != null) {
                // Проверка на корректность строки (должно быть минимум 6 столбцов)
                if (line.length < 6) continue;

                try {
                    // Извлечение данных из ячеек
                    // Индексы: 0-ID, 1-Имя, 2-Пол, 3-Дата рождения, 4-Подразделение, 5-Зарплата
                    long id = Long.parseLong(line[0].trim());
                    String name = line[1].trim();
                    Gender gender = resolveGender(line[2].trim());
                    LocalDate birthDate = LocalDate.parse(line[3].trim(), DATE_FORMATTER);
                    String deptName = line[4].trim();
                    BigDecimal salary = new BigDecimal(line[5].trim());

                    // Работа с подразделением: поиск в кэше или создание нового
                    Department department = departmentCache.get(deptName);
                    if (department == null) {
                        department = new Department(nextDeptId++, deptName);
                        departmentCache.put(deptName, department);
                    }

                    // Создание объекта Person и добавление в список
                    people.add(new Person(id, name, gender, department, salary, birthDate));

                } catch (Exception e) {
                    // В случае ошибки в конкретной строке выводим сообщение, но не прерываем работу
                    System.err.println("Ошибка при разборе строки: " + String.join(";", line));
                }
            }
        } catch (CsvValidationException e) {
            throw new IOException("Критическая ошибка структуры CSV файла", e);
        }

        return people;
    }

    /**
     * Преобразует строковое значение пола в элемент перечисления {@link Gender}.
     *
     * @param genderStr Строка с полом (например, "Male" или "M").
     * @return Соответствующий Enum (MALE или FEMALE).
     */
    private Gender resolveGender(String genderStr) {
        if ("Male".equalsIgnoreCase(genderStr) || "M".equalsIgnoreCase(genderStr)) {
            return Gender.MALE;
        }
        return Gender.FEMALE;
    }
}