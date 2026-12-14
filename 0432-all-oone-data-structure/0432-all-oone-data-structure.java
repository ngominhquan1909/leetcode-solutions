import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

class AllOne {
    private static class Node {
        int count;
        Set<String> keys;
        Node prev;
        Node next;

        Node(int count) {
            this.count = count;
            this.keys = new HashSet<>();
        }
    }

    private final Map<String, Node> keyToNode;
    private final Node head;
    private final Node tail;

    public AllOne() {
        keyToNode = new HashMap<>();
        // Sentinel dummy nodes to eliminate null pointer edge cases
        head = new Node(0);
        tail = new Node(0);
        head.next = tail;
        tail.prev = head;
    }

    private void insertAfter(Node prevNode, Node newNode) {
        newNode.prev = prevNode;
        newNode.next = prevNode.next;
        prevNode.next.prev = newNode;
        prevNode.next = newNode;
    }

    private void removeNode(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public void inc(String key) {
        if (!keyToNode.containsKey(key)) {
            if (head.next.count != 1) {
                insertAfter(head, new Node(1));
            }
            head.next.keys.add(key);
            keyToNode.put(key, head.next);
        } else {
            Node curr = keyToNode.get(key);
            int targetCount = curr.count + 1;
            if (curr.next.count != targetCount) {
                insertAfter(curr, new Node(targetCount));
            }

            curr.next.keys.add(key);
            keyToNode.put(key, curr.next);

            curr.keys.remove(key);
            if (curr.keys.isEmpty()) {
                removeNode(curr);
            }
        }
    }

    public void dec(String key) {
        Node curr = keyToNode.get(key);
        if (curr.count == 1) {
            keyToNode.remove(key);
        } else {
            int targetCount = curr.count - 1;
            if (curr.prev.count != targetCount) {
                insertAfter(curr.prev, new Node(targetCount));
            }

            curr.prev.keys.add(key);
            keyToNode.put(key, curr.prev);
        }

        curr.keys.remove(key);
        if (curr.keys.isEmpty()) {
            removeNode(curr);
        }
    }

    public String getMaxKey() {
        if (tail.prev == head) {
            return "";
        }
        return tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        if (head.next == tail) {
            return "";
        }
        return head.next.keys.iterator().next();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna