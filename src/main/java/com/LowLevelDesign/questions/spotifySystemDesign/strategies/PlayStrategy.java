package com.LowLevelDesign.questions.spotifySystemDesign.strategies;

import com.LowLevelDesign.questions.spotifySystemDesign.models.Playlist;
import com.LowLevelDesign.questions.spotifySystemDesign.models.Song;

public interface PlayStrategy {
    void setPlaylist(Playlist playlist);
    Song next();
    boolean hasNext();
    Song previous();
    boolean hasPrevious();
    default void addToNext(Song song) {}
}
