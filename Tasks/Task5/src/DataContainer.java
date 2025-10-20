import java.util.ArrayList;
import java.util.List;

public class DataContainer<T> {
    private List<T> items;

    public DataContainer() {
        items = new ArrayList<>();
    }

    public void add(T item) {
        items.add(item);
    }

    public boolean remove(T item) {
        return items.remove(item);
    }

    public T get(int index) {
        if (index >= 0 && index < items.size()) {
            return items.get(index);
        } else {
            throw new IndexOutOfBoundsException("Invalid index: " + index);
        }
    }

    public void printAll() {
        for (T item : items) {
            System.out.println(item);
        }
    }
}

