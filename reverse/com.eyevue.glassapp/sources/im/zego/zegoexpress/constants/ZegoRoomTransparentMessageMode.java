package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomTransparentMessageMode {
    ONLY_CLIENT(0),
    ONLY_SERVER(1),
    CLIENT_AND_SERVER(2);

    private int value;

    ZegoRoomTransparentMessageMode(int value) {
        this.value = value;
    }

    public static ZegoRoomTransparentMessageMode getZegoRoomTransparentMessageMode(int value) {
        try {
            ZegoRoomTransparentMessageMode zegoRoomTransparentMessageMode = ONLY_CLIENT;
            if (zegoRoomTransparentMessageMode.value == value) {
                return zegoRoomTransparentMessageMode;
            }
            ZegoRoomTransparentMessageMode zegoRoomTransparentMessageMode2 = ONLY_SERVER;
            if (zegoRoomTransparentMessageMode2.value == value) {
                return zegoRoomTransparentMessageMode2;
            }
            ZegoRoomTransparentMessageMode zegoRoomTransparentMessageMode3 = CLIENT_AND_SERVER;
            if (zegoRoomTransparentMessageMode3.value == value) {
                return zegoRoomTransparentMessageMode3;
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
