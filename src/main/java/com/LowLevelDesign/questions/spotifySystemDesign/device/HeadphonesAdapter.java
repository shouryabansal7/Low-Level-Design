package com.LowLevelDesign.questions.spotifySystemDesign.device;

import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.HeadphonesAPI;
import com.LowLevelDesign.questions.spotifySystemDesign.models.Song;

public class HeadphonesAdapter implements AudioOutputDevice {
    private HeadphonesAPI headphonesApi;

    public HeadphonesAdapter(HeadphonesAPI api) {
        this.headphonesApi = api;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        headphonesApi.playSoundViaJack(payload);
    }
}
