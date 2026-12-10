public class SimpleQueue<T> {
    private class Node {
        T data;
        Node next;

        Node(T data) {
            this.data = data;
        }
    }

    private Node front;
    private Node rear;
    private int size;

    public void enqueue(T data) {
        Node newNode = new Node(data);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    public T dequeue() {
        if (front == null) {
            return null;
        }

        T data = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return data;
    }

    public T peek() {
        if (front == null) {
            return null;
        }

        return front.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    /** True if any queued element matches. O(n); does not change the queue. */
    public boolean anyMatch(java.util.function.Predicate<T> match) {
        for (Node n = front; n != null; n = n.next) {
            if (match.test(n.data)) {
                return true;
            }
        }
        return false;
    }

    public int size() {
        return size;
    }

    public String display() {
        StringBuilder result = new StringBuilder();

        Node current = front;
        int number = 1;

        while (current != null) {
            result.append(number)
                    .append(". ")
                    .append(current.data)
                    .append("\n");

            current = current.next;
            number++;
        }

        return result.toString();
    }
}
