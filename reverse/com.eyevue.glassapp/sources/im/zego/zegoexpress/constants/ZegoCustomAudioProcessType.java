package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCustomAudioProcessType {
    REMOTE(0),
    CAPTURE(1),
    CAPTURE_AND_REMOTE(2);

    private int value;

    ZegoCustomAudioProcessType(int value) {
        this.value = value;
    }

    public static ZegoCustomAudioProcessType getZegoCustomAudioProcessType(int value) {
        try {
            ZegoCustomAudioProcessType zegoCustomAudioProcessType = REMOTE;
            if (zegoCustomAudioProcessType.value == value) {
                return zegoCustomAudioProcessType;
            }
            ZegoCustomAudioProcessType zegoCustomAudioProcessType2 = CAPTURE;
            if (zegoCustomAudioProcessType2.value == value) {
                return zegoCustomAudioProcessType2;
            }
            ZegoCustomAudioProcessType zegoCustomAudioProcessType3 = CAPTURE_AND_REMOTE;
            if (zegoCustomAudioProcessType3.value == value) {
                return zegoCustomAudioProcessType3;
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
