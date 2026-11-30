import java.util.Iterator;

public class FibonacciSequence
        implements Sequence {

    private int maxElements;

    public FibonacciSequence(int maxElements) {
        this.maxElements = maxElements;
    }

    @Override
    public Iterator<Integer> iterator() {

        return new FibonacciIterator(
                maxElements
        );
    }
}