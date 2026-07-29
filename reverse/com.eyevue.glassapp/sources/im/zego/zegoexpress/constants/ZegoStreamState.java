package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamState {
    STOPED(0),
    STARTING(1),
    STARTED(2);

    private int value;

    ZegoStreamState(int value) {
        this.value = value;
    }

    public static ZegoStreamState getZegoStreamState(int value) {
        try {
            ZegoStreamState zegoStreamState = STOPED;
            if (zegoStreamState.value == value) {
                return zegoStreamState;
            }
            ZegoStreamState zegoStreamState2 = STARTING;
            if (zegoStreamState2.value == value) {
                return zegoStreamState2;
            }
            ZegoStreamState zegoStreamState3 = STARTED;
            if (zegoStreamState3.value == value) {
                return zegoStreamState3;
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
