package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoFrameFormat {
    Unknown(0),
    I420(1),
    NV12(2),
    NV21(3),
    BGRA32(4),
    RGBA32(5),
    ARGB32(6),
    ABGR32(7),
    I422(8),
    BGR24(9),
    RGB24(10);

    private int value;

    ZegoVideoFrameFormat(int value) {
        this.value = value;
    }

    public static ZegoVideoFrameFormat getZegoVideoFrameFormat(int value) {
        try {
            ZegoVideoFrameFormat zegoVideoFrameFormat = Unknown;
            if (zegoVideoFrameFormat.value == value) {
                return zegoVideoFrameFormat;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat2 = I420;
            if (zegoVideoFrameFormat2.value == value) {
                return zegoVideoFrameFormat2;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat3 = NV12;
            if (zegoVideoFrameFormat3.value == value) {
                return zegoVideoFrameFormat3;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat4 = NV21;
            if (zegoVideoFrameFormat4.value == value) {
                return zegoVideoFrameFormat4;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat5 = BGRA32;
            if (zegoVideoFrameFormat5.value == value) {
                return zegoVideoFrameFormat5;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat6 = RGBA32;
            if (zegoVideoFrameFormat6.value == value) {
                return zegoVideoFrameFormat6;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat7 = ARGB32;
            if (zegoVideoFrameFormat7.value == value) {
                return zegoVideoFrameFormat7;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat8 = ABGR32;
            if (zegoVideoFrameFormat8.value == value) {
                return zegoVideoFrameFormat8;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat9 = I422;
            if (zegoVideoFrameFormat9.value == value) {
                return zegoVideoFrameFormat9;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat10 = BGR24;
            if (zegoVideoFrameFormat10.value == value) {
                return zegoVideoFrameFormat10;
            }
            ZegoVideoFrameFormat zegoVideoFrameFormat11 = RGB24;
            if (zegoVideoFrameFormat11.value == value) {
                return zegoVideoFrameFormat11;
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
