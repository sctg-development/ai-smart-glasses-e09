package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoEncodedFrameFormat {
    AVCC(0),
    AnnexB(1),
    VP8(2),
    HEVCAVCC(3),
    HEVCAnnexB(4);

    private int value;

    ZegoVideoEncodedFrameFormat(int value) {
        this.value = value;
    }

    public static ZegoVideoEncodedFrameFormat getZegoVideoEncodedFrameFormat(int value) {
        try {
            ZegoVideoEncodedFrameFormat zegoVideoEncodedFrameFormat = AVCC;
            if (zegoVideoEncodedFrameFormat.value == value) {
                return zegoVideoEncodedFrameFormat;
            }
            ZegoVideoEncodedFrameFormat zegoVideoEncodedFrameFormat2 = AnnexB;
            if (zegoVideoEncodedFrameFormat2.value == value) {
                return zegoVideoEncodedFrameFormat2;
            }
            ZegoVideoEncodedFrameFormat zegoVideoEncodedFrameFormat3 = VP8;
            if (zegoVideoEncodedFrameFormat3.value == value) {
                return zegoVideoEncodedFrameFormat3;
            }
            ZegoVideoEncodedFrameFormat zegoVideoEncodedFrameFormat4 = HEVCAVCC;
            if (zegoVideoEncodedFrameFormat4.value == value) {
                return zegoVideoEncodedFrameFormat4;
            }
            ZegoVideoEncodedFrameFormat zegoVideoEncodedFrameFormat5 = HEVCAnnexB;
            if (zegoVideoEncodedFrameFormat5.value == value) {
                return zegoVideoEncodedFrameFormat5;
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
