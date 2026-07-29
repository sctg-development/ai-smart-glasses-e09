package defpackage;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes5.dex */
public class cxd extends AtomicLong implements ThreadFactory {

    public static final class a extends Thread implements aya {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        a aVar = new a(runnable, "RxBleThread-" + incrementAndGet());
        aVar.setPriority(5);
        aVar.setDaemon(true);
        return aVar;
    }
}
