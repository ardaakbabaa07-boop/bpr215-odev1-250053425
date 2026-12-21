import java.util.NoSuchElementException;

public class LinkedStack<T> implements SimpleStack<T> {
    private Node<T> top;
    private int size;

    public void push(T item) {
        top = new Node<>(item, top);
        size++;
    }
    public T pop() {
        T value = peek();
        top = top.next;
        size--;
        return value;
    }
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException("Yığın boş.");
        return top.value;
    }
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
    public void clear() {
        top = null;
        size = 0;
    }
    @Override public String toString() {
        StringBuilder result = new StringBuilder("[");
        Node<T> current = top;
        while (current != null) {
            result.append(current.value);
            current = current.next;
            if (current != null) result.append(", ");
        }
        return result.append("]").toString();
    }
}
