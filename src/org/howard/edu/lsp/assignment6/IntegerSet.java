package org.howard.edu.lsp.assignment6;

import java.util.TreeSet;

/**
 * Represents a mathematical set of integers.
 */
public class IntegerSet {

    private TreeSet<Integer> elements;

    public IntegerSet() {
        elements = new TreeSet<>();
    }

    /**
     * Removes all elements from this set.
     */
    public void clear() {
        elements.clear();
    }

    /**
     * Returns the number of unique elements.
     */
    public int length() {
        return elements.size();
    }

    /**
     * Determines whether this set contains the same elements as another set.
     */
    public boolean equals(IntegerSet b) {
        if (b == null) {
            return false;
        }

        return elements.equals(b.elements);
    }

    /**
     * Checks whether an integer belongs to this set.
     */
    public boolean contains(int value) {
        return elements.contains(value);
    }

    /**
     * Returns the largest integer in this set.
     * Throws IllegalStateException if the set is empty.
     */
    public int largest() {
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }

        return elements.last();
    }

    /**
     * Returns the smallest integer in this set.
     * Throws IllegalStateException if the set is empty.
     */
    public int smallest() {
        if (isEmpty()) {
            throw new IllegalStateException("Set is empty");
        }

        return elements.first();
    }

    /**
     * Adds an integer to this set.
     * Duplicate values are ignored.
     */
    public void add(int item) {
        elements.add(item);
    }

    /**
     * Removes an integer from this set.
     */
    public void remove(int item) {
        elements.remove(item);
    }

    /**
     * Returns a new set containing all elements from both sets.
     */
    public IntegerSet union(IntegerSet b) {
        IntegerSet result = new IntegerSet();

        result.elements.addAll(this.elements);
        result.elements.addAll(b.elements);

        return result;
    }

    /**
     * Returns a new set containing elements shared by both sets.
     */
    public IntegerSet intersect(IntegerSet b) {
        IntegerSet result = new IntegerSet();

        for (int item : elements) {
            if (b.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    /**
     * Returns a new set containing elements in this set but not in b.
     */
    public IntegerSet diff(IntegerSet b) {
        IntegerSet result = new IntegerSet();

        for (int item : elements) {
            if (!b.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    /**
     * Returns a new set containing elements in b but not in this set.
     */
    public IntegerSet complement(IntegerSet b) {
        IntegerSet result = new IntegerSet();

        for (int item : b.elements) {
            if (!this.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    /**
     * Determines whether this set is a subset of b.
     */
    public boolean isSubsetOf(IntegerSet b) {
        return b.elements.containsAll(this.elements);
    }

    /**
     * Determines whether the two sets have no elements in common.
     */
    public boolean isDisjoint(IntegerSet b) {
        for (int item : elements) {
            if (b.contains(item)) {
                return false;
            }
        }

        return true;
    }

    /**
     * Returns elements that occur in exactly one of the two sets.
     */
    public IntegerSet symmetricDiff(IntegerSet b) {
        IntegerSet result = new IntegerSet();

        for (int item : this.elements) {
            if (!b.contains(item)) {
                result.add(item);
            }
        }

        for (int item : b.elements) {
            if (!this.contains(item)) {
                result.add(item);
            }
        }

        return result;
    }

    /**
     * Checks whether this set contains no elements.
     */
    public boolean isEmpty() {
        return elements.isEmpty();
    }

    /**
     * Returns the elements in ascending order.
     */
    @Override
    public String toString() {
        return elements.toString();
    }
}
