package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaDataPublisherMode {
    BOTH_VIDEO_AND_AUDIO(0),
    ONLY_VIDEO(1);

    private int value;

    ZegoMediaDataPublisherMode(int value) {
        this.value = value;
    }

    public static ZegoMediaDataPublisherMode getZegoMediaDataPublisherMode(int value) {
        try {
            ZegoMediaDataPublisherMode zegoMediaDataPublisherMode = BOTH_VIDEO_AND_AUDIO;
            if (zegoMediaDataPublisherMode.value == value) {
                return zegoMediaDataPublisherMode;
            }
            ZegoMediaDataPublisherMode zegoMediaDataPublisherMode2 = ONLY_VIDEO;
            if (zegoMediaDataPublisherMode2.value == value) {
                return zegoMediaDataPublisherMode2;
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
