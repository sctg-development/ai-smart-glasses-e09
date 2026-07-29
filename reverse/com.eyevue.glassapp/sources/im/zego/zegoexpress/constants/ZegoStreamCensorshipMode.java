package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamCensorshipMode {
    NONE(0),
    AUDIO(1),
    VIDEO(2),
    AUDIO_AND_VIDEO(3);

    private int value;

    ZegoStreamCensorshipMode(int value) {
        this.value = value;
    }

    public static ZegoStreamCensorshipMode getZegoStreamCensorshipMode(int value) {
        try {
            ZegoStreamCensorshipMode zegoStreamCensorshipMode = NONE;
            if (zegoStreamCensorshipMode.value == value) {
                return zegoStreamCensorshipMode;
            }
            ZegoStreamCensorshipMode zegoStreamCensorshipMode2 = AUDIO;
            if (zegoStreamCensorshipMode2.value == value) {
                return zegoStreamCensorshipMode2;
            }
            ZegoStreamCensorshipMode zegoStreamCensorshipMode3 = VIDEO;
            if (zegoStreamCensorshipMode3.value == value) {
                return zegoStreamCensorshipMode3;
            }
            ZegoStreamCensorshipMode zegoStreamCensorshipMode4 = AUDIO_AND_VIDEO;
            if (zegoStreamCensorshipMode4.value == value) {
                return zegoStreamCensorshipMode4;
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
