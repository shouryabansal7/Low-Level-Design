package com.LowLevelDesign.questions.spotifySystemDesign.device;

import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.WiredSpeakerAPI;
import com.LowLevelDesign.questions.spotifySystemDesign.models.Song;

public class WiredSpeakerAdapter implements AudioOutputDevice {
    private WiredSpeakerAPI wiredApi;

    public WiredSpeakerAdapter(WiredSpeakerAPI api) {
        this.wiredApi = api;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        wiredApi.playSoundViaCable(payload);
    }
}
