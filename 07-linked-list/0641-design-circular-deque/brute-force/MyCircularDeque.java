import java.util.ArrayList;
import java.util.List;

class MyCircularDeque {
    private final int capacity;
    private final List<Integer> values = new ArrayList<>();

    public MyCircularDeque(int k) {
        capacity = k;
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;
        // ArrayList shifts all existing elements for this front insertion.
        values.add(0, value);
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;
        values.add(value);
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;
        values.remove(0);
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;
        values.remove(values.size() - 1);
        return true;
    }

    public int getFront() { return isEmpty() ? -1 : values.get(0); }
    public int getRear() { return isEmpty() ? -1 : values.get(values.size() - 1); }
    public boolean isEmpty() { return values.isEmpty(); }
    public boolean isFull() { return values.size() == capacity; }
}
