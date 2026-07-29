package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCameraExposureMode {
    AUTO_EXPOSURE(0),
    CONTINUOUS_AUTO_EXPOSURE(1);

    private int value;

    ZegoCameraExposureMode(int value) {
        this.value = value;
    }

    public static ZegoCameraExposureMode getZegoCameraExposureMode(int value) {
        try {
            ZegoCameraExposureMode zegoCameraExposureMode = AUTO_EXPOSURE;
            if (zegoCameraExposureMode.value == value) {
                return zegoCameraExposureMode;
            }
            ZegoCameraExposureMode zegoCameraExposureMode2 = CONTINUOUS_AUTO_EXPOSURE;
            if (zegoCameraExposureMode2.value == value) {
                return zegoCameraExposureMode2;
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
