package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoViewMode {
    ASPECT_FIT(0),
    ASPECT_FILL(1),
    SCALE_TO_FILL(2);

    private int value;

    ZegoViewMode(int value) {
        this.value = value;
    }

    public static ZegoViewMode getZegoViewMode(int value) {
        try {
            ZegoViewMode zegoViewMode = ASPECT_FIT;
            if (zegoViewMode.value == value) {
                return zegoViewMode;
            }
            ZegoViewMode zegoViewMode2 = ASPECT_FILL;
            if (zegoViewMode2.value == value) {
                return zegoViewMode2;
            }
            ZegoViewMode zegoViewMode3 = SCALE_TO_FILL;
            if (zegoViewMode3.value == value) {
                return zegoViewMode3;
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
