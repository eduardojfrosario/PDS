package Ex01;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class VectorGenerator<T> implements ListIterator<T> {
    protected VectorGeneric<T> vector;
    protected int i = 0;

    public VectorGenerator(VectorGeneric<T> vector) {
        this.vector = vector;
    }

    public VectorGenerator(VectorGeneric<T> vector, int i) {
        this.vector = vector;
        this.i = i;
    }

    @Override
    public boolean hasNext() {
        if (i < vector.totalElem()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public T next() {
        if (hasNext()) {
            T next_element = vector.getElem(i++);
            return next_element;
        } else {
            throw new NoSuchElementException("End of vector reached.");
        }
    }

    @Override
    public boolean hasPrevious() {
        if (i > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public T previous() {
        if (hasPrevious()) {
            T previous_element = vector.getElem(i--);
            return previous_element;
        } else {
            throw new NoSuchElementException("No previous element");
        }
    }

    @Override
    public int nextIndex() {
        return i++;
    }

    @Override
    public int previousIndex() {
        return i--;
    }

    @Override
    public void remove() {
        if (i > 0) {
            T element = vector.getElem(i);
            vector.removeElem(element);
        }
    }

    @Override
    public void set(T t) {
        if (i <= 0 || i > vector.totalElem()) {
            System.out.println("Can't modify or call the methods next ou previous");
        }
        else {
            vector.updateElem(i, t);
        }

    }

    @Override
    public void add(T t) {
        vector.addElem(t);
        i++;
    }
}
