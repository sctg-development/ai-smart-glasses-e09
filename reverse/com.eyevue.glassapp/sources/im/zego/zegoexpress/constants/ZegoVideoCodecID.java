package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoCodecID {
    DEFAULT(0),
    SVC(1),
    VP8(2),
    H265(3),
    H264_DUAL_STREAM(4),
    UNKNOWN(100);

    private int value;

    ZegoVideoCodecID(int value) {
        this.value = value;
    }

    public static ZegoVideoCodecID getZegoVideoCodecID(int value) {
        try {
            ZegoVideoCodecID zegoVideoCodecID = DEFAULT;
            if (zegoVideoCodecID.value == value) {
                return zegoVideoCodecID;
            }
            ZegoVideoCodecID zegoVideoCodecID2 = SVC;
            if (zegoVideoCodecID2.value == value) {
                return zegoVideoCodecID2;
            }
            ZegoVideoCodecID zegoVideoCodecID3 = VP8;
            if (zegoVideoCodecID3.value == value) {
                return zegoVideoCodecID3;
            }
            ZegoVideoCodecID zegoVideoCodecID4 = H265;
            if (zegoVideoCodecID4.value == value) {
                return zegoVideoCodecID4;
            }
            ZegoVideoCodecID zegoVideoCodecID5 = H264_DUAL_STREAM;
            if (zegoVideoCodecID5.value == value) {
                return zegoVideoCodecID5;
            }
            ZegoVideoCodecID zegoVideoCodecID6 = UNKNOWN;
            if (zegoVideoCodecID6.value == value) {
                return zegoVideoCodecID6;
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
