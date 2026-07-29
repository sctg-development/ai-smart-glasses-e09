package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoHttpDNSType {
    NONE(0),
    WANGSU(1),
    TENCENT(2),
    ALIYUN(3);

    private int value;

    ZegoHttpDNSType(int value) {
        this.value = value;
    }

    public static ZegoHttpDNSType getZegoHttpDNSType(int value) {
        try {
            ZegoHttpDNSType zegoHttpDNSType = NONE;
            if (zegoHttpDNSType.value == value) {
                return zegoHttpDNSType;
            }
            ZegoHttpDNSType zegoHttpDNSType2 = WANGSU;
            if (zegoHttpDNSType2.value == value) {
                return zegoHttpDNSType2;
            }
            ZegoHttpDNSType zegoHttpDNSType3 = TENCENT;
            if (zegoHttpDNSType3.value == value) {
                return zegoHttpDNSType3;
            }
            ZegoHttpDNSType zegoHttpDNSType4 = ALIYUN;
            if (zegoHttpDNSType4.value == value) {
                return zegoHttpDNSType4;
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
