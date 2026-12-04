class MyCircularDeque {
    private final int[] buffer;
    private int front;
    private int size;

    public MyCircularDeque(int k) {
        buffer = new int[k];
    }

    public boolean insertFront(int value) {
        if (isFull()) return false;
        front = (front + buffer.length - 1) % buffer.length;
        buffer[front] = value;
        size++;
        return true;
    }

    public boolean insertLast(int value) {
        if (isFull()) return false;
        buffer[index(size)] = value;
        size++;
        return true;
    }

    public boolean deleteFront() {
        if (isEmpty()) return false;
        front = index(1);
        size--;
        return true;
    }

    public boolean deleteLast() {
        if (isEmpty()) return false;
        // Exclude the old last slot from the logical range.
        size--;
        return true;
    }

    public int getFront() { return isEmpty() ? -1 : buffer[front]; }
    public int getRear() { return isEmpty() ? -1 : buffer[index(size - 1)]; }
    public boolean isEmpty() { return size == 0; }
    public boolean isFull() { return size == buffer.length; }

    private int index(int offset) {
        // Map a logical distance from the front to a physical slot.
        return (front + offset) % buffer.length;
    }
}
