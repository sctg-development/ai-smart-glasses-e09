package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoBeautifyFeature {
    NONE(0),
    POLISH(1),
    WHITEN(2),
    SKIN_WHITEN(4),
    SHARPEN(8);

    private int value;

    ZegoBeautifyFeature(int value) {
        this.value = value;
    }

    public static ZegoBeautifyFeature getZegoBeautifyFeature(int value) {
        try {
            ZegoBeautifyFeature zegoBeautifyFeature = NONE;
            if (zegoBeautifyFeature.value == value) {
                return zegoBeautifyFeature;
            }
            ZegoBeautifyFeature zegoBeautifyFeature2 = POLISH;
            if (zegoBeautifyFeature2.value == value) {
                return zegoBeautifyFeature2;
            }
            ZegoBeautifyFeature zegoBeautifyFeature3 = WHITEN;
            if (zegoBeautifyFeature3.value == value) {
                return zegoBeautifyFeature3;
            }
            ZegoBeautifyFeature zegoBeautifyFeature4 = SKIN_WHITEN;
            if (zegoBeautifyFeature4.value == value) {
                return zegoBeautifyFeature4;
            }
            ZegoBeautifyFeature zegoBeautifyFeature5 = SHARPEN;
            if (zegoBeautifyFeature5.value == value) {
                return zegoBeautifyFeature5;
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
