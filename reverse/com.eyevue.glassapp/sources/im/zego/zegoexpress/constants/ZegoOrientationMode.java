package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoOrientationMode {
    CUSTOM(0),
    ADAPTION(1),
    ALIGNMENT(2),
    FIXED_RESOLUTION_RATIO(3);

    private int value;

    ZegoOrientationMode(int value) {
        this.value = value;
    }

    public static ZegoOrientationMode getZegoOrientationMode(int value) {
        try {
            ZegoOrientationMode zegoOrientationMode = CUSTOM;
            if (zegoOrientationMode.value == value) {
                return zegoOrientationMode;
            }
            ZegoOrientationMode zegoOrientationMode2 = ADAPTION;
            if (zegoOrientationMode2.value == value) {
                return zegoOrientationMode2;
            }
            ZegoOrientationMode zegoOrientationMode3 = ALIGNMENT;
            if (zegoOrientationMode3.value == value) {
                return zegoOrientationMode3;
            }
            ZegoOrientationMode zegoOrientationMode4 = FIXED_RESOLUTION_RATIO;
            if (zegoOrientationMode4.value == value) {
                return zegoOrientationMode4;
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
