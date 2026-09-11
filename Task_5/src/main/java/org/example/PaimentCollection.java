package org.example;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * A dynamic array-based collection of {@link Paiment} objects.
 * <p>
 * Implements {@link Iterable} to support the enhanced {@code for} loop
 * and explicit iteration via {@link #iterator()}. The iterator supports
 * element removal through {@link Iterator#remove()}.
 *
 * @author Ivan Mikholap
 * @version 1.0
 */
public class PaimentCollection implements Iterable<Paiment> {

    /**
     * Internal array that stores the elements of this collection.
     * <p>
     * Grows automatically when the number of stored elements reaches
     * its current capacity. Unused slots are {@code null}.
     */
    private Paiment[] items;

    /**
     * Number of elements currently stored in this collection.
     * <p>
     * Always in the range {@code 0..items.length}. Elements at indices
     * {@code >= size} are unused and typically {@code null}.
     */
    private int size;

    /**
     * Constructs an empty collection with an initial capacity of 10.
     */
    public PaimentCollection() {
        this.items = new Paiment[10];
        this.size = 0;
    }

    /**
     * Constructs an empty collection with the specified initial capacity.
     *
     * @param capacity the initial capacity; must be non-negative
     * @throws IllegalArgumentException if {@code capacity} is negative
     */
    public PaimentCollection(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity must be non-negative");
        }
        this.items = new Paiment[capacity];
        this.size = 0;
    }

    /**
     * Appends the specified payment to the end of this collection.
     * The internal array grows automatically when full.
     *
     * @param paiment the payment to add; must not be {@code null}
     * @throws IllegalArgumentException if {@code paiment} is {@code null}
     */
    public void add(Paiment paiment) {
        if (paiment == null) {
            throw new IllegalArgumentException("Paiment must not be null");
        }
        if (size == items.length) {
            grow();
        }
        items[size++] = paiment;
    }

    /**
     * Doubles the capacity of the internal array
     * (or sets it to 10 if the current capacity is 0).
     */
    private void grow() {
        int newCapacity = items.length == 0 ? 10 : items.length * 2;
        Paiment[] newItems = new Paiment[newCapacity];
        System.arraycopy(items, 0, newItems, 0, size);
        items = newItems;
    }

    /**
     * Returns the number of elements in this collection.
     *
     * @return the number of stored payments
     */
    public int size() {
        return size;
    }

    /**
     * Returns the element at the specified position.
     *
     * @param index the index of the element to return
     * @return the payment at the specified position
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    public Paiment get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        return items[index];
    }

    /**
     * Returns an iterator over the elements in this collection
     * in proper sequence. The returned iterator supports removal.
     *
     * @return an iterator over the payments in this collection
     */
    @Override
    public Iterator<Paiment> iterator() {
        return new PaimentIterator();
    }

    /**
     * Iterator implementation for {@link PaimentCollection}.
     */
    private class PaimentIterator implements Iterator<Paiment> {

        private int cursor = 0;
        private int lastReturned = -1;

        /**
         * {@inheritDoc}
         */
        @Override
        public boolean hasNext() {
            return cursor < size;
        }

        /**
         * {@inheritDoc}
         *
         * @throws NoSuchElementException if there are no more elements
         */
        @Override
        public Paiment next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            lastReturned = cursor;
            return items[cursor++];
        }

        /**
         * {@inheritDoc}
         *
         * @throws IllegalStateException if {@link #next()} has not been called yet
         */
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