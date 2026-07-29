package defpackage;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class cwa extends d6e {
    public static final String d = "RxNewThreadScheduler";
    public final ThreadFactory c;
    public static final String f = "rx2.newthread-priority";
    public static final fxd e = new fxd("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger(f, 5).intValue())));

    public cwa() {
        this(e);
    }

    @Override // defpackage.d6e
    @hya
    public d6e.c createWorker() {
        return new ewa(this.c);
    }

    public cwa(ThreadFactory threadFactory) {
        this.c = threadFactory;
    }
}
