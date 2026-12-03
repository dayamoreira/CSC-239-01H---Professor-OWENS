
public class StringArray {

    private static final int InitialCapacity = 10;
    private static final int ExpansionFactor = 2;

    private int capacity;
    private int expansionFactor;
    private int size = 0;
    private String[] contents;

    public StringArray() {
        capacity = InitialCapacity;
        expansionFactor = ExpansionFactor;
        contents = new String[capacity];
    }

    public StringArray(int initialCapacity, int expansionFactor) {
        capacity = initialCapacity;
        this.expansionFactor = expansionFactor;
        contents = new String[capacity];
    }

    public int getSize() {
        return size;
    }

    public int getCapacity() {
        return capacity;
    }

    private void expandIfFull() {
        if (size == capacity) {
            String[] newArray = new String[capacity * expansionFactor];

            for (int i = 0; i < size; i++) {
                newArray[i] = contents[i];
            }

            contents = newArray;
            capacity = capacity * expansionFactor;
        }
    }

    public int add(String newString) {
        expandIfFull();

        contents[size] = newString;
        size++;

        return size - 1;
    }

    public String itemAt(int position) {
        if (position < 0 || position >= size) {
            return null;
        }

        return contents[position];
    }

    public int remove(int index) {
        if (index < 0 || index >= size) {
            return -1;
        }

        for (int i = index; i < size - 1; i++) {
            contents[i] = contents[i + 1];
        }

        size--;
        contents[size] = null;

        return index;
    }

    public int insertAt(String newString, int position) {
        if (position < 0 || position > size) {
            return -1;
        }

        expandIfFull();

        for (int i = size; i > position; i--) {
            contents[i] = contents[i - 1];
        }

        contents[position] = newString;
        size++;

        return position;
    }
}
