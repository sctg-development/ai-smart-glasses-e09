package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoRoomState {
    DISCONNECTED(0),
    CONNECTING(1),
    CONNECTED(2);

    private int value;

    ZegoRoomState(int value) {
        this.value = value;
    }

    public static ZegoRoomState getZegoRoomState(int value) {
        try {
            ZegoRoomState zegoRoomState = DISCONNECTED;
            if (zegoRoomState.value == value) {
                return zegoRoomState;
            }
            ZegoRoomState zegoRoomState2 = CONNECTING;
            if (zegoRoomState2.value == value) {
                return zegoRoomState2;
            }
            ZegoRoomState zegoRoomState3 = CONNECTED;
            if (zegoRoomState3.value == value) {
                return zegoRoomState3;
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
