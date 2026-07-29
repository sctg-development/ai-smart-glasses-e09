package defpackage;

import com.google.auto.value.AutoValue;

/* JADX INFO: loaded from: classes4.dex */
@AutoValue
public abstract class cm0 {

    public enum a {
        OK,
        TRANSIENT_ERROR,
        FATAL_ERROR,
        INVALID_PAYLOAD
    }

    public static cm0 fatalError() {
        return new th0(a.FATAL_ERROR, -1L);
    }

    public static cm0 invalidPayload() {
        return new th0(a.INVALID_PAYLOAD, -1L);
    }

    public static cm0 ok(long j) {
        return new th0(a.OK, j);
    }

    public static cm0 transientError() {
        return new th0(a.TRANSIENT_ERROR, -1L);
    }

    public abstract long getNextRequestWaitMillis();

    public abstract a getStatus();
}
