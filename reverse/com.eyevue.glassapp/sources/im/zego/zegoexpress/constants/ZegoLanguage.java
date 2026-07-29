package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoLanguage {
    ENGLISH(0),
    CHINESE(1);

    private int value;

    ZegoLanguage(int value) {
        this.value = value;
    }

    public static ZegoLanguage getZegoLanguage(int value) {
        try {
            ZegoLanguage zegoLanguage = ENGLISH;
            if (zegoLanguage.value == value) {
                return zegoLanguage;
            }
            ZegoLanguage zegoLanguage2 = CHINESE;
            if (zegoLanguage2.value == value) {
                return zegoLanguage2;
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
