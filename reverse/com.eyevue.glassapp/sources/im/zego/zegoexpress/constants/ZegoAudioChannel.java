package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioChannel {
    UNKNOWN(0),
    MONO(1),
    STEREO(2);

    private int value;

    ZegoAudioChannel(int value) {
        this.value = value;
    }

    public static ZegoAudioChannel getZegoAudioChannel(int value) {
        try {
            ZegoAudioChannel zegoAudioChannel = UNKNOWN;
            if (zegoAudioChannel.value == value) {
                return zegoAudioChannel;
            }
            ZegoAudioChannel zegoAudioChannel2 = MONO;
            if (zegoAudioChannel2.value == value) {
                return zegoAudioChannel2;
            }
            ZegoAudioChannel zegoAudioChannel3 = STEREO;
            if (zegoAudioChannel3.value == value) {
                return zegoAudioChannel3;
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
