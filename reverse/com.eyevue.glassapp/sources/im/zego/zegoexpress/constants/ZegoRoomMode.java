package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomMode {
    SINGLE_ROOM(0),
    MULTI_ROOM(1);

    private int value;

    ZegoRoomMode(int value) {
        this.value = value;
    }

    public static ZegoRoomMode getZegoRoomMode(int value) {
        try {
            ZegoRoomMode zegoRoomMode = SINGLE_ROOM;
            if (zegoRoomMode.value == value) {
                return zegoRoomMode;
            }
            ZegoRoomMode zegoRoomMode2 = MULTI_ROOM;
            if (zegoRoomMode2.value == value) {
                return zegoRoomMode2;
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
