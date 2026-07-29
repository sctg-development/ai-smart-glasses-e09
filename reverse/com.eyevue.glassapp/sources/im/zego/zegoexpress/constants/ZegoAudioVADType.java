package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioVADType {
    NOISE(0),
    SPEECH(1);

    private int value;

    ZegoAudioVADType(int value) {
        this.value = value;
    }

    public static ZegoAudioVADType getZegoAudioVADType(int value) {
        try {
            ZegoAudioVADType zegoAudioVADType = NOISE;
            if (zegoAudioVADType.value == value) {
                return zegoAudioVADType;
            }
            ZegoAudioVADType zegoAudioVADType2 = SPEECH;
            if (zegoAudioVADType2.value == value) {
                return zegoAudioVADType2;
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
