package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMixImageCheckMode {
    NORMAL(0),
    PATH(1),
    NOTHING(2);

    private int value;

    ZegoMixImageCheckMode(int value) {
        this.value = value;
    }

    public static ZegoMixImageCheckMode getZegoMixImageCheckMode(int value) {
        try {
            ZegoMixImageCheckMode zegoMixImageCheckMode = NORMAL;
            if (zegoMixImageCheckMode.value == value) {
                return zegoMixImageCheckMode;
            }
            ZegoMixImageCheckMode zegoMixImageCheckMode2 = PATH;
            if (zegoMixImageCheckMode2.value == value) {
                return zegoMixImageCheckMode2;
            }
            ZegoMixImageCheckMode zegoMixImageCheckMode3 = NOTHING;
            if (zegoMixImageCheckMode3.value == value) {
                return zegoMixImageCheckMode3;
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
