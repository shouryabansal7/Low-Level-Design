package com.LowLevelDesign.questions.iteratorPattern.iterator;

import com.LowLevelDesign.questions.iteratorPattern.iterator.iterable.LinkedList;

import java.util.Objects;

public class LinkedListIterator implements Iterator<Integer>{
    private LinkedList current;

    public LinkedListIterator(com.LowLevelDesign.questions.iteratorPattern.iterator.iterable.LinkedList linkedList){
        current = linkedList;
    }

    @Override
    public boolean hasNext() {
        if(Objects.isNull(current)){
            return false;
        }
        return true;
    }

    @Override
    public Integer next() {
        int val = current.data;
        current = current.next;
        return val;
    }
}
