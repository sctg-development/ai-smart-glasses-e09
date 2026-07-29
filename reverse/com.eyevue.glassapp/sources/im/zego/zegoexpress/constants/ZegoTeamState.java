package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoTeamState {
    LOGINING(0),
    LOGINED(1),
    LOGIN_FAILED(2),
    RECONNECTING(3),
    RECONNECTED(4),
    RECONNECT_FAILED(5),
    KICK_OUT(6),
    LOGOUT(7);

    private int value;

    ZegoTeamState(int value) {
        this.value = value;
    }

    public static ZegoTeamState getZegoTeamState(int value) {
        try {
            ZegoTeamState zegoTeamState = LOGINING;
            if (zegoTeamState.value == value) {
                return zegoTeamState;
            }
            ZegoTeamState zegoTeamState2 = LOGINED;
            if (zegoTeamState2.value == value) {
                return zegoTeamState2;
            }
            ZegoTeamState zegoTeamState3 = LOGIN_FAILED;
            if (zegoTeamState3.value == value) {
                return zegoTeamState3;
            }
            ZegoTeamState zegoTeamState4 = RECONNECTING;
            if (zegoTeamState4.value == value) {
                return zegoTeamState4;
            }
            ZegoTeamState zegoTeamState5 = RECONNECTED;
            if (zegoTeamState5.value == value) {
                return zegoTeamState5;
            }
            ZegoTeamState zegoTeamState6 = RECONNECT_FAILED;
            if (zegoTeamState6.value == value) {
                return zegoTeamState6;
            }
            ZegoTeamState zegoTeamState7 = KICK_OUT;
            if (zegoTeamState7.value == value) {
                return zegoTeamState7;
            }
            ZegoTeamState zegoTeamState8 = LOGOUT;
            if (zegoTeamState8.value == value) {
                return zegoTeamState8;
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
