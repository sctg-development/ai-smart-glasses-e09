package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoDumpDataType {
    AUDIO(0);

    private int value;

    ZegoDumpDataType(int value) {
        this.value = value;
    }

    public static ZegoDumpDataType getZegoDumpDataType(int value) {
        try {
            ZegoDumpDataType zegoDumpDataType = AUDIO;
            if (zegoDumpDataType.value == value) {
                return zegoDumpDataType;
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
