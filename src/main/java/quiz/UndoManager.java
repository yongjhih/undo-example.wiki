package quiz;

import java.util.ArrayList;
import java.util.List;


public class UndoManager {
    public int number;
    public int historySize;
    public int index = 0;
    public int latestIndex = 0;
    public List<Integer> history;

    public UndoManager(int number, int historySize) {
        this.number = number;
        this.historySize = historySize;
        this.history = new ArrayList<>();
        history.add(number);
    }

    public int getNumber() {
        return history.get(index);
    }

    public void undo() {
        if ((index - 1) >= 0 && (latestIndex - index) < historySize) index--;
        System.err.println("Cannot undo anymore");
    }

    public void redo() {
        if (latestIndex > index) index++;
        System.err.println("Cannot redo anymore");
    }

    public void add(int num) {
        history.add((history.get(index) + num));
        index++;
        latestIndex = index;
    }

    public void subtract(int num) {
        history.add((history.get(index) - num));
        index++;
        latestIndex = index;
    }

    public void multiply(int num) {
        history.add((history.get(index) * num));
        index++;
        latestIndex = index;
    }

    public void divide(int num) {
        history.add((history.get(index) / num));
        index++;
        latestIndex = index;
    }
}
