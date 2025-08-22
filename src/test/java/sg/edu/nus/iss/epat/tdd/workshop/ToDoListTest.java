package sg.edu.nus.iss.epat.tdd.workshop;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.fail;

public class ToDoListTest  {
    // Define Test Fixtures

    public ToDoListTest() {
        super();
    }

    @Before
    public void setUp() throws Exception {
        // Initialise Test Fixtures
        ToDoList=new ToDoList();
       Task task1=new Task("Task 1");
       Task task2=new Task("Task 2");
       Task task3=new Task("Task 3");
       Task task4=new Task("Task 4");
       Task task5=new Task("Task 5");
       Task task6=new Task("Task 6");
       Task task7=new Task("Task 7");
    }

    @After
    public void tearDown() throws Exception {
        // Uninitialise test Fixtures
        ToDoList=null;
        task1=null;
        task2=null;
        task3=null;
        task4=null;
        task5=null;
        task6=null;
        task7=null;
    }

    @Test
    public void testAddTask() {
        ToDoList.addTask(task1);
        ToDoList.addTask(task2);
        ToDoList.addTask(task3);
        ToDoList.addTask(task4);
        ToDoList.addTask(task5);
        ToDoList.addTask(task6);
        ToDoList.addTask(task7);
        fail("Not implemented yet");
    }

    @Test
    public void testGetStatus() {
      ToDoList.getStatus(task1);
      ToDoList.getStatus(task2);
      ToDoList.getStatus(task3);
      ToDoList.getStatus(task4);
      ToDoList.getStatus(task5);
      ToDoList.getStatus(task6);
      ToDoList.getStatus(task7);

        fail("Not implemented yet");
    }

    @Test
    public void testRemoveTask() {
        ToDoList.removeTask(task1);
        fail("Not implemented yet");
    }

    @Test
    public void testGetCompletedTasks() {
        ToDoList.getCompletedTasks();
        
        fail("Not implemented yet");
    }
}