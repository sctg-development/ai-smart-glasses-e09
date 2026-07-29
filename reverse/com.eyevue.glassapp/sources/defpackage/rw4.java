package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public enum rw4 {
    NO_ERROR(0, -1, 0),
    PROTOCOL_ERROR(1, 1, 1),
    INVALID_STREAM(1, 2, -1),
    UNSUPPORTED_VERSION(1, 4, -1),
    STREAM_IN_USE(1, 8, -1),
    STREAM_ALREADY_CLOSED(1, 9, -1),
    INTERNAL_ERROR(2, 6, 2),
    FLOW_CONTROL_ERROR(3, 7, -1),
    STREAM_CLOSED(5, -1, -1),
    FRAME_TOO_LARGE(6, 11, -1),
    REFUSED_STREAM(7, 3, -1),
    CANCEL(8, 5, -1),
    COMPRESSION_ERROR(9, -1, -1),
    CONNECT_ERROR(10, -1, -1),
    ENHANCE_YOUR_CALM(11, -1, -1),
    INADEQUATE_SECURITY(12, -1, -1),
    HTTP_1_1_REQUIRED(13, -1, -1),
    INVALID_CREDENTIALS(-1, 10, -1);

    public final int a;
    public final int b;
    public final int c;

    rw4(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public static rw4 fromHttp2(int i) {
        for (rw4 rw4Var : values()) {
            if (rw4Var.a == i) {
                return rw4Var;
            }
        }
        return null;
    }

    public static rw4 fromSpdy3Rst(int i) {
        for (rw4 rw4Var : values()) {
            if (rw4Var.b == i) {
                return rw4Var;
            }
        }
        return null;
    }

    public static rw4 fromSpdyGoAway(int i) {
        for (rw4 rw4Var : values()) {
            if (rw4Var.c == i) {
                return rw4Var;
            }
        }
        return null;
    }
}
