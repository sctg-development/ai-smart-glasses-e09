package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoStreamType {
    DEFAULT(0),
    SMALL(1),
    BIG(2);

    private int value;

    ZegoVideoStreamType(int value) {
        this.value = value;
    }

    public static ZegoVideoStreamType getZegoVideoStreamType(int value) {
        try {
            ZegoVideoStreamType zegoVideoStreamType = DEFAULT;
            if (zegoVideoStreamType.value == value) {
                return zegoVideoStreamType;
            }
            ZegoVideoStreamType zegoVideoStreamType2 = SMALL;
            if (zegoVideoStreamType2.value == value) {
                return zegoVideoStreamType2;
            }
            ZegoVideoStreamType zegoVideoStreamType3 = BIG;
            if (zegoVideoStreamType3.value == value) {
                return zegoVideoStreamType3;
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
