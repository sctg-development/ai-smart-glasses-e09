package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoProcessedDataUsageType {
    PREVIEW(0),
    PUBLISH(1),
    BOTH(2);

    private int value;

    ZegoProcessedDataUsageType(int value) {
        this.value = value;
    }

    public static ZegoProcessedDataUsageType getZegoProcessedDataUsageType(int value) {
        try {
            ZegoProcessedDataUsageType zegoProcessedDataUsageType = PREVIEW;
            if (zegoProcessedDataUsageType.value == value) {
                return zegoProcessedDataUsageType;
            }
            ZegoProcessedDataUsageType zegoProcessedDataUsageType2 = PUBLISH;
            if (zegoProcessedDataUsageType2.value == value) {
                return zegoProcessedDataUsageType2;
            }
            ZegoProcessedDataUsageType zegoProcessedDataUsageType3 = BOTH;
            if (zegoProcessedDataUsageType3.value == value) {
                return zegoProcessedDataUsageType3;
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
