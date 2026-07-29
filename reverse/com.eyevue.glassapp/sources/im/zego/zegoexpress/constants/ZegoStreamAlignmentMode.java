package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamAlignmentMode {
    NONE(0),
    TRY(1);

    private int value;

    ZegoStreamAlignmentMode(int value) {
        this.value = value;
    }

    public static ZegoStreamAlignmentMode getZegoStreamAlignmentMode(int value) {
        try {
            ZegoStreamAlignmentMode zegoStreamAlignmentMode = NONE;
            if (zegoStreamAlignmentMode.value == value) {
                return zegoStreamAlignmentMode;
            }
            ZegoStreamAlignmentMode zegoStreamAlignmentMode2 = TRY;
            if (zegoStreamAlignmentMode2.value == value) {
                return zegoStreamAlignmentMode2;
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
