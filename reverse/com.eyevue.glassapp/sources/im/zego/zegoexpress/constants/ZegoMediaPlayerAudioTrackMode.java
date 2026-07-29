package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaPlayerAudioTrackMode {
    NORMAL(0),
    MULTIPLE(1);

    private int value;

    ZegoMediaPlayerAudioTrackMode(int value) {
        this.value = value;
    }

    public static ZegoMediaPlayerAudioTrackMode getZegoMediaPlayerAudioTrackMode(int value) {
        try {
            ZegoMediaPlayerAudioTrackMode zegoMediaPlayerAudioTrackMode = NORMAL;
            if (zegoMediaPlayerAudioTrackMode.value == value) {
                return zegoMediaPlayerAudioTrackMode;
            }
            ZegoMediaPlayerAudioTrackMode zegoMediaPlayerAudioTrackMode2 = MULTIPLE;
            if (zegoMediaPlayerAudioTrackMode2.value == value) {
                return zegoMediaPlayerAudioTrackMode2;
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
