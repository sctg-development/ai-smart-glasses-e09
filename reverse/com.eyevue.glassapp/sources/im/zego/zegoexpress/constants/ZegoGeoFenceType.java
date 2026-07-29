package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoGeoFenceType {
    NONE(0),
    INCLUDE(1),
    EXCLUDE(2);

    private int value;

    ZegoGeoFenceType(int value) {
        this.value = value;
    }

    public static ZegoGeoFenceType getZegoGeoFenceType(int value) {
        try {
            ZegoGeoFenceType zegoGeoFenceType = NONE;
            if (zegoGeoFenceType.value == value) {
                return zegoGeoFenceType;
            }
            ZegoGeoFenceType zegoGeoFenceType2 = INCLUDE;
            if (zegoGeoFenceType2.value == value) {
                return zegoGeoFenceType2;
            }
            ZegoGeoFenceType zegoGeoFenceType3 = EXCLUDE;
            if (zegoGeoFenceType3.value == value) {
                return zegoGeoFenceType3;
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
