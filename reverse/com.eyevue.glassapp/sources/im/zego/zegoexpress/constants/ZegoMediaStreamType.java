package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoMediaStreamType {
    AUDIO(0),
    VIDEO(1),
    AV(2);

    private int value;

    ZegoMediaStreamType(int value) {
        this.value = value;
    }

    public static ZegoMediaStreamType getZegoMediaStreamType(int value) {
        try {
            ZegoMediaStreamType zegoMediaStreamType = AUDIO;
            if (zegoMediaStreamType.value == value) {
                return zegoMediaStreamType;
            }
            ZegoMediaStreamType zegoMediaStreamType2 = VIDEO;
            if (zegoMediaStreamType2.value == value) {
                return zegoMediaStreamType2;
            }
            ZegoMediaStreamType zegoMediaStreamType3 = AV;
            if (zegoMediaStreamType3.value == value) {
                return zegoMediaStreamType3;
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
