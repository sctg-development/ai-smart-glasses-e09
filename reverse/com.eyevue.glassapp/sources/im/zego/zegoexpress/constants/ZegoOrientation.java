package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoOrientation {
    ORIENTATION_0(0),
    ORIENTATION_90(1),
    ORIENTATION_180(2),
    ORIENTATION_270(3);

    private int value;

    ZegoOrientation(int value) {
        this.value = value;
    }

    public static ZegoOrientation getZegoOrientation(int value) {
        try {
            ZegoOrientation zegoOrientation = ORIENTATION_0;
            if (zegoOrientation.value == value) {
                return zegoOrientation;
            }
            ZegoOrientation zegoOrientation2 = ORIENTATION_90;
            if (zegoOrientation2.value == value) {
                return zegoOrientation2;
            }
            ZegoOrientation zegoOrientation3 = ORIENTATION_180;
            if (zegoOrientation3.value == value) {
                return zegoOrientation3;
            }
            ZegoOrientation zegoOrientation4 = ORIENTATION_270;
            if (zegoOrientation4.value == value) {
                return zegoOrientation4;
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
