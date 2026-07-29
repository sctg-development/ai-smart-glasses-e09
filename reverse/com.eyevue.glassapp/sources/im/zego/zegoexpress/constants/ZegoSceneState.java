package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoSceneState {
    LOGINING(0),
    LOGINED(1),
    LOGIN_FAILED(2),
    RECONNECTING(3),
    RECONNECTED(4),
    RECONNECT_FAILED(5),
    KICK_OUT(6),
    LOGOUT(7);

    private int value;

    ZegoSceneState(int value) {
        this.value = value;
    }

    public static ZegoSceneState getZegoSceneState(int value) {
        try {
            ZegoSceneState zegoSceneState = LOGINING;
            if (zegoSceneState.value == value) {
                return zegoSceneState;
            }
            ZegoSceneState zegoSceneState2 = LOGINED;
            if (zegoSceneState2.value == value) {
                return zegoSceneState2;
            }
            ZegoSceneState zegoSceneState3 = LOGIN_FAILED;
            if (zegoSceneState3.value == value) {
                return zegoSceneState3;
            }
            ZegoSceneState zegoSceneState4 = RECONNECTING;
            if (zegoSceneState4.value == value) {
                return zegoSceneState4;
            }
            ZegoSceneState zegoSceneState5 = RECONNECTED;
            if (zegoSceneState5.value == value) {
                return zegoSceneState5;
            }
            ZegoSceneState zegoSceneState6 = RECONNECT_FAILED;
            if (zegoSceneState6.value == value) {
                return zegoSceneState6;
            }
            ZegoSceneState zegoSceneState7 = KICK_OUT;
            if (zegoSceneState7.value == value) {
                return zegoSceneState7;
            }
            ZegoSceneState zegoSceneState8 = LOGOUT;
            if (zegoSceneState8.value == value) {
                return zegoSceneState8;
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
