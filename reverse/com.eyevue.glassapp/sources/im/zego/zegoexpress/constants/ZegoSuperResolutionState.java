package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoSuperResolutionState {
    OFF(0),
    ON(1);

    private int value;

    ZegoSuperResolutionState(int value) {
        this.value = value;
    }

    public static ZegoSuperResolutionState getZegoSuperResolutionState(int value) {
        try {
            ZegoSuperResolutionState zegoSuperResolutionState = OFF;
            if (zegoSuperResolutionState.value == value) {
                return zegoSuperResolutionState;
            }
            ZegoSuperResolutionState zegoSuperResolutionState2 = ON;
            if (zegoSuperResolutionState2.value == value) {
                return zegoSuperResolutionState2;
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
