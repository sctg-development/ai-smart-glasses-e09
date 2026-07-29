package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRangeAudioMicrophoneState {
    OFF(0),
    TURNING_ON(1),
    ON(2);

    private int value;

    ZegoRangeAudioMicrophoneState(int value) {
        this.value = value;
    }

    public static ZegoRangeAudioMicrophoneState getZegoRangeAudioMicrophoneState(int value) {
        try {
            ZegoRangeAudioMicrophoneState zegoRangeAudioMicrophoneState = OFF;
            if (zegoRangeAudioMicrophoneState.value == value) {
                return zegoRangeAudioMicrophoneState;
            }
            ZegoRangeAudioMicrophoneState zegoRangeAudioMicrophoneState2 = TURNING_ON;
            if (zegoRangeAudioMicrophoneState2.value == value) {
                return zegoRangeAudioMicrophoneState2;
            }
            ZegoRangeAudioMicrophoneState zegoRangeAudioMicrophoneState3 = ON;
            if (zegoRangeAudioMicrophoneState3.value == value) {
                return zegoRangeAudioMicrophoneState3;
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
