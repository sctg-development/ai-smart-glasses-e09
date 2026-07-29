package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoDeviceState {
    CLOSE(0),
    OPEN(1);

    private int value;

    ZegoDeviceState(int value) {
        this.value = value;
    }

    public static ZegoDeviceState getZegoDeviceState(int value) {
        try {
            ZegoDeviceState zegoDeviceState = CLOSE;
            if (zegoDeviceState.value == value) {
                return zegoDeviceState;
            }
            ZegoDeviceState zegoDeviceState2 = OPEN;
            if (zegoDeviceState2.value == value) {
                return zegoDeviceState2;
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
