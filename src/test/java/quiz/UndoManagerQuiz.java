package quiz;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class UndoManagerQuiz {

    @Test
    public void Case01() {
        System.out.printf("Case: normal undo/redo.\n");

        UndoManager manager = new UndoManager(100, 10);
        manager.add(150);       // 250
        manager.subtract(50);   // 200
        manager.divide(2);      // 100
        manager.multiply(4);    // 400

        assertThat(manager.getNumber()).isEqualTo(400);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(100);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(200);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(250);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(100);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(250);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(200);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(250);
    }

    @Test
    public void Case02() {
        System.out.printf("Case: operations are more than than maximum size of undo list.\n");

        UndoManager manager = new UndoManager(1, 3);
        manager.add(1); // 2
        manager.add(1); // 3
        manager.add(1); // 4
        manager.add(1); // 5

        assertThat(manager.getNumber()).isEqualTo(5);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(4);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(3);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.undo();
        // The first operation should be erase because the history size is only 3.
        assertThat(manager.getNumber()).isEqualTo(2);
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

        assertThat(manager.getNumber()).isEqualTo(3);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(1);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(3);
        manager.redo(); // do nothing
        assertThat(manager.getNumber()).isEqualTo(3);
    }

    @Test
    public void Case04() {
        UndoManager manager = new UndoManager(100, 10);
        assertThat(manager.getNumber()).isEqualTo(100);
        manager.add(150);       // 250
        assertThat(manager.getNumber()).isEqualTo(250);
        manager.subtract(50);   // 200
        assertThat(manager.getNumber()).isEqualTo(200);
        manager.divide(2);      // 100
        assertThat(manager.getNumber()).isEqualTo(100);
        manager.multiply(4);    // 400
        assertThat(manager.getNumber()).isEqualTo(400);

        manager = new UndoManager(1, 3);
        assertThat(manager.getNumber()).isEqualTo(1);
        manager.add(1); // 2
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.add(1); // 3
        assertThat(manager.getNumber()).isEqualTo(3);
        manager.add(1); // 4
        assertThat(manager.getNumber()).isEqualTo(4);
        manager.add(1); // 5
        assertThat(manager.getNumber()).isEqualTo(5);


        // testing the conner case of redo operation
        manager = new UndoManager(1, 2);
        assertThat(manager.getNumber()).isEqualTo(1);
        manager.add(1); // 2
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.add(1); // 3
        assertThat(manager.getNumber()).isEqualTo(3);

        // do nothing
        manager.redo();

        assertThat(manager.getNumber()).isEqualTo(3);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.undo();
        assertThat(manager.getNumber()).isEqualTo(1);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(2);
        manager.redo();
        assertThat(manager.getNumber()).isEqualTo(3);
        manager.redo(); // do nothing
        assertThat(manager.getNumber()).isEqualTo(3);
    }
}
