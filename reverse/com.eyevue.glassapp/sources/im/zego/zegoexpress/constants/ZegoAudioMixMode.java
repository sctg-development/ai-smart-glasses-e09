package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioMixMode {
    RAW(0),
    FOCUSED(1);

    private int value;

    ZegoAudioMixMode(int value) {
        this.value = value;
    }

    public static ZegoAudioMixMode getZegoAudioMixMode(int value) {
        try {
            ZegoAudioMixMode zegoAudioMixMode = RAW;
            if (zegoAudioMixMode.value == value) {
                return zegoAudioMixMode;
            }
            ZegoAudioMixMode zegoAudioMixMode2 = FOCUSED;
            if (zegoAudioMixMode2.value == value) {
                return zegoAudioMixMode2;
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
