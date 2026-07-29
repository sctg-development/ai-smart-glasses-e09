package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCameraFocusMode {
    AUTO_FOCUS(0),
    CONTINUOUS_AUTO_FOCUS(1);

    private int value;

    ZegoCameraFocusMode(int value) {
        this.value = value;
    }

    public static ZegoCameraFocusMode getZegoCameraFocusMode(int value) {
        try {
            ZegoCameraFocusMode zegoCameraFocusMode = AUTO_FOCUS;
            if (zegoCameraFocusMode.value == value) {
                return zegoCameraFocusMode;
            }
            ZegoCameraFocusMode zegoCameraFocusMode2 = CONTINUOUS_AUTO_FOCUS;
            if (zegoCameraFocusMode2.value == value) {
                return zegoCameraFocusMode2;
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
