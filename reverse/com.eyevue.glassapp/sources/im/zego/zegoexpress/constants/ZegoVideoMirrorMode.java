package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoMirrorMode {
    ONLY_PREVIEW_MIRROR(0),
    BOTH_MIRROR(1),
    NO_MIRROR(2),
    ONLY_PUBLISH_MIRROR(3);

    private int value;

    ZegoVideoMirrorMode(int value) {
        this.value = value;
    }

    public static ZegoVideoMirrorMode getZegoVideoMirrorMode(int value) {
        try {
            ZegoVideoMirrorMode zegoVideoMirrorMode = ONLY_PREVIEW_MIRROR;
            if (zegoVideoMirrorMode.value == value) {
                return zegoVideoMirrorMode;
            }
            ZegoVideoMirrorMode zegoVideoMirrorMode2 = BOTH_MIRROR;
            if (zegoVideoMirrorMode2.value == value) {
                return zegoVideoMirrorMode2;
            }
            ZegoVideoMirrorMode zegoVideoMirrorMode3 = NO_MIRROR;
            if (zegoVideoMirrorMode3.value == value) {
                return zegoVideoMirrorMode3;
            }
            ZegoVideoMirrorMode zegoVideoMirrorMode4 = ONLY_PUBLISH_MIRROR;
            if (zegoVideoMirrorMode4.value == value) {
                return zegoVideoMirrorMode4;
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
