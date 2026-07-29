package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRangeAudioSpeakMode {
    ALL(0),
    WORLD(1),
    TEAM(2);

    private int value;

    ZegoRangeAudioSpeakMode(int value) {
        this.value = value;
    }

    public static ZegoRangeAudioSpeakMode getZegoRangeAudioSpeakMode(int value) {
        try {
            ZegoRangeAudioSpeakMode zegoRangeAudioSpeakMode = ALL;
            if (zegoRangeAudioSpeakMode.value == value) {
                return zegoRangeAudioSpeakMode;
            }
            ZegoRangeAudioSpeakMode zegoRangeAudioSpeakMode2 = WORLD;
            if (zegoRangeAudioSpeakMode2.value == value) {
                return zegoRangeAudioSpeakMode2;
            }
            ZegoRangeAudioSpeakMode zegoRangeAudioSpeakMode3 = TEAM;
            if (zegoRangeAudioSpeakMode3.value == value) {
                return zegoRangeAudioSpeakMode3;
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
