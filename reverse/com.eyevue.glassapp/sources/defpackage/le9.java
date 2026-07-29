package defpackage;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class le9 extends sg6 {
    public static final ReferenceQueue<le9> c = new ReferenceQueue<>();
    public static final ConcurrentMap<a, a> d = new ConcurrentHashMap();
    public static final Logger e = Logger.getLogger(le9.class.getName());
    public final a b;

    @nkh
    public static final class a extends WeakReference<le9> {
        public static final String f = "io.grpc.ManagedChannel.enableAllocationTracking";
        public static final boolean g = Boolean.parseBoolean(System.getProperty(f, "true"));
        public static final RuntimeException h = missingCallSite();
        public final ReferenceQueue<le9> a;
        public final ConcurrentMap<a, a> b;
        public final String c;
        public final Reference<RuntimeException> d;
        public final AtomicBoolean e;

        public a(le9 le9Var, he9 he9Var, ReferenceQueue<le9> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
            super(le9Var, referenceQueue);
            this.e = new AtomicBoolean();
            this.d = new SoftReference(g ? new RuntimeException("ManagedChannel allocation site") : h);
            this.c = he9Var.toString();
            this.a = referenceQueue;
            this.b = concurrentMap;
            concurrentMap.put(this, this);
            b(referenceQueue);
        }

        @nkh
        public static int b(ReferenceQueue<le9> referenceQueue) {
            int i = 0;
            while (true) {
                a aVar = (a) referenceQueue.poll();
                if (aVar == null) {
                    return i;
                }
                RuntimeException runtimeException = aVar.d.get();
                aVar.clearInternal();
                if (!aVar.e.get()) {
                    i++;
                    Level level = Level.SEVERE;
                    if (le9.e.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(le9.e.getName());
                        logRecord.setParameters(new Object[]{aVar.c});
                        logRecord.setThrown(runtimeException);
                        le9.e.log(logRecord);
                    }
                }
            }
        }

        private void clearInternal() {
            super.clear();
            this.b.remove(this);
            this.d.clear();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void clearSafely() {
            if (this.e.getAndSet(true)) {
                return;
            }
            clear();
        }

        private static RuntimeException missingCallSite() {
            RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
            runtimeException.setStackTrace(new StackTraceElement[0]);
            return runtimeException;
        }

        @Override // java.lang.ref.Reference
        public void clear() {
            clearInternal();
            b(this.a);
        }
    }

    public le9(he9 he9Var) {
        this(he9Var, c, d);
    }

    @Override // defpackage.sg6, defpackage.he9
    public he9 shutdown() {
        this.b.clearSafely();
        return super.shutdown();
    }

    @Override // defpackage.sg6, defpackage.he9
    public he9 shutdownNow() {
        this.b.clearSafely();
        return super.shutdownNow();
    }

    @nkh
    public le9(he9 he9Var, ReferenceQueue<le9> referenceQueue, ConcurrentMap<a, a> concurrentMap) {
        super(he9Var);
        this.b = new a(this, he9Var, referenceQueue, concurrentMap);
    }
}
