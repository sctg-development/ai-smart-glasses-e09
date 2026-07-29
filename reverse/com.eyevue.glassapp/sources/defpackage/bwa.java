package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class bwa extends e6e {
    public static final String d = "RxNewThreadScheduler";
    public final ThreadFactory c;
    public static final String f = "rx3.newthread-priority";
    public static final gxd e = new gxd("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger(f, 5).intValue())));

    public bwa() {
        this(e);
    }

    @Override // defpackage.e6e
    @iya
    public e6e.c createWorker() {
        return new dwa(this.c);
    }

    public bwa(ThreadFactory threadFactory) {
        this.c = threadFactory;
    }
}
