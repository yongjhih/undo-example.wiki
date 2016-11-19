package quiz;

import org.junit.Test;

import static junit.framework.Assert.*;

public class UndoManagerQuiz {

    @Test
    public void Case01() {
        System.out.printf("Case: normal undo/redo.\n");

        UndoManager manager = new UndoManager(100, 10);
        manager.add(150);       // 250
        manager.subtract(50);   // 200
        manager.divide(2);      // 100
        manager.multiply(4);    // 400

        assertEquals(400, manager.getNumber());
        manager.undo();
        assertEquals(100, manager.getNumber());
        manager.undo();
        assertEquals(200, manager.getNumber());
        manager.undo();
        assertEquals(250, manager.getNumber());
        manager.undo();
        assertEquals(100, manager.getNumber());
        manager.redo();
        assertEquals(250, manager.getNumber());
        manager.redo();
        assertEquals(200, manager.getNumber());
        manager.undo();
        assertEquals(250, manager.getNumber());
    }

    @Test
    public void Case02() {
        System.out.printf("Case: operations are more than than maximum size of undo list.\n");

        UndoManager manager = new UndoManager(1, 3);
        manager.add(1); // 2
        manager.add(1); // 3
        manager.add(1); // 4
        manager.add(1); // 5

        assertEquals(5, manager.getNumber());
        manager.undo();
        assertEquals(4, manager.getNumber());
        manager.undo();
        assertEquals(3, manager.getNumber());
        manager.undo();
        assertEquals(2, manager.getNumber());
        manager.undo();
        // The first operation should be erase because the history size is only 3.
        assertEquals(2, manager.getNumber());
    }

    @Test
    public void Case03() {
        System.out.printf("Case: Arbitrarily redo/undo for many times.\n");

        // testing the conner case of redo operation
        UndoManager manager = new UndoManager(1, 2);
        manager.add(1); // 2
        manager.add(1); // 3

        // do nothing
        manager.redo();

        assertEquals(3, manager.getNumber());
        manager.undo();
        assertEquals(2, manager.getNumber());
        manager.undo();
        assertEquals(1, manager.getNumber());
        manager.redo();
        assertEquals(2, manager.getNumber());
        manager.redo();
        assertEquals(3, manager.getNumber());
        manager.redo(); // do nothing
        assertEquals(3, manager.getNumber());
    }
}
