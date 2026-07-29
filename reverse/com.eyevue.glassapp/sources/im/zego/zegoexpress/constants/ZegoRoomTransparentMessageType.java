package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomTransparentMessageType {
    ZEGO_ROOM_TRANSPARENT_MESSAGE_NORMAL(0),
    ZEGO_ROOM_TRANSPARENT_MESSAGE_SEQUENCE(1);

    private int value;

    ZegoRoomTransparentMessageType(int value) {
        this.value = value;
    }

    public static ZegoRoomTransparentMessageType getZegoRoomTransparentMessageType(int value) {
        try {
            ZegoRoomTransparentMessageType zegoRoomTransparentMessageType = ZEGO_ROOM_TRANSPARENT_MESSAGE_NORMAL;
            if (zegoRoomTransparentMessageType.value == value) {
                return zegoRoomTransparentMessageType;
            }
            ZegoRoomTransparentMessageType zegoRoomTransparentMessageType2 = ZEGO_ROOM_TRANSPARENT_MESSAGE_SEQUENCE;
            if (zegoRoomTransparentMessageType2.value == value) {
                return zegoRoomTransparentMessageType2;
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
