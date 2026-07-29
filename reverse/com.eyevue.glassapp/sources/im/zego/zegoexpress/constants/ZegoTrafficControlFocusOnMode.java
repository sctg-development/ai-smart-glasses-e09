package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoTrafficControlFocusOnMode {
    ZEGO_TRAFFIC_CONTROL_FOUNS_ON_LOCAL_ONLY(0),
    ZEGO_TRAFFIC_CONTROL_FOUNS_ON_REMOTE(1);

    private int value;

    ZegoTrafficControlFocusOnMode(int value) {
        this.value = value;
    }

    public static ZegoTrafficControlFocusOnMode getZegoTrafficControlFocusOnMode(int value) {
        try {
            ZegoTrafficControlFocusOnMode zegoTrafficControlFocusOnMode = ZEGO_TRAFFIC_CONTROL_FOUNS_ON_LOCAL_ONLY;
            if (zegoTrafficControlFocusOnMode.value == value) {
                return zegoTrafficControlFocusOnMode;
            }
            ZegoTrafficControlFocusOnMode zegoTrafficControlFocusOnMode2 = ZEGO_TRAFFIC_CONTROL_FOUNS_ON_REMOTE;
            if (zegoTrafficControlFocusOnMode2.value == value) {
                return zegoTrafficControlFocusOnMode2;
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
