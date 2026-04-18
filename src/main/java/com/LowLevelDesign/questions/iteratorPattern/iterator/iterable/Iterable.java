package com.LowLevelDesign.questions.iteratorPattern.iterator.iterable;

import com.LowLevelDesign.questions.iteratorPattern.iterator.Iterator;

public interface Iterable<T> {
    Iterator<T> getIterator();
}
