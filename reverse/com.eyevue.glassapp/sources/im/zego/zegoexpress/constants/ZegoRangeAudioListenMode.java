package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRangeAudioListenMode {
    ALL(0),
    WORLD(1),
    TEAM(2);

    private int value;

    ZegoRangeAudioListenMode(int value) {
        this.value = value;
    }

    public static ZegoRangeAudioListenMode getZegoRangeAudioListenMode(int value) {
        try {
            ZegoRangeAudioListenMode zegoRangeAudioListenMode = ALL;
            if (zegoRangeAudioListenMode.value == value) {
                return zegoRangeAudioListenMode;
            }
            ZegoRangeAudioListenMode zegoRangeAudioListenMode2 = WORLD;
            if (zegoRangeAudioListenMode2.value == value) {
                return zegoRangeAudioListenMode2;
            }
            ZegoRangeAudioListenMode zegoRangeAudioListenMode3 = TEAM;
            if (zegoRangeAudioListenMode3.value == value) {
                return zegoRangeAudioListenMode3;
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
