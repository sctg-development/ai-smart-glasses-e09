package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoLowlightEnhancementMode {
    OFF(0),
    ON(1),
    AUTO(2);

    private int value;

    ZegoLowlightEnhancementMode(int value) {
        this.value = value;
    }

    public static ZegoLowlightEnhancementMode getZegoLowlightEnhancementMode(int value) {
        try {
            ZegoLowlightEnhancementMode zegoLowlightEnhancementMode = OFF;
            if (zegoLowlightEnhancementMode.value == value) {
                return zegoLowlightEnhancementMode;
            }
            ZegoLowlightEnhancementMode zegoLowlightEnhancementMode2 = ON;
            if (zegoLowlightEnhancementMode2.value == value) {
                return zegoLowlightEnhancementMode2;
            }
            ZegoLowlightEnhancementMode zegoLowlightEnhancementMode3 = AUTO;
            if (zegoLowlightEnhancementMode3.value == value) {
                return zegoLowlightEnhancementMode3;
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
