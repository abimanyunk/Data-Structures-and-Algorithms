import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Random;

class Test {
    public static void main(String[] args) {
        MyCircularDeque fixed = new MyCircularDeque(3);
        require(fixed.insertLast(1) && fixed.insertLast(2) && fixed.insertFront(3), "Fill deque");
        require(!fixed.insertFront(4) && fixed.isFull() && fixed.getRear() == 2, "Reject overflow");
        require(fixed.deleteLast() && fixed.insertFront(4), "Reuse a freed slot");
        require(fixed.getFront() == 4 && fixed.getRear() == 1, "Preserve both ends after wrap");
        MyCircularDeque single = new MyCircularDeque(1);
        require(!single.deleteFront() && single.insertLast(9) && !single.insertFront(8), "Single slot");
        require(single.deleteLast() && single.insertFront(0) && single.deleteFront(), "Reuse single slot");
        require(single.isEmpty() && single.getFront() == -1 && single.getRear() == -1, "Empty ends");

        Random random = new Random(641);
        for (int capacity = 1; capacity <= 8; capacity++) {
            MyCircularDeque actual = new MyCircularDeque(capacity);
            Deque<Integer> expected = new ArrayDeque<>();
            for (int step = 0; step < 1000; step++) {
                int value = random.nextInt(101);
                switch (random.nextInt(4)) {
                    case 0 -> {
                        boolean space = expected.size() < capacity;
                        require(actual.insertFront(value) == space, "insertFront return");
                        if (space) expected.addFirst(value);
                    }
                    case 1 -> {
                        boolean space = expected.size() < capacity;
                        require(actual.insertLast(value) == space, "insertLast return");
                        if (space) expected.addLast(value);
                    }
                    case 2 -> require(actual.deleteFront() == (expected.pollFirst() != null), "deleteFront return");
                    case 3 -> require(actual.deleteLast() == (expected.pollLast() != null), "deleteLast return");
                }
                require(actual.isEmpty() == expected.isEmpty(), "Empty state");
                require(actual.isFull() == (expected.size() == capacity), "Full state");
                require(actual.getFront() == (expected.isEmpty() ? -1 : expected.peekFirst()), "Front value");
                require(actual.getRear() == (expected.isEmpty() ? -1 : expected.peekLast()), "Rear value");
            }
        }
        System.out.println("2 fixed sequences and 8000 generated operations passed");
    }

    private static void require(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }
}
