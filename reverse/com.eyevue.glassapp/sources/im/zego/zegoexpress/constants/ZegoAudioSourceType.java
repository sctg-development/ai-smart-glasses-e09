package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioSourceType {
    DEFAULT(0),
    CUSTOM(1),
    MEDIA_PLAYER(2),
    NONE(3),
    MICROPHONE(4),
    MAIN_PUBLISH_CHANNEL(5),
    SCREEN_CAPTURE(6);

    private int value;

    ZegoAudioSourceType(int value) {
        this.value = value;
    }

    public static ZegoAudioSourceType getZegoAudioSourceType(int value) {
        try {
            ZegoAudioSourceType zegoAudioSourceType = DEFAULT;
            if (zegoAudioSourceType.value == value) {
                return zegoAudioSourceType;
            }
            ZegoAudioSourceType zegoAudioSourceType2 = CUSTOM;
            if (zegoAudioSourceType2.value == value) {
                return zegoAudioSourceType2;
            }
            ZegoAudioSourceType zegoAudioSourceType3 = MEDIA_PLAYER;
            if (zegoAudioSourceType3.value == value) {
                return zegoAudioSourceType3;
            }
            ZegoAudioSourceType zegoAudioSourceType4 = NONE;
            if (zegoAudioSourceType4.value == value) {
                return zegoAudioSourceType4;
            }
            ZegoAudioSourceType zegoAudioSourceType5 = MICROPHONE;
            if (zegoAudioSourceType5.value == value) {
                return zegoAudioSourceType5;
            }
            ZegoAudioSourceType zegoAudioSourceType6 = MAIN_PUBLISH_CHANNEL;
            if (zegoAudioSourceType6.value == value) {
                return zegoAudioSourceType6;
            }
            ZegoAudioSourceType zegoAudioSourceType7 = SCREEN_CAPTURE;
            if (zegoAudioSourceType7.value == value) {
                return zegoAudioSourceType7;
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
