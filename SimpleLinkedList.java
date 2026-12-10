public class SimpleLinkedList<T> {
    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node head;
    private int size;

    public void add(T data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newNode;
        }

        size++;
    }

    public boolean remove(T data) {
        if (head == null) {
            return false;
        }

        if (head.data.equals(data)) {
            head = head.next;
            size--;
            return true;
        }

        Node current = head;

        while (current.next != null) {
            if (current.next.data.equals(data)) {
                current.next = current.next.next;
                size--;
                return true;
            }

            current = current.next;
        }

        return false;
    }

    public boolean contains(T data) {
        Node current = head;

        while (current != null) {
            if (current.data.equals(data)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    /** First element that matches, or null. O(n). */
    public T find(java.util.function.Predicate<T> match) {
        for (Node n = head; n != null; n = n.next) {
            if (match.test(n.data)) {
                return n.data;
            }
        }
        return null;
    }

    /** Replaces the first element equal to oldData, keeping its position. O(n). */
    public boolean replace(T oldData, T newData) {
        for (Node n = head; n != null; n = n.next) {
            if (n.data.equals(oldData)) {
                n.data = newData;
                return true;
            }
        }
        return false;
    }

    /** Number of elements that match. O(n). */
    public int count(java.util.function.Predicate<T> match) {
        int total = 0;
        for (Node n = head; n != null; n = n.next) {
            if (match.test(n.data)) {
                total++;
            }
        }
        return total;
    }

    public int size() {
        return size;
    }

    public String display() {
        StringBuilder result = new StringBuilder();

        Node current = head;

        while (current != null) {
            result.append(current.data).append("\n");
            current = current.next;
        }

        return result.toString();
    }
}
