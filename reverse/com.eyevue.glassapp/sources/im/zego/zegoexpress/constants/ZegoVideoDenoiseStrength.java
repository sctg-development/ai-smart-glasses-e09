package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoDenoiseStrength {
    LIGHT(1),
    MEDIUM(2),
    HEAVY(3);

    private int value;

    ZegoVideoDenoiseStrength(int value) {
        this.value = value;
    }

    public static ZegoVideoDenoiseStrength getZegoVideoDenoiseStrength(int value) {
        try {
            ZegoVideoDenoiseStrength zegoVideoDenoiseStrength = LIGHT;
            if (zegoVideoDenoiseStrength.value == value) {
                return zegoVideoDenoiseStrength;
            }
            ZegoVideoDenoiseStrength zegoVideoDenoiseStrength2 = MEDIUM;
            if (zegoVideoDenoiseStrength2.value == value) {
                return zegoVideoDenoiseStrength2;
            }
            ZegoVideoDenoiseStrength zegoVideoDenoiseStrength3 = HEAVY;
            if (zegoVideoDenoiseStrength3.value == value) {
                return zegoVideoDenoiseStrength3;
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
