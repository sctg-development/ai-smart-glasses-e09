package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoTrafficControlProperty {
    BASIC(0),
    ADAPTIVE_FPS(1),
    ADAPTIVE_RESOLUTION(2),
    ADAPTIVE_AUDIO_BITRATE(4);

    private int value;

    ZegoTrafficControlProperty(int value) {
        this.value = value;
    }

    public static ZegoTrafficControlProperty getZegoTrafficControlProperty(int value) {
        try {
            ZegoTrafficControlProperty zegoTrafficControlProperty = BASIC;
            if (zegoTrafficControlProperty.value == value) {
                return zegoTrafficControlProperty;
            }
            ZegoTrafficControlProperty zegoTrafficControlProperty2 = ADAPTIVE_FPS;
            if (zegoTrafficControlProperty2.value == value) {
                return zegoTrafficControlProperty2;
            }
            ZegoTrafficControlProperty zegoTrafficControlProperty3 = ADAPTIVE_RESOLUTION;
            if (zegoTrafficControlProperty3.value == value) {
                return zegoTrafficControlProperty3;
            }
            ZegoTrafficControlProperty zegoTrafficControlProperty4 = ADAPTIVE_AUDIO_BITRATE;
            if (zegoTrafficControlProperty4.value == value) {
                return zegoTrafficControlProperty4;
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
