package com.LowLevelDesign.questions.spotifySystemDesign.device;

import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.BluetoothSpeakerAPI;
import com.LowLevelDesign.questions.spotifySystemDesign.models.Song;

public class BluetoothSpeakerAdapter implements AudioOutputDevice {
    private BluetoothSpeakerAPI bluetoothApi;

    public BluetoothSpeakerAdapter(BluetoothSpeakerAPI api) {
        this.bluetoothApi = api;
    }

    @Override
    public void playAudio(Song song) {
        String payload = song.getTitle() + " by " + song.getArtist();
        bluetoothApi.playSoundViaBluetooth(payload);
    }
}
