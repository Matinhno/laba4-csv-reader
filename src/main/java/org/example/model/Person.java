package org.example.model;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Класс, описывающий сущность "Человек" (Person).
 * Хранит всю информацию о сотруднике, считанную из файла.
 */
public class Person {
    private long id;
    private String name;
    private Gender gender;
    private Department department;
    private BigDecimal salary;
    private LocalDate birthDate;

    /**
     * Конструктор для создания объекта Person.
     *
     * @param id          Уникальный ID человека
     * @param name        Имя и фамилия
     * @param gender      Пол (Enum)
     * @param department  Подразделение (объект Department)
     * @param salary      Зарплата (BigDecimal для точности)
     * @param birthDate   Дата рождения
     */
    public Person(long id, String name, Gender gender, Department department, BigDecimal salary, LocalDate birthDate) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.department = department;
        this.salary = salary;
        this.birthDate = birthDate;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public Gender getGender() { return gender; }
    public Department getDepartment() { return department; }
    public BigDecimal getSalary() { return salary; }
    public LocalDate getBirthDate() { return birthDate; }

    @Override
    public String toString() {
        return "Person{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                ", department=" + department +
                ", salary=" + salary +
                ", birthDate=" + birthDate +
                '}';
    }
}