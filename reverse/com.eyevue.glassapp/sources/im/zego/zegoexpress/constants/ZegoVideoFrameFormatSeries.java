package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoVideoFrameFormatSeries {
    RGB(0),
    YUV(1);

    private int value;

    ZegoVideoFrameFormatSeries(int value) {
        this.value = value;
    }

    public static ZegoVideoFrameFormatSeries getZegoVideoFrameFormatSeries(int value) {
        try {
            ZegoVideoFrameFormatSeries zegoVideoFrameFormatSeries = RGB;
            if (zegoVideoFrameFormatSeries.value == value) {
                return zegoVideoFrameFormatSeries;
            }
            ZegoVideoFrameFormatSeries zegoVideoFrameFormatSeries2 = YUV;
            if (zegoVideoFrameFormatSeries2.value == value) {
                return zegoVideoFrameFormatSeries2;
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
