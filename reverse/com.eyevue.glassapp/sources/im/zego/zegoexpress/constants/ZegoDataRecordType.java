package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoDataRecordType {
    DEFAULT(0),
    ONLY_AUDIO(1),
    ONLY_VIDEO(2),
    AUDIO_AND_VIDEO(3);

    private int value;

    ZegoDataRecordType(int value) {
        this.value = value;
    }

    public static ZegoDataRecordType getZegoDataRecordType(int value) {
        try {
            ZegoDataRecordType zegoDataRecordType = DEFAULT;
            if (zegoDataRecordType.value == value) {
                return zegoDataRecordType;
            }
            ZegoDataRecordType zegoDataRecordType2 = ONLY_AUDIO;
            if (zegoDataRecordType2.value == value) {
                return zegoDataRecordType2;
            }
            ZegoDataRecordType zegoDataRecordType3 = ONLY_VIDEO;
            if (zegoDataRecordType3.value == value) {
                return zegoDataRecordType3;
            }
            ZegoDataRecordType zegoDataRecordType4 = AUDIO_AND_VIDEO;
            if (zegoDataRecordType4.value == value) {
                return zegoDataRecordType4;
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
