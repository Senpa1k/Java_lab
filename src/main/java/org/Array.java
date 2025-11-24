package org;

public class Array<T> {
    private T[] data;
    private int size;

    public Array() {
        this.data = (T[]) new Object[10];
        this.size = 0;
    }

    public void add(T a) {
        if (this.size == this.data.length) {
            spread();
        }
        data[size++] = a;
    }

    private void spread() {
        T[] temp = (T[]) new Object[data.length * 2];
        System.arraycopy(data, 0, temp, 0, data.length);
        data = temp;
    }

    public int get_size() {
        return this.size;
    }

    public T get_by_ind(int ind) {
        if (ind < 0 || ind >= size) {
            throw new IndexOutOfBoundsException("Wrong index");
        }
        return this.data[ind];
    }
}
