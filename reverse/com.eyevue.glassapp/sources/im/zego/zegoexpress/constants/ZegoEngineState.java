package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoEngineState {
    START(0),
    STOP(1);

    private int value;

    ZegoEngineState(int value) {
        this.value = value;
    }

    public static ZegoEngineState getZegoEngineState(int value) {
        try {
            ZegoEngineState zegoEngineState = START;
            if (zegoEngineState.value == value) {
                return zegoEngineState;
            }
            ZegoEngineState zegoEngineState2 = STOP;
            if (zegoEngineState2.value == value) {
                return zegoEngineState2;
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
