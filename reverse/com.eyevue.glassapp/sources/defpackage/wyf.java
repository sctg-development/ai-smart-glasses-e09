package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class wyf {

    @dza
    @cb8
    public static final String a = avf.systemProp("kotlinx.coroutines.scheduler.default.name", "DefaultDispatcher");

    @cb8
    public static final long b = cvf.systemProp$default("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 0L, 0L, 12, (Object) null);

    @cb8
    public static final int c = cvf.systemProp$default("kotlinx.coroutines.scheduler.core.pool.size", y6d.coerceAtLeast(avf.getAVAILABLE_PROCESSORS(), 2), 1, 0, 8, (Object) null);

    @cb8
    public static final int d = cvf.systemProp$default("kotlinx.coroutines.scheduler.max.pool.size", p13.k1, 0, p13.k1, 4, (Object) null);

    @cb8
    public static final long e = TimeUnit.SECONDS.toNanos(cvf.systemProp$default("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 0L, 0L, 12, (Object) null));

    @dza
    @cb8
    public static r6e f = rsa.a;
    public static final boolean g = false;
    public static final boolean h = true;

    @dza
    public static final nyf asTask(@dza Runnable runnable, long j, boolean z) {
        return new ryf(runnable, j, z);
    }

    public static final boolean isBlocking(@dza nyf nyfVar) {
        return nyfVar.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String taskContextString(boolean z) {
        return z ? "Blocking" : "Non-blocking";
    }
}
