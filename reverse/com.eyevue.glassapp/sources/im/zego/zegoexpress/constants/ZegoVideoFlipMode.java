package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoFlipMode {
    NONE(0),
    X(1),
    Y(2),
    XY(3);

    private int value;

    ZegoVideoFlipMode(int value) {
        this.value = value;
    }

    public static ZegoVideoFlipMode getZegoVideoFlipMode(int value) {
        try {
            ZegoVideoFlipMode zegoVideoFlipMode = NONE;
            if (zegoVideoFlipMode.value == value) {
                return zegoVideoFlipMode;
            }
            ZegoVideoFlipMode zegoVideoFlipMode2 = X;
            if (zegoVideoFlipMode2.value == value) {
                return zegoVideoFlipMode2;
            }
            ZegoVideoFlipMode zegoVideoFlipMode3 = Y;
            if (zegoVideoFlipMode3.value == value) {
                return zegoVideoFlipMode3;
            }
            ZegoVideoFlipMode zegoVideoFlipMode4 = XY;
            if (zegoVideoFlipMode4.value == value) {
                return zegoVideoFlipMode4;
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
