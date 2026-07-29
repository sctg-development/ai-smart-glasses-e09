package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCreateItemMode {
    NO_BIND(0),
    BIND(1);

    private int value;

    ZegoCreateItemMode(int value) {
        this.value = value;
    }

    public static ZegoCreateItemMode getZegoCreateItemMode(int value) {
        try {
            ZegoCreateItemMode zegoCreateItemMode = NO_BIND;
            if (zegoCreateItemMode.value == value) {
                return zegoCreateItemMode;
            }
            ZegoCreateItemMode zegoCreateItemMode2 = BIND;
            if (zegoCreateItemMode2.value == value) {
                return zegoCreateItemMode2;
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
