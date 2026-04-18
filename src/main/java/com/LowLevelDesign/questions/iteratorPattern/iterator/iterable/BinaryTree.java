package com.LowLevelDesign.questions.iteratorPattern.iterator.iterable;

import com.LowLevelDesign.questions.iteratorPattern.iterator.BinaryTreeIterator;
import com.LowLevelDesign.questions.iteratorPattern.iterator.Iterator;

public class BinaryTree implements Iterable<Integer>{

    public int data;
    public BinaryTree left;
    public BinaryTree right;

    public BinaryTree(int value) {
        data = value;
        left = null;
        right = null;
    }

    public Iterator<Integer> getIterator() {
        return new BinaryTreeIterator(this);
    }
}
