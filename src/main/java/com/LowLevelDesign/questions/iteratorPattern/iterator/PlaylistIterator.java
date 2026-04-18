package com.LowLevelDesign.questions.iteratorPattern.iterator;

import com.LowLevelDesign.questions.iteratorPattern.iterator.iterable.Song;

import java.util.List;

public class PlaylistIterator implements Iterator<Song>{
    private List<Song> vec;
    private int index = 0;

    public PlaylistIterator(List<Song> v) {
        vec = v;
    }

    public boolean hasNext() {
        return index < vec.size();
    }

    public Song next() {
        return vec.get(index++);
    }
}
