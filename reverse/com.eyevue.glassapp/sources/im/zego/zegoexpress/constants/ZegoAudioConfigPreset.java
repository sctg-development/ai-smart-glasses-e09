package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioConfigPreset {
    BASIC_QUALITY(0),
    STANDARD_QUALITY(1),
    STANDARD_QUALITY_STEREO(2),
    HIGH_QUALITY(3),
    HIGH_QUALITY_STEREO(4);

    private int value;

    ZegoAudioConfigPreset(int value) {
        this.value = value;
    }

    public static ZegoAudioConfigPreset getZegoAudioConfigPreset(int value) {
        try {
            ZegoAudioConfigPreset zegoAudioConfigPreset = BASIC_QUALITY;
            if (zegoAudioConfigPreset.value == value) {
                return zegoAudioConfigPreset;
            }
            ZegoAudioConfigPreset zegoAudioConfigPreset2 = STANDARD_QUALITY;
            if (zegoAudioConfigPreset2.value == value) {
                return zegoAudioConfigPreset2;
            }
            ZegoAudioConfigPreset zegoAudioConfigPreset3 = STANDARD_QUALITY_STEREO;
            if (zegoAudioConfigPreset3.value == value) {
                return zegoAudioConfigPreset3;
            }
            ZegoAudioConfigPreset zegoAudioConfigPreset4 = HIGH_QUALITY;
            if (zegoAudioConfigPreset4.value == value) {
                return zegoAudioConfigPreset4;
            }
            ZegoAudioConfigPreset zegoAudioConfigPreset5 = HIGH_QUALITY_STEREO;
            if (zegoAudioConfigPreset5.value == value) {
                return zegoAudioConfigPreset5;
            }
            return null;
        } catch (Exception unused) {
            throw new RuntimeException("The enumeration cannot be found");
        }
    }

    public int value() {
        return this.value;
    }
}
