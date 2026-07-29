package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoRateControlMode {
    CONSTANT_RATE(0),
    CONSTANT_QUALITY(1);

    private int value;

    ZegoVideoRateControlMode(int value) {
        this.value = value;
    }

    public static ZegoVideoRateControlMode getZegoVideoRateControlMode(int value) {
        try {
            ZegoVideoRateControlMode zegoVideoRateControlMode = CONSTANT_RATE;
            if (zegoVideoRateControlMode.value == value) {
                return zegoVideoRateControlMode;
            }
            ZegoVideoRateControlMode zegoVideoRateControlMode2 = CONSTANT_QUALITY;
            if (zegoVideoRateControlMode2.value == value) {
                return zegoVideoRateControlMode2;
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
