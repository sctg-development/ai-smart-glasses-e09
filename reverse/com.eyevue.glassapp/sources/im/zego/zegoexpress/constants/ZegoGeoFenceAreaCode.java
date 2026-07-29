package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoGeoFenceAreaCode {
    CN(2),
    NA(3),
    EU(4),
    AS(5),
    IN(6);

    private int value;

    ZegoGeoFenceAreaCode(int value) {
        this.value = value;
    }

    public static ZegoGeoFenceAreaCode getZegoGeoFenceAreaCode(int value) {
        try {
            ZegoGeoFenceAreaCode zegoGeoFenceAreaCode = CN;
            if (zegoGeoFenceAreaCode.value == value) {
                return zegoGeoFenceAreaCode;
            }
            ZegoGeoFenceAreaCode zegoGeoFenceAreaCode2 = NA;
            if (zegoGeoFenceAreaCode2.value == value) {
                return zegoGeoFenceAreaCode2;
            }
            ZegoGeoFenceAreaCode zegoGeoFenceAreaCode3 = EU;
            if (zegoGeoFenceAreaCode3.value == value) {
                return zegoGeoFenceAreaCode3;
            }
            ZegoGeoFenceAreaCode zegoGeoFenceAreaCode4 = AS;
            if (zegoGeoFenceAreaCode4.value == value) {
                return zegoGeoFenceAreaCode4;
            }
            ZegoGeoFenceAreaCode zegoGeoFenceAreaCode5 = IN;
            if (zegoGeoFenceAreaCode5.value == value) {
                return zegoGeoFenceAreaCode5;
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
