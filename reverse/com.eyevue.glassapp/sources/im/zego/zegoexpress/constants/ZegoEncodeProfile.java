package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoEncodeProfile {
    DEFAULT(0),
    BASELINE(1),
    MAIN(2),
    HIGH(3);

    private int value;

    ZegoEncodeProfile(int value) {
        this.value = value;
    }

    public static ZegoEncodeProfile getZegoEncodeProfile(int value) {
        try {
            ZegoEncodeProfile zegoEncodeProfile = DEFAULT;
            if (zegoEncodeProfile.value == value) {
                return zegoEncodeProfile;
            }
            ZegoEncodeProfile zegoEncodeProfile2 = BASELINE;
            if (zegoEncodeProfile2.value == value) {
                return zegoEncodeProfile2;
            }
            ZegoEncodeProfile zegoEncodeProfile3 = MAIN;
            if (zegoEncodeProfile3.value == value) {
                return zegoEncodeProfile3;
            }
            ZegoEncodeProfile zegoEncodeProfile4 = HIGH;
            if (zegoEncodeProfile4.value == value) {
                return zegoEncodeProfile4;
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
