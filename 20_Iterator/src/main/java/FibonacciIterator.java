import java.util.Iterator;
import java.util.NoSuchElementException;

public class FibonacciIterator
        implements Iterator<Integer> {

    private int previous = 1;
    private int current = 1;

    private int index = 0;

    private int maxElements;

    public FibonacciIterator(
            int maxElements) {

        this.maxElements =
                maxElements;
    }

    @Override
    public boolean hasNext() {

        return index <
                maxElements;
    }

    @Override
    public Integer next() {

        if(!hasNext()) {

            throw new NoSuchElementException();
        }

        index++;

        if(index == 1) {
            return 1;
        }

        if(index == 2) {
            return 1;
        }

        int nextNumber =
                previous + current;

        previous = current;
        current = nextNumber;

        return nextNumber;
    }
}