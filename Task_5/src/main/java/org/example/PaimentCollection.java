package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class PaimentCollection implements Iterable<Paiment> {

    private Paiment[] items;
    private int size;

    public PaimentCollection() {
        this.items = new Paiment[10];
        this.size = 0;
    }

    public PaimentCollection(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be non-negative");
        }
        this.items = new Paiment[capacity];
        this.size = 0;
    }

    public void add(Paiment paiment) {
        if (paiment == null) {
            throw new IllegalArgumentException("Paiment must not be null");
        }
        if (size == items.length) {
            grow();
        }
        items[size++] = paiment;
    }

    private void grow() {
        int newCapacity = items.length == 0 ? 10 : items.length * 2;
        Paiment[] newItems = new Paiment[newCapacity];
        System.arraycopy(items, 0, newItems, 0, size);
        items = newItems;
    }

    public int size() {
        return size;
    }

    public Paiment get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return items[index];
    }

    @Override
    public Iterator<Paiment> iterator() {
        return new PaimentIterator();
    }

    private class PaimentIterator implements Iterator<Paiment> {

        private int cursor = 0;
        private int lastReturned = -1;

        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        @Override
        public Paiment next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = cursor;
            return items[cursor++];
        }

        @Override
        public void remove() {
            if (lastReturned < 0) {
                throw new IllegalStateException("next() has not been called yet");
            }
            System.arraycopy(items, lastReturned + 1, items, lastReturned, size - lastReturned - 1);
            items[--size] = null;
            cursor = lastReturned;
            lastReturned = -1;
        }
    }
}