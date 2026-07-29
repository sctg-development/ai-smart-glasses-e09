package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoSEIType {
    ZEGO_DEFINED(0),
    USER_UNREGISTER(1);

    private int value;

    ZegoSEIType(int value) {
        this.value = value;
    }

    public static ZegoSEIType getZegoSEIType(int value) {
        try {
            ZegoSEIType zegoSEIType = ZEGO_DEFINED;
            if (zegoSEIType.value == value) {
                return zegoSEIType;
            }
            ZegoSEIType zegoSEIType2 = USER_UNREGISTER;
            if (zegoSEIType2.value == value) {
                return zegoSEIType2;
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
