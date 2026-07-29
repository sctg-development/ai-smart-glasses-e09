package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoCapabilityNegotiationType {
    NONE(0),
    ALL(1),
    PUBLISHER(2);

    private int value;

    ZegoCapabilityNegotiationType(int value) {
        this.value = value;
    }

    public static ZegoCapabilityNegotiationType getZegoCapabilityNegotiationType(int value) {
        try {
            ZegoCapabilityNegotiationType zegoCapabilityNegotiationType = NONE;
            if (zegoCapabilityNegotiationType.value == value) {
                return zegoCapabilityNegotiationType;
            }
            ZegoCapabilityNegotiationType zegoCapabilityNegotiationType2 = ALL;
            if (zegoCapabilityNegotiationType2.value == value) {
                return zegoCapabilityNegotiationType2;
            }
            ZegoCapabilityNegotiationType zegoCapabilityNegotiationType3 = PUBLISHER;
            if (zegoCapabilityNegotiationType3.value == value) {
                return zegoCapabilityNegotiationType3;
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
