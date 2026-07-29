package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoBackendType {
    OPEN_GL2(0),
    OPEN_GL3(1);

    private int value;

    ZegoVideoBackendType(int value) {
        this.value = value;
    }

    public static ZegoVideoBackendType getZegoVideoBackendType(int value) {
        try {
            ZegoVideoBackendType zegoVideoBackendType = OPEN_GL2;
            if (zegoVideoBackendType.value == value) {
                return zegoVideoBackendType;
            }
            ZegoVideoBackendType zegoVideoBackendType2 = OPEN_GL3;
            if (zegoVideoBackendType2.value == value) {
                return zegoVideoBackendType2;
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
