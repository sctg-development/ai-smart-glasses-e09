package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoDeviceType {
    UNKNOWN(0),
    CAMERA(1),
    MICROPHONE(2),
    SPEAKER(3),
    AUDIO_DEVICE(4),
    AUDIO_SESSION(5);

    private int value;

    ZegoDeviceType(int value) {
        this.value = value;
    }

    public static ZegoDeviceType getZegoDeviceType(int value) {
        try {
            ZegoDeviceType zegoDeviceType = UNKNOWN;
            if (zegoDeviceType.value == value) {
                return zegoDeviceType;
            }
            ZegoDeviceType zegoDeviceType2 = CAMERA;
            if (zegoDeviceType2.value == value) {
                return zegoDeviceType2;
            }
            ZegoDeviceType zegoDeviceType3 = MICROPHONE;
            if (zegoDeviceType3.value == value) {
                return zegoDeviceType3;
            }
            ZegoDeviceType zegoDeviceType4 = SPEAKER;
            if (zegoDeviceType4.value == value) {
                return zegoDeviceType4;
            }
            ZegoDeviceType zegoDeviceType5 = AUDIO_DEVICE;
            if (zegoDeviceType5.value == value) {
                return zegoDeviceType5;
            }
            ZegoDeviceType zegoDeviceType6 = AUDIO_SESSION;
            if (zegoDeviceType6.value == value) {
                return zegoDeviceType6;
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
