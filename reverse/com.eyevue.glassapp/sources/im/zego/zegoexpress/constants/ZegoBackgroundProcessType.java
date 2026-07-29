package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoBackgroundProcessType {
    TRANSPARENT(0),
    COLOR(1),
    BLUR(2),
    IMAGE(3),
    VIDEO(4);

    private int value;

    ZegoBackgroundProcessType(int value) {
        this.value = value;
    }

    public static ZegoBackgroundProcessType getZegoBackgroundProcessType(int value) {
        try {
            ZegoBackgroundProcessType zegoBackgroundProcessType = TRANSPARENT;
            if (zegoBackgroundProcessType.value == value) {
                return zegoBackgroundProcessType;
            }
            ZegoBackgroundProcessType zegoBackgroundProcessType2 = COLOR;
            if (zegoBackgroundProcessType2.value == value) {
                return zegoBackgroundProcessType2;
            }
            ZegoBackgroundProcessType zegoBackgroundProcessType3 = BLUR;
            if (zegoBackgroundProcessType3.value == value) {
                return zegoBackgroundProcessType3;
            }
            ZegoBackgroundProcessType zegoBackgroundProcessType4 = IMAGE;
            if (zegoBackgroundProcessType4.value == value) {
                return zegoBackgroundProcessType4;
            }
            ZegoBackgroundProcessType zegoBackgroundProcessType5 = VIDEO;
            if (zegoBackgroundProcessType5.value == value) {
                return zegoBackgroundProcessType5;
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
