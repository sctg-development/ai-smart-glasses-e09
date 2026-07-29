package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoLiveAudioEffectMode {
    NONE(0),
    LOCAL(1),
    PUBLISH(2),
    ALL(3);

    private int value;

    ZegoLiveAudioEffectMode(int value) {
        this.value = value;
    }

    public static ZegoLiveAudioEffectMode getZegoLiveAudioEffectMode(int value) {
        try {
            ZegoLiveAudioEffectMode zegoLiveAudioEffectMode = NONE;
            if (zegoLiveAudioEffectMode.value == value) {
                return zegoLiveAudioEffectMode;
            }
            ZegoLiveAudioEffectMode zegoLiveAudioEffectMode2 = LOCAL;
            if (zegoLiveAudioEffectMode2.value == value) {
                return zegoLiveAudioEffectMode2;
            }
            ZegoLiveAudioEffectMode zegoLiveAudioEffectMode3 = PUBLISH;
            if (zegoLiveAudioEffectMode3.value == value) {
                return zegoLiveAudioEffectMode3;
            }
            ZegoLiveAudioEffectMode zegoLiveAudioEffectMode4 = ALL;
            if (zegoLiveAudioEffectMode4.value == value) {
                return zegoLiveAudioEffectMode4;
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
