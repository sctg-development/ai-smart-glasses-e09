package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMixerInputContentType {
    AUDIO(0),
    VIDEO(1),
    VIDEO_ONLY(2);

    private int value;

    ZegoMixerInputContentType(int value) {
        this.value = value;
    }

    public static ZegoMixerInputContentType getZegoMixerInputContentType(int value) {
        try {
            ZegoMixerInputContentType zegoMixerInputContentType = AUDIO;
            if (zegoMixerInputContentType.value == value) {
                return zegoMixerInputContentType;
            }
            ZegoMixerInputContentType zegoMixerInputContentType2 = VIDEO;
            if (zegoMixerInputContentType2.value == value) {
                return zegoMixerInputContentType2;
            }
            ZegoMixerInputContentType zegoMixerInputContentType3 = VIDEO_ONLY;
            if (zegoMixerInputContentType3.value == value) {
                return zegoMixerInputContentType3;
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
