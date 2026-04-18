package com.LowLevelDesign.questions.spotifySystemDesign.factory;

import com.LowLevelDesign.questions.spotifySystemDesign.device.AudioOutputDevice;
import com.LowLevelDesign.questions.spotifySystemDesign.device.BluetoothSpeakerAdapter;
import com.LowLevelDesign.questions.spotifySystemDesign.device.HeadphonesAdapter;
import com.LowLevelDesign.questions.spotifySystemDesign.device.WiredSpeakerAdapter;
import com.LowLevelDesign.questions.spotifySystemDesign.enums.DeviceType;
import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.BluetoothSpeakerAPI;
import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.HeadphonesAPI;
import com.LowLevelDesign.questions.spotifySystemDesign.externalSpeakerAPI.WiredSpeakerAPI;

public class DeviceFactory {
    public static AudioOutputDevice createDevice(DeviceType deviceType) {
        switch (deviceType) {
            case BLUETOOTH:
                return new BluetoothSpeakerAdapter(new BluetoothSpeakerAPI());
            case WIRED:
                return new WiredSpeakerAdapter(new WiredSpeakerAPI());
            case HEADPHONES:
            default:
                return new HeadphonesAdapter(new HeadphonesAPI());
        }
    }
}
