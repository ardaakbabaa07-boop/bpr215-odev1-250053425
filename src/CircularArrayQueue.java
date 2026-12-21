import java.util.NoSuchElementException;

public class CircularArrayQueue<T> implements SimpleQueue<T> {
    private Object[] elements = new Object[4];
    private int head;
    private int tail;
    private int size;

    public void enqueue(T item) {
        if (size == elements.length) grow();
        elements[tail] = item;
        tail = (tail + 1) % elements.length;
        size++;
    }
    private void grow() {
        Object[] larger = new Object[elements.length * 2];
        for (int index = 0; index < size; index++)
            larger[index] = elements[(head + index) % elements.length];
        elements = larger;
        head = 0;
        tail = size;
    }
    public T dequeue() {
        T value = peek();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        return value;
    }
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) throw new NoSuchElementException("Kuyruk boş.");
        return (T) elements[head];
    }
    public boolean isEmpty() { return size == 0; }
    public int size() { return size; }
    public int capacity() { return elements.length; }
    @Override public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int index = 0; index < size; index++) {
            if (index > 0) result.append(", ");
            result.append(elements[(head + index) % elements.length]);
        }
        return result.append("]").toString();
    }
    // Fiziksel diziyi yalnız izleme tablosu için gösterir.
    String debugState() {
        StringBuilder result = new StringBuilder("head=" + head + " tail=" + tail
                + " size=" + size + " capacity=" + capacity() + " cells=");
        for (int index = 0; index < elements.length; index++) {
            if (index > 0) result.append(",");
            result.append(elements[index] == null ? "-" : elements[index].toString().charAt(0));
        }
        return result.toString();
    }
}
