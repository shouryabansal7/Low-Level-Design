package com.LowLevelDesign.questions.iteratorPattern.iterator.iterable;

import com.LowLevelDesign.questions.iteratorPattern.iterator.Iterator;
import com.LowLevelDesign.questions.iteratorPattern.iterator.LinkedListIterator;

public class LinkedList implements Iterable<Integer> {
    public int data;
    public LinkedList next;

    public LinkedList(int value) {
        data = value;
        next = null;
    }

    public Iterator<Integer> getIterator() {
        return new LinkedListIterator(this);
    }
}
