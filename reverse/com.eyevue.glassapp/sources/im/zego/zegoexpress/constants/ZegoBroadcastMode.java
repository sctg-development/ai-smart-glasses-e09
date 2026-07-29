package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoBroadcastMode {
    NONE(0),
    ALL(1);

    private int value;

    ZegoBroadcastMode(int value) {
        this.value = value;
    }

    public static ZegoBroadcastMode getZegoBroadcastMode(int value) {
        try {
            ZegoBroadcastMode zegoBroadcastMode = NONE;
            if (zegoBroadcastMode.value == value) {
                return zegoBroadcastMode;
            }
            ZegoBroadcastMode zegoBroadcastMode2 = ALL;
            if (zegoBroadcastMode2.value == value) {
                return zegoBroadcastMode2;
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
