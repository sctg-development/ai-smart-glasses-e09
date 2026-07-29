package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoResourceType {
    CDN(0),
    RTC(1),
    L3(2);

    private int value;

    ZegoResourceType(int value) {
        this.value = value;
    }

    public static ZegoResourceType getZegoResourceType(int value) {
        try {
            ZegoResourceType zegoResourceType = CDN;
            if (zegoResourceType.value == value) {
                return zegoResourceType;
            }
            ZegoResourceType zegoResourceType2 = RTC;
            if (zegoResourceType2.value == value) {
                return zegoResourceType2;
            }
            ZegoResourceType zegoResourceType3 = L3;
            if (zegoResourceType3.value == value) {
                return zegoResourceType3;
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
