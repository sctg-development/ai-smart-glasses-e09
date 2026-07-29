package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamRelayCDNState {
    NO_RELAY(0),
    RELAY_REQUESTING(1),
    RELAYING(2);

    private int value;

    ZegoStreamRelayCDNState(int value) {
        this.value = value;
    }

    public static ZegoStreamRelayCDNState getZegoStreamRelayCDNState(int value) {
        try {
            ZegoStreamRelayCDNState zegoStreamRelayCDNState = NO_RELAY;
            if (zegoStreamRelayCDNState.value == value) {
                return zegoStreamRelayCDNState;
            }
            ZegoStreamRelayCDNState zegoStreamRelayCDNState2 = RELAY_REQUESTING;
            if (zegoStreamRelayCDNState2.value == value) {
                return zegoStreamRelayCDNState2;
            }
            ZegoStreamRelayCDNState zegoStreamRelayCDNState3 = RELAYING;
            if (zegoStreamRelayCDNState3.value == value) {
                return zegoStreamRelayCDNState3;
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
