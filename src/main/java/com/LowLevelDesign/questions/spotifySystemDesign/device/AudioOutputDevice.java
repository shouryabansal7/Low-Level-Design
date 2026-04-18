package com.LowLevelDesign.questions.spotifySystemDesign.device;

import com.LowLevelDesign.questions.spotifySystemDesign.models.Song;

public interface AudioOutputDevice {
    void playAudio(Song song);
}
