package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioEffectPlayState {
    NO_PLAY(0),
    PLAYING(1),
    PAUSING(2),
    PLAY_ENDED(3);

    private int value;

    ZegoAudioEffectPlayState(int value) {
        this.value = value;
    }

    public static ZegoAudioEffectPlayState getZegoAudioEffectPlayState(int value) {
        try {
            ZegoAudioEffectPlayState zegoAudioEffectPlayState = NO_PLAY;
            if (zegoAudioEffectPlayState.value == value) {
                return zegoAudioEffectPlayState;
            }
            ZegoAudioEffectPlayState zegoAudioEffectPlayState2 = PLAYING;
            if (zegoAudioEffectPlayState2.value == value) {
                return zegoAudioEffectPlayState2;
            }
            ZegoAudioEffectPlayState zegoAudioEffectPlayState3 = PAUSING;
            if (zegoAudioEffectPlayState3.value == value) {
                return zegoAudioEffectPlayState3;
            }
            ZegoAudioEffectPlayState zegoAudioEffectPlayState4 = PLAY_ENDED;
            if (zegoAudioEffectPlayState4.value == value) {
                return zegoAudioEffectPlayState4;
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
