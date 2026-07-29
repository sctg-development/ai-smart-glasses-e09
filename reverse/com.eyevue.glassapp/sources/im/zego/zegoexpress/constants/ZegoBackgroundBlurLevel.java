package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoBackgroundBlurLevel {
    LOW(0),
    MEDIUM(1),
    HIGH(2);

    private int value;

    ZegoBackgroundBlurLevel(int value) {
        this.value = value;
    }

    public static ZegoBackgroundBlurLevel getZegoBackgroundBlurLevel(int value) {
        try {
            ZegoBackgroundBlurLevel zegoBackgroundBlurLevel = LOW;
            if (zegoBackgroundBlurLevel.value == value) {
                return zegoBackgroundBlurLevel;
            }
            ZegoBackgroundBlurLevel zegoBackgroundBlurLevel2 = MEDIUM;
            if (zegoBackgroundBlurLevel2.value == value) {
                return zegoBackgroundBlurLevel2;
            }
            ZegoBackgroundBlurLevel zegoBackgroundBlurLevel3 = HIGH;
            if (zegoBackgroundBlurLevel3.value == value) {
                return zegoBackgroundBlurLevel3;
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
