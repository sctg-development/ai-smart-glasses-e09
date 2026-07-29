package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamResourceType {
    DEFAULT(0),
    CDN(1),
    L3(2);

    private int value;

    ZegoStreamResourceType(int value) {
        this.value = value;
    }

    public static ZegoStreamResourceType getZegoStreamResourceType(int value) {
        try {
            ZegoStreamResourceType zegoStreamResourceType = DEFAULT;
            if (zegoStreamResourceType.value == value) {
                return zegoStreamResourceType;
            }
            ZegoStreamResourceType zegoStreamResourceType2 = CDN;
            if (zegoStreamResourceType2.value == value) {
                return zegoStreamResourceType2;
            }
            ZegoStreamResourceType zegoStreamResourceType3 = L3;
            if (zegoStreamResourceType3.value == value) {
                return zegoStreamResourceType3;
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
