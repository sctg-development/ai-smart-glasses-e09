package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoPlayerState {
    NO_PLAY(0),
    PLAY_REQUESTING(1),
    PLAYING(2);

    private int value;

    ZegoPlayerState(int value) {
        this.value = value;
    }

    public static ZegoPlayerState getZegoPlayerState(int value) {
        try {
            ZegoPlayerState zegoPlayerState = NO_PLAY;
            if (zegoPlayerState.value == value) {
                return zegoPlayerState;
            }
            ZegoPlayerState zegoPlayerState2 = PLAY_REQUESTING;
            if (zegoPlayerState2.value == value) {
                return zegoPlayerState2;
            }
            ZegoPlayerState zegoPlayerState3 = PLAYING;
            if (zegoPlayerState3.value == value) {
                return zegoPlayerState3;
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
