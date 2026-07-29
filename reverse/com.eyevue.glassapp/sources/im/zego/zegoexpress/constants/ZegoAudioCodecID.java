package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoAudioCodecID {
    DEFAULT(0),
    NORMAL(1),
    NORMAL2(2),
    NORMAL3(3),
    LOW(4),
    LOW2(5),
    LOW3(6);

    private int value;

    ZegoAudioCodecID(int value) {
        this.value = value;
    }

    public static ZegoAudioCodecID getZegoAudioCodecID(int value) {
        try {
            ZegoAudioCodecID zegoAudioCodecID = DEFAULT;
            if (zegoAudioCodecID.value == value) {
                return zegoAudioCodecID;
            }
            ZegoAudioCodecID zegoAudioCodecID2 = NORMAL;
            if (zegoAudioCodecID2.value == value) {
                return zegoAudioCodecID2;
            }
            ZegoAudioCodecID zegoAudioCodecID3 = NORMAL2;
            if (zegoAudioCodecID3.value == value) {
                return zegoAudioCodecID3;
            }
            ZegoAudioCodecID zegoAudioCodecID4 = NORMAL3;
            if (zegoAudioCodecID4.value == value) {
                return zegoAudioCodecID4;
            }
            ZegoAudioCodecID zegoAudioCodecID5 = LOW;
            if (zegoAudioCodecID5.value == value) {
                return zegoAudioCodecID5;
            }
            ZegoAudioCodecID zegoAudioCodecID6 = LOW2;
            if (zegoAudioCodecID6.value == value) {
                return zegoAudioCodecID6;
            }
            ZegoAudioCodecID zegoAudioCodecID7 = LOW3;
            if (zegoAudioCodecID7.value == value) {
                return zegoAudioCodecID7;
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
