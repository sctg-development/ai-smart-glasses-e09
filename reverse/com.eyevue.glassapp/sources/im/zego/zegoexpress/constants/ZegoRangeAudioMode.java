package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRangeAudioMode {
    WORLD(0),
    TEAM(1),
    SECRET_TEAM(2);

    private int value;

    ZegoRangeAudioMode(int value) {
        this.value = value;
    }

    public static ZegoRangeAudioMode getZegoRangeAudioMode(int value) {
        try {
            ZegoRangeAudioMode zegoRangeAudioMode = WORLD;
            if (zegoRangeAudioMode.value == value) {
                return zegoRangeAudioMode;
            }
            ZegoRangeAudioMode zegoRangeAudioMode2 = TEAM;
            if (zegoRangeAudioMode2.value == value) {
                return zegoRangeAudioMode2;
            }
            ZegoRangeAudioMode zegoRangeAudioMode3 = SECRET_TEAM;
            if (zegoRangeAudioMode3.value == value) {
                return zegoRangeAudioMode3;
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
