package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public final class gxd extends AtomicLong implements ThreadFactory {
    private static final long serialVersionUID = -7789753024099756196L;
    public final String a;
    public final int b;
    public final boolean c;

    public static final class a extends Thread implements aya {
        public a(Runnable run, String name) {
            super(run, name);
        }
    }

    public gxd(String prefix) {
        this(prefix, 5, false);
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(@iya Runnable r) {
        String str = this.a + '-' + incrementAndGet();
        Thread aVar = this.c ? new a(r, str) : new Thread(r, str);
        aVar.setPriority(this.b);
        aVar.setDaemon(true);
        return aVar;
    }

    @Override // java.util.concurrent.atomic.AtomicLong
    public String toString() {
        return "RxThreadFactory[" + this.a + "]";
    }

    public gxd(String prefix, int priority) {
        this(prefix, priority, false);
    }

    public gxd(String prefix, int priority, boolean nonBlocking) {
        this.a = prefix;
        this.b = priority;
        this.c = nonBlocking;
    }
}
