package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoFontType {
    SOURCE_HAN_SANS(0),
    ALIBABA_SANS(1),
    PANG_MEN_ZHENG_DAO_TITLE(2),
    HAPPY_ZCOOL(3);

    private int value;

    ZegoFontType(int value) {
        this.value = value;
    }

    public static ZegoFontType getZegoFontType(int value) {
        try {
            ZegoFontType zegoFontType = SOURCE_HAN_SANS;
            if (zegoFontType.value == value) {
                return zegoFontType;
            }
            ZegoFontType zegoFontType2 = ALIBABA_SANS;
            if (zegoFontType2.value == value) {
                return zegoFontType2;
            }
            ZegoFontType zegoFontType3 = PANG_MEN_ZHENG_DAO_TITLE;
            if (zegoFontType3.value == value) {
                return zegoFontType3;
            }
            ZegoFontType zegoFontType4 = HAPPY_ZCOOL;
            if (zegoFontType4.value == value) {
                return zegoFontType4;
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
