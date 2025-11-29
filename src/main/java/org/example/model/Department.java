package org.example.model;

import java.util.Objects;

/**
 * Класс, описывающий сущность "Подразделение" (Department).
 * Содержит идентификатор и название подразделения.
 */
public class Department {
    private int id;
    private String name;

    /**
     * Конструктор для создания нового подразделения.
     *
     * @param id   Уникальный идентификатор подразделения
     * @param name Название подразделения
     */
    public Department(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Получить ID подразделения.
     * @return идентификатор
     */
    public int getId() {
        return id;
    }

    /**
     * Получить название подразделения.
     * @return название
     */
    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Department{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Department that = (Department) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}