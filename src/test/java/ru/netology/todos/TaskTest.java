package ru.netology.todos;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskTest {

    @Test

    public void shouldFindMatchesInEpic() {

        String[] subtasks = {"зайти в магазин", "отправить посылку", "написать Паше", "закрыть счет"};

        Epic epic = new Epic(8, subtasks);


        epic.matches("написать Паше");

        boolean expected = true;
        boolean actual = epic.matches("написать Паше");

        Assertions.assertEquals(expected, actual);
    }

    @Test

    public void shouldNotFindMatchesInEpic() {

        String[] subtasks = {"зайти в магазин", "отправить посылку", "написать Паше", "закрыть счет"};

        Epic epic = new Epic(8, subtasks);


        epic.matches("написать Ане");

        boolean expected = false;
        boolean actual = epic.matches("написать Ане");

        Assertions.assertEquals(expected, actual);
    }

    @Test

    public void shouldFindMatchesInMeeting() {

        String topic = "праздничный декор";
        String project = "вечеринка";

        Meeting meeting = new Meeting(3, "праздничный декор", "вечеринка", "вечер среды");


        meeting.matches("декор");

        boolean expected = true;
        boolean actual = meeting.matches("декор");

        Assertions.assertEquals(expected, actual);
    }

    @Test

    public void shouldNotFindMatchesInMeeting() {

        String topic = "праздничный декор";
        String project = "вечеринка";

        Meeting meeting = new Meeting(3, "праздничный декор", "вечеринка", "вечер среды");


        meeting.matches("стоматолог");

        boolean expected = false;
        boolean actual = meeting.matches("стоматолог");

        Assertions.assertEquals(expected, actual);
    }

    @Test

    public void shouldFindMatchesInSimpleTask() {

        String title = "новогодняя вечеринка";

        SimpleTask simpleTask = new SimpleTask(10, "новогодняя вечеринка");


        simpleTask.matches("вечеринка");

        boolean expected = true;
        boolean actual = simpleTask.matches("вечеринка");

        Assertions.assertEquals(expected, actual);
    }

    @Test

    public void shouldNotFindMatchesInSimpleTask() {

        String title = "новогодняя вечеринка";

        SimpleTask simpleTask = new SimpleTask(11, "прием стоматолога");


        simpleTask.matches("вечеринка");

        boolean expected = false;
        boolean actual = simpleTask.matches("вечеринка");

        Assertions.assertEquals(expected, actual);
    }

}
