package org.example;

import org.example.model.Person;
import org.example.service.CsvPersonReader;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * Главный класс приложения.
 * Запускает чтение файла и выводит результат в консоль.
 */
public class Main {

    public static void main(String[] args) {
        String fileName = "people.csv";
        CsvPersonReader reader = new CsvPersonReader();

        // Чтение файла из папки resources
        try (InputStream in = Main.class.getClassLoader().getResourceAsStream(fileName)) {
            List<Person> people = reader.readPeople(in);

            System.out.println("Файл успешно прочитан. Количество записей: " + people.size());

            // Вывод первых 5 записей для проверки
            people.stream().limit(5).forEach(System.out::println);

        } catch (IOException e) {
            System.err.println("Критическая ошибка: " + e.getMessage());
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
            System.err.println("Ошибка: Файл " + fileName + " не найден в папке resources.");
        }
    }
}