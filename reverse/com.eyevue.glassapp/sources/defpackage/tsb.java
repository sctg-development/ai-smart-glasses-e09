package defpackage;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes5.dex */
@i48
@kp4
public final class tsb {
    public static final long a = 2147483647999999999L;

    private tsb() {
    }

    public static void a(@tv1 Object blocker, long nanos) {
        LockSupport.parkNanos(blocker, Math.min(nanos, a));
    }
}
