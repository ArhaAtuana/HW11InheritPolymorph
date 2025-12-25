package ru.netology.todos;


import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TodoTest {

    @Test
    public void shouldAddThreeTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(5, "Позвонить родителям");

        String[] subtasks = {"Молоко", "Яйца", "Хлеб"};
        Epic epic = new Epic(55, subtasks);

        Meeting meeting = new Meeting(
                555,
                "Выкатка 3й версии приложения",
                "Приложение НетоБанка",
                "Во вторник после обеда"
        );

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting);

        Task[] expected = {simpleTask, epic, meeting};
        Task[] actual = todos.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldFindAllMatchesTasksOfDifferentType() {
        SimpleTask simpleTask = new SimpleTask(10, "новогодняя вечеринка");

        String[] subtasks = {"зайти в магазин", "отправить посылку", "написать Паше", "закрыть счет"};
        Epic epic = new Epic(8, subtasks);

        Meeting meeting = new Meeting(3, "праздничный декор", "вечеринка", "вечер среды");

        Todos todos = new Todos();

        todos.add(simpleTask);
        todos.add(epic);
        todos.add(meeting); // добавляем все массивы с задачами, чтобы было, из чего выбрать

        todos.search("вечеринка");

        Task[] expected = {simpleTask, meeting};
        Task[] actual = todos.search("вечеринка");
        Assertions.assertArrayEquals(expected, actual);
    }
}
