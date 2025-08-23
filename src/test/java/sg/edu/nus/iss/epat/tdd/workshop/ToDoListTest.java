package sg.edu.nus.iss.epat.tdd.workshop;

import org.junit.After;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;

public class ToDoListTest  {

    // ---- Test Fixtures（实例字段）----
    private ToDoList toDoList;
    private Task task1, task2, task3, task4, task5, task6, task7;

    public ToDoListTest() {
        super();
    }

    @Before
    public void setUp() {
        // 初始化测试数据（注意这里是给“实例字段”赋值，而不是再声明局部变量）
        toDoList = new ToDoList();
        task1 = new Task("Task 1");
        task2 = new Task("Task 2");
        task3 = new Task("Task 3");
        task4 = new Task("Task 4");
        task5 = new Task("Task 5");
        task6 = new Task("Task 6");
        task7 = new Task("Task 7");
    }

    @After
    public void tearDown() {
        toDoList = null;
        task1 = task2 = task3 = task4 = task5 = task6 = task7 = null;
    }

    @Test
    public void testAddTask() {
        toDoList.addTask(task1);
        toDoList.addTask(task2);
        toDoList.addTask(task3);
        toDoList.addTask(task4);
        toDoList.addTask(task5);
        toDoList.addTask(task6);
        toDoList.addTask(task7);

        assertEquals(7, toDoList.getAllTasks().size());
    }

    @Test
    public void testGetStatus() {
        // 默认未完成
        toDoList.addTask(task1);
        assertFalse(toDoList.getStatus(task1));

        // 标记完成后为 true
        toDoList.completeTask(task1);
        assertTrue(toDoList.getStatus(task1));
    }

    @Test
    public void testRemoveTask() {
        toDoList.addTask(task1);
        assertEquals(1, toDoList.getAllTasks().size());

        toDoList.removeTask(task1);
        assertEquals(0, toDoList.getAllTasks().size());
        assertFalse(toDoList.getStatus(task1)); // 不在列表里，按实现会返回 false
    }

    @Test
    public void testGetCompletedTasks() {
        toDoList.addTask(task1);
        toDoList.addTask(task2);
        toDoList.completeTask(task2);

        assertEquals(1, toDoList.getCompletedTasks().size());
        assertTrue(toDoList.getCompletedTasks().stream().allMatch(Task::isComplete));
    }
}
