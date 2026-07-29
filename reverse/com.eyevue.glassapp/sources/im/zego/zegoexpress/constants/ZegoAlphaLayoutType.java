package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAlphaLayoutType {
    NONE(0),
    LEFT(1),
    RIGHT(2),
    BOTTOM(3),
    RIGHT_TOP(4);

    private int value;

    ZegoAlphaLayoutType(int value) {
        this.value = value;
    }

    public static ZegoAlphaLayoutType getZegoAlphaLayoutType(int value) {
        try {
            ZegoAlphaLayoutType zegoAlphaLayoutType = NONE;
            if (zegoAlphaLayoutType.value == value) {
                return zegoAlphaLayoutType;
            }
            ZegoAlphaLayoutType zegoAlphaLayoutType2 = LEFT;
            if (zegoAlphaLayoutType2.value == value) {
                return zegoAlphaLayoutType2;
            }
            ZegoAlphaLayoutType zegoAlphaLayoutType3 = RIGHT;
            if (zegoAlphaLayoutType3.value == value) {
                return zegoAlphaLayoutType3;
            }
            ZegoAlphaLayoutType zegoAlphaLayoutType4 = BOTTOM;
            if (zegoAlphaLayoutType4.value == value) {
                return zegoAlphaLayoutType4;
            }
            ZegoAlphaLayoutType zegoAlphaLayoutType5 = RIGHT_TOP;
            if (zegoAlphaLayoutType5.value == value) {
                return zegoAlphaLayoutType5;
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
