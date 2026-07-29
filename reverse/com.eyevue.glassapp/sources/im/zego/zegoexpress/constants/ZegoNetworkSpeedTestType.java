package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoNetworkSpeedTestType {
    UPLINK(0),
    DOWNLINK(1);

    private int value;

    ZegoNetworkSpeedTestType(int value) {
        this.value = value;
    }

    public static ZegoNetworkSpeedTestType getZegoNetworkSpeedTestType(int value) {
        try {
            ZegoNetworkSpeedTestType zegoNetworkSpeedTestType = UPLINK;
            if (zegoNetworkSpeedTestType.value == value) {
                return zegoNetworkSpeedTestType;
            }
            ZegoNetworkSpeedTestType zegoNetworkSpeedTestType2 = DOWNLINK;
            if (zegoNetworkSpeedTestType2.value == value) {
                return zegoNetworkSpeedTestType2;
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
