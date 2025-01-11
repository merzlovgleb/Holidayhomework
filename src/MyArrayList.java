
public class MyArrayList<T> {
    private T[] elements;
    private int size;
    private int capacity;

    public int getSize() {
        return size;
    }

    public MyArrayList(int capacity) {
        this.capacity = capacity;
        size = 0;
        elements = (T[]) new Object[capacity];
    }

    public void add(T newElement) {
        if (size == capacity)
            resize();

        elements[size++] = newElement;
    }

    private void resize() {
        T[] newArray = (T[]) new Object[capacity * 2];

        for (int i = 0; i < capacity; i++) newArray[i] = (T) elements[i];

        capacity = capacity * 2;

        elements = newArray;
    }

    @Override
    public String toString() {
        StringBuilder a = new StringBuilder(" ");

        for (int i = 0; i < size; i++) {
            a.append(elements[i]);
            a.append(" ");
        }

        return a.toString();
    }


    public T get(int index) {
        if (index < 0 || index >= capacity)
            throw new IndexOutOfBoundsException();

        return (T) elements[index];
    }

    public void remove(int index) {
        for (int j = index; j < size - 1; j++) {
            elements[j] = elements[j + 1];
        }
        size--;
    }

}