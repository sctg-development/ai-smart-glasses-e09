package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoTrafficControlMinVideoBitrateMode {
    NO_VIDEO(0),
    ULTRA_LOW_FPS(1);

    private int value;

    ZegoTrafficControlMinVideoBitrateMode(int value) {
        this.value = value;
    }

    public static ZegoTrafficControlMinVideoBitrateMode getZegoTrafficControlMinVideoBitrateMode(int value) {
        try {
            ZegoTrafficControlMinVideoBitrateMode zegoTrafficControlMinVideoBitrateMode = NO_VIDEO;
            if (zegoTrafficControlMinVideoBitrateMode.value == value) {
                return zegoTrafficControlMinVideoBitrateMode;
            }
            ZegoTrafficControlMinVideoBitrateMode zegoTrafficControlMinVideoBitrateMode2 = ULTRA_LOW_FPS;
            if (zegoTrafficControlMinVideoBitrateMode2.value == value) {
                return zegoTrafficControlMinVideoBitrateMode2;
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
