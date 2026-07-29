package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamResourceSwitchMode {
    DEFAULT(0),
    SWITCH_TO_RTC(1),
    KEEP_ORIGINAL(2);

    private int value;

    ZegoStreamResourceSwitchMode(int value) {
        this.value = value;
    }

    public static ZegoStreamResourceSwitchMode getZegoStreamResourceSwitchMode(int value) {
        try {
            ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode = DEFAULT;
            if (zegoStreamResourceSwitchMode.value == value) {
                return zegoStreamResourceSwitchMode;
            }
            ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode2 = SWITCH_TO_RTC;
            if (zegoStreamResourceSwitchMode2.value == value) {
                return zegoStreamResourceSwitchMode2;
            }
            ZegoStreamResourceSwitchMode zegoStreamResourceSwitchMode3 = KEEP_ORIGINAL;
            if (zegoStreamResourceSwitchMode3.value == value) {
                return zegoStreamResourceSwitchMode3;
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
