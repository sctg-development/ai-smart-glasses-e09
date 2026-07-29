package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoNetworkMode {
    OFFLINE(0),
    UNKNOWN(1),
    ETHERNET(2),
    WIFI(3),
    MODE_2G(4),
    MODE_3G(5),
    MODE_4G(6),
    MODE_5G(7);

    private int value;

    ZegoNetworkMode(int value) {
        this.value = value;
    }

    public static ZegoNetworkMode getZegoNetworkMode(int value) {
        try {
            ZegoNetworkMode zegoNetworkMode = OFFLINE;
            if (zegoNetworkMode.value == value) {
                return zegoNetworkMode;
            }
            ZegoNetworkMode zegoNetworkMode2 = UNKNOWN;
            if (zegoNetworkMode2.value == value) {
                return zegoNetworkMode2;
            }
            ZegoNetworkMode zegoNetworkMode3 = ETHERNET;
            if (zegoNetworkMode3.value == value) {
                return zegoNetworkMode3;
            }
            ZegoNetworkMode zegoNetworkMode4 = WIFI;
            if (zegoNetworkMode4.value == value) {
                return zegoNetworkMode4;
            }
            ZegoNetworkMode zegoNetworkMode5 = MODE_2G;
            if (zegoNetworkMode5.value == value) {
                return zegoNetworkMode5;
            }
            ZegoNetworkMode zegoNetworkMode6 = MODE_3G;
            if (zegoNetworkMode6.value == value) {
                return zegoNetworkMode6;
            }
            ZegoNetworkMode zegoNetworkMode7 = MODE_4G;
            if (zegoNetworkMode7.value == value) {
                return zegoNetworkMode7;
            }
            ZegoNetworkMode zegoNetworkMode8 = MODE_5G;
            if (zegoNetworkMode8.value == value) {
                return zegoNetworkMode8;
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
