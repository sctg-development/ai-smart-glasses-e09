package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomStreamListType {
    PLAY(0),
    ALL(1);

    private int value;

    ZegoRoomStreamListType(int value) {
        this.value = value;
    }

    public static ZegoRoomStreamListType getZegoRoomStreamListType(int value) {
        try {
            ZegoRoomStreamListType zegoRoomStreamListType = PLAY;
            if (zegoRoomStreamListType.value == value) {
                return zegoRoomStreamListType;
            }
            ZegoRoomStreamListType zegoRoomStreamListType2 = ALL;
            if (zegoRoomStreamListType2.value == value) {
                return zegoRoomStreamListType2;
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
