package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamQualityLevel {
    EXCELLENT(0),
    GOOD(1),
    MEDIUM(2),
    BAD(3),
    DIE(4),
    UNKNOWN(5);

    private int value;

    ZegoStreamQualityLevel(int value) {
        this.value = value;
    }

    public static ZegoStreamQualityLevel getZegoStreamQualityLevel(int value) {
        try {
            ZegoStreamQualityLevel zegoStreamQualityLevel = EXCELLENT;
            if (zegoStreamQualityLevel.value == value) {
                return zegoStreamQualityLevel;
            }
            ZegoStreamQualityLevel zegoStreamQualityLevel2 = GOOD;
            if (zegoStreamQualityLevel2.value == value) {
                return zegoStreamQualityLevel2;
            }
            ZegoStreamQualityLevel zegoStreamQualityLevel3 = MEDIUM;
            if (zegoStreamQualityLevel3.value == value) {
                return zegoStreamQualityLevel3;
            }
            ZegoStreamQualityLevel zegoStreamQualityLevel4 = BAD;
            if (zegoStreamQualityLevel4.value == value) {
                return zegoStreamQualityLevel4;
            }
            ZegoStreamQualityLevel zegoStreamQualityLevel5 = DIE;
            if (zegoStreamQualityLevel5.value == value) {
                return zegoStreamQualityLevel5;
            }
            ZegoStreamQualityLevel zegoStreamQualityLevel6 = UNKNOWN;
            if (zegoStreamQualityLevel6.value == value) {
                return zegoStreamQualityLevel6;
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
