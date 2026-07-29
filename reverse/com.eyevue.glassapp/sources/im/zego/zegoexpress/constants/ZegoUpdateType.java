package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoUpdateType {
    ADD(0),
    DELETE(1);

    private int value;

    ZegoUpdateType(int value) {
        this.value = value;
    }

    public static ZegoUpdateType getZegoUpdateType(int value) {
        try {
            ZegoUpdateType zegoUpdateType = ADD;
            if (zegoUpdateType.value == value) {
                return zegoUpdateType;
            }
            ZegoUpdateType zegoUpdateType2 = DELETE;
            if (zegoUpdateType2.value == value) {
                return zegoUpdateType2;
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
