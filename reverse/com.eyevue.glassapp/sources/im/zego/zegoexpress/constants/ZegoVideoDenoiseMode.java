package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoDenoiseMode {
    OFF(0),
    ON(1),
    AUTO(2);

    private int value;

    ZegoVideoDenoiseMode(int value) {
        this.value = value;
    }

    public static ZegoVideoDenoiseMode getZegoVideoDenoiseMode(int value) {
        try {
            ZegoVideoDenoiseMode zegoVideoDenoiseMode = OFF;
            if (zegoVideoDenoiseMode.value == value) {
                return zegoVideoDenoiseMode;
            }
            ZegoVideoDenoiseMode zegoVideoDenoiseMode2 = ON;
            if (zegoVideoDenoiseMode2.value == value) {
                return zegoVideoDenoiseMode2;
            }
            ZegoVideoDenoiseMode zegoVideoDenoiseMode3 = AUTO;
            if (zegoVideoDenoiseMode3.value == value) {
                return zegoVideoDenoiseMode3;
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
