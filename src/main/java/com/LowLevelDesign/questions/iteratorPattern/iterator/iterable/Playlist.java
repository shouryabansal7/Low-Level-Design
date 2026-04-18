package com.LowLevelDesign.questions.iteratorPattern.iterator.iterable;

import com.LowLevelDesign.questions.iteratorPattern.iterator.Iterator;
import com.LowLevelDesign.questions.iteratorPattern.iterator.PlaylistIterator;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    public List<Song> songs = new ArrayList<>();

    public void addSong(Song s) {
        songs.add(s);
    }

    public Iterator<Song> getIterator() {
        return new PlaylistIterator(songs);
    }
}
