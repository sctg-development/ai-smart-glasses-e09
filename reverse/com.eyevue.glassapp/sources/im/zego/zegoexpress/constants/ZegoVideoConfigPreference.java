package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoConfigPreference {
    SMOOTH(0),
    CLEAR(1),
    BALANCED(2);

    private int value;

    ZegoVideoConfigPreference(int value) {
        this.value = value;
    }

    public static ZegoVideoConfigPreference getZegoVideoConfigPreference(int value) {
        try {
            ZegoVideoConfigPreference zegoVideoConfigPreference = SMOOTH;
            if (zegoVideoConfigPreference.value == value) {
                return zegoVideoConfigPreference;
            }
            ZegoVideoConfigPreference zegoVideoConfigPreference2 = CLEAR;
            if (zegoVideoConfigPreference2.value == value) {
                return zegoVideoConfigPreference2;
            }
            ZegoVideoConfigPreference zegoVideoConfigPreference3 = BALANCED;
            if (zegoVideoConfigPreference3.value == value) {
                return zegoVideoConfigPreference3;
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
