import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private static class Bucket {
        final int count;
        final Set<String> keys = new LinkedHashSet<>();
        Bucket previous;
        Bucket next;

        Bucket(int count) {
            this.count = count;
        }
    }

    private final Bucket head = new Bucket(0);
    private final Bucket tail = new Bucket(0);
    private final Map<String, Bucket> locations = new HashMap<>();

    public AllOne() {
        head.next = tail;
        tail.previous = head;
    }

    public void inc(String key) {
        Bucket old = locations.getOrDefault(key, head);
        int count = old.count + 1;
        Bucket destination = old.next;
        // The destination is either the next bucket or belongs directly after old.
        if (destination == tail || destination.count != count) {
            destination = insertAfter(old, count);
        }
        destination.keys.add(key);
        locations.put(key, destination);
        if (old != head) removeKey(old, key);
    }

    public void dec(String key) {
        Bucket old = locations.get(key);
        if (old.count == 1) {
            locations.remove(key);
        } else {
            int count = old.count - 1;
            Bucket destination = old.previous;
            if (destination == head || destination.count != count) {
                destination = insertAfter(destination, count);
            }
            destination.keys.add(key);
            locations.put(key, destination);
        }
        removeKey(old, key);
    }

    public String getMaxKey() {
        return tail.previous == head ? "" : tail.previous.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }

    private Bucket insertAfter(Bucket left, int count) {
        Bucket inserted = new Bucket(count);
        inserted.previous = left;
        inserted.next = left.next;
        left.next.previous = inserted;
        left.next = inserted;
        return inserted;
    }

    private void removeKey(Bucket bucket, String key) {
        bucket.keys.remove(key);
        // Leave only nonempty buckets between the two sentinels.
        if (bucket.keys.isEmpty()) {
            bucket.previous.next = bucket.next;
            bucket.next.previous = bucket.previous;
        }
    }
}
