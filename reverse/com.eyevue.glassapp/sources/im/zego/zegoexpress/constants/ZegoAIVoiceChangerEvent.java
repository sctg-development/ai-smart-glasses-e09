package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAIVoiceChangerEvent {
    SUCCEED(0),
    BACKGROUND_PERFORMANCE_INSUFFICIENT(1),
    FOREGROUND_PERFORMANCE_INSUFFICIENT(2),
    OTHERS(3),
    SET_SPEAKER_FAILED(10);

    private int value;

    ZegoAIVoiceChangerEvent(int value) {
        this.value = value;
    }

    public static ZegoAIVoiceChangerEvent getZegoAIVoiceChangerEvent(int value) {
        try {
            ZegoAIVoiceChangerEvent zegoAIVoiceChangerEvent = SUCCEED;
            if (zegoAIVoiceChangerEvent.value == value) {
                return zegoAIVoiceChangerEvent;
            }
            ZegoAIVoiceChangerEvent zegoAIVoiceChangerEvent2 = BACKGROUND_PERFORMANCE_INSUFFICIENT;
            if (zegoAIVoiceChangerEvent2.value == value) {
                return zegoAIVoiceChangerEvent2;
            }
            ZegoAIVoiceChangerEvent zegoAIVoiceChangerEvent3 = FOREGROUND_PERFORMANCE_INSUFFICIENT;
            if (zegoAIVoiceChangerEvent3.value == value) {
                return zegoAIVoiceChangerEvent3;
            }
            ZegoAIVoiceChangerEvent zegoAIVoiceChangerEvent4 = OTHERS;
            if (zegoAIVoiceChangerEvent4.value == value) {
                return zegoAIVoiceChangerEvent4;
            }
            ZegoAIVoiceChangerEvent zegoAIVoiceChangerEvent5 = SET_SPEAKER_FAILED;
            if (zegoAIVoiceChangerEvent5.value == value) {
                return zegoAIVoiceChangerEvent5;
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
