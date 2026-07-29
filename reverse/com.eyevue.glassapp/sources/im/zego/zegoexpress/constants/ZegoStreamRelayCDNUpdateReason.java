package im.zego.zegoexpress.constants;

/* JADX INFO: loaded from: classes6.dex */
public enum ZegoStreamRelayCDNUpdateReason {
    NONE(0),
    SERVER_ERROR(1),
    HANDSHAKE_FAILED(2),
    ACCESS_POINT_ERROR(3),
    CREATE_STREAM_FAILED(4),
    BAD_NAME(5),
    CDN_SERVER_DISCONNECTED(6),
    DISCONNECTED(7),
    MIX_STREAM_ALL_INPUT_STREAM_CLOSED(8),
    MIX_STREAM_ALL_INPUT_STREAM_NO_DATA(9),
    MIX_STREAM_SERVER_INTERNAL_ERROR(10);

    private int value;

    ZegoStreamRelayCDNUpdateReason(int value) {
        this.value = value;
    }

    public static ZegoStreamRelayCDNUpdateReason getZegoStreamRelayCDNUpdateReason(int value) {
        try {
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason = NONE;
            if (zegoStreamRelayCDNUpdateReason.value == value) {
                return zegoStreamRelayCDNUpdateReason;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason2 = SERVER_ERROR;
            if (zegoStreamRelayCDNUpdateReason2.value == value) {
                return zegoStreamRelayCDNUpdateReason2;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason3 = HANDSHAKE_FAILED;
            if (zegoStreamRelayCDNUpdateReason3.value == value) {
                return zegoStreamRelayCDNUpdateReason3;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason4 = ACCESS_POINT_ERROR;
            if (zegoStreamRelayCDNUpdateReason4.value == value) {
                return zegoStreamRelayCDNUpdateReason4;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason5 = CREATE_STREAM_FAILED;
            if (zegoStreamRelayCDNUpdateReason5.value == value) {
                return zegoStreamRelayCDNUpdateReason5;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason6 = BAD_NAME;
            if (zegoStreamRelayCDNUpdateReason6.value == value) {
                return zegoStreamRelayCDNUpdateReason6;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason7 = CDN_SERVER_DISCONNECTED;
            if (zegoStreamRelayCDNUpdateReason7.value == value) {
                return zegoStreamRelayCDNUpdateReason7;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason8 = DISCONNECTED;
            if (zegoStreamRelayCDNUpdateReason8.value == value) {
                return zegoStreamRelayCDNUpdateReason8;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason9 = MIX_STREAM_ALL_INPUT_STREAM_CLOSED;
            if (zegoStreamRelayCDNUpdateReason9.value == value) {
                return zegoStreamRelayCDNUpdateReason9;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason10 = MIX_STREAM_ALL_INPUT_STREAM_NO_DATA;
            if (zegoStreamRelayCDNUpdateReason10.value == value) {
                return zegoStreamRelayCDNUpdateReason10;
            }
            ZegoStreamRelayCDNUpdateReason zegoStreamRelayCDNUpdateReason11 = MIX_STREAM_SERVER_INTERNAL_ERROR;
            if (zegoStreamRelayCDNUpdateReason11.value == value) {
                return zegoStreamRelayCDNUpdateReason11;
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
