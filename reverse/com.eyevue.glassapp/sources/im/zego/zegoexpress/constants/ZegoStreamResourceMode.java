package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamResourceMode {
    DEFAULT(0),
    ONLY_CDN(1),
    ONLY_L3(2),
    ONLY_RTC(3),
    CDN_PLUS(4),
    CUSTOM(5);

    private int value;

    ZegoStreamResourceMode(int value) {
        this.value = value;
    }

    public static ZegoStreamResourceMode getZegoStreamResourceMode(int value) {
        try {
            ZegoStreamResourceMode zegoStreamResourceMode = DEFAULT;
            if (zegoStreamResourceMode.value == value) {
                return zegoStreamResourceMode;
            }
            ZegoStreamResourceMode zegoStreamResourceMode2 = ONLY_CDN;
            if (zegoStreamResourceMode2.value == value) {
                return zegoStreamResourceMode2;
            }
            ZegoStreamResourceMode zegoStreamResourceMode3 = ONLY_L3;
            if (zegoStreamResourceMode3.value == value) {
                return zegoStreamResourceMode3;
            }
            ZegoStreamResourceMode zegoStreamResourceMode4 = ONLY_RTC;
            if (zegoStreamResourceMode4.value == value) {
                return zegoStreamResourceMode4;
            }
            ZegoStreamResourceMode zegoStreamResourceMode5 = CDN_PLUS;
            if (zegoStreamResourceMode5.value == value) {
                return zegoStreamResourceMode5;
            }
            ZegoStreamResourceMode zegoStreamResourceMode6 = CUSTOM;
            if (zegoStreamResourceMode6.value == value) {
                return zegoStreamResourceMode6;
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
