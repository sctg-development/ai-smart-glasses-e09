package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaPlayerAudioChannel {
    LEFT(0),
    RIGHT(1),
    ALL(2);

    private int value;

    ZegoMediaPlayerAudioChannel(int value) {
        this.value = value;
    }

    public static ZegoMediaPlayerAudioChannel getZegoMediaPlayerAudioChannel(int value) {
        try {
            ZegoMediaPlayerAudioChannel zegoMediaPlayerAudioChannel = LEFT;
            if (zegoMediaPlayerAudioChannel.value == value) {
                return zegoMediaPlayerAudioChannel;
            }
            ZegoMediaPlayerAudioChannel zegoMediaPlayerAudioChannel2 = RIGHT;
            if (zegoMediaPlayerAudioChannel2.value == value) {
                return zegoMediaPlayerAudioChannel2;
            }
            ZegoMediaPlayerAudioChannel zegoMediaPlayerAudioChannel3 = ALL;
            if (zegoMediaPlayerAudioChannel3.value == value) {
                return zegoMediaPlayerAudioChannel3;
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
