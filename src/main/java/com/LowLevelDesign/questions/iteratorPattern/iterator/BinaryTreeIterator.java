package com.LowLevelDesign.questions.iteratorPattern.iterator;

import com.LowLevelDesign.questions.iteratorPattern.iterator.iterable.BinaryTree;

import java.util.ArrayDeque;
import java.util.Deque;

public class BinaryTreeIterator implements Iterator<Integer> {
    private Deque<BinaryTree> stk = new ArrayDeque<>();

    private void pushLefts(BinaryTree node) {
        while (node != null) {
            stk.push(node);
            node = node.left;
        }
    }

    public BinaryTreeIterator(BinaryTree root) {
        pushLefts(root);
    }

    public boolean hasNext() {
        return !stk.isEmpty();
    }

    public Integer next() {
        BinaryTree node = stk.pop();
        int val = node.data;
        if (node.right != null) {
            pushLefts(node.right);
        }
        return val;
    }
}
