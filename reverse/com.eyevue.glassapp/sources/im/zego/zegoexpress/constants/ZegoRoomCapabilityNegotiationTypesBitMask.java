package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomCapabilityNegotiationTypesBitMask {
    ALL(1),
    ZEGO_ROOM_CAPABILITY_NEGOTIATION_TYPES_PUBLISHER(2);

    private int value;

    ZegoRoomCapabilityNegotiationTypesBitMask(int value) {
        this.value = value;
    }

    public static ZegoRoomCapabilityNegotiationTypesBitMask getZegoRoomCapabilityNegotiationTypesBitMask(int value) {
        try {
            ZegoRoomCapabilityNegotiationTypesBitMask zegoRoomCapabilityNegotiationTypesBitMask = ALL;
            if (zegoRoomCapabilityNegotiationTypesBitMask.value == value) {
                return zegoRoomCapabilityNegotiationTypesBitMask;
            }
            ZegoRoomCapabilityNegotiationTypesBitMask zegoRoomCapabilityNegotiationTypesBitMask2 = ZEGO_ROOM_CAPABILITY_NEGOTIATION_TYPES_PUBLISHER;
            if (zegoRoomCapabilityNegotiationTypesBitMask2.value == value) {
                return zegoRoomCapabilityNegotiationTypesBitMask2;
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
