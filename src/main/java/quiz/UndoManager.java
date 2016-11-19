package quiz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class UndoManager {
    public int number;
    public int historySize;
    public int index = 0;
    public int latestIndex = 0;
    public List<Integer> history;

    public UndoManager(int number, int historySize) {
        this.number = number;
        this.historySize = historySize + 1;
        // TODO change a better structure for ring
        this.history = new ArrayList<>(this.historySize);
        for (int i=0; i < this.historySize; i++) history.add(0);
        history.set(index, number);
    }

    public int getNumber() {
        return history.get(index % historySize);
    }

    public void undo() {
        if ((index - 1) >= 0 && (latestIndex - index) < historySize - 1) index--;
        System.err.println("Cannot undo anymore");
    }

    public void redo() {
        if (latestIndex > index) index++;
        System.err.println("Cannot redo anymore");
    }

    public void add(int num) {
        history.set((index+1) % historySize, (getNumber() + num));
        index++;
        latestIndex = index;
    }

    public void subtract(int num) {
        history.set((index+1) % historySize, (getNumber() - num));
        index++;
        latestIndex = index;
    }

    public void multiply(int num) {
        history.set((index+1) % historySize, (getNumber() * num));
        index++;
        latestIndex = index;
    }

    public void divide(int num) {
        history.set((index+1) % historySize, (getNumber() / num));
        index++;
        latestIndex = index;
    }
}
