package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@g17
@i48
public final class tx8<L> {
    public static final uo8 b = new uo8(tx8.class);
    public final List<b<L>> a = Collections.synchronizedList(new ArrayList());

    public interface a<L> {
        void call(L listener);
    }

    public static final class b<L> implements Runnable {
        public final L a;
        public final Executor b;

        @h07("this")
        public final Queue<a<L>> c = t5d.newArrayDeque();

        @h07("this")
        public final Queue<Object> d = t5d.newArrayDeque();

        @h07("this")
        public boolean e;

        public b(L l, Executor executor) {
            this.a = (L) bqc.checkNotNull(l);
            this.b = (Executor) bqc.checkNotNull(executor);
        }

        public synchronized void a(a<L> event, Object label) {
            this.c.add(event);
            this.d.add(label);
        }

        public void b() throws Exception {
            boolean z;
            synchronized (this) {
                try {
                    if (this.e) {
                        z = false;
                    } else {
                        z = true;
                        this.e = true;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (z) {
                try {
                    this.b.execute(this);
                } catch (Exception e) {
                    synchronized (this) {
                        this.e = false;
                        tx8.b.a().log(Level.SEVERE, "Exception while running callbacks for " + this.a + " on " + this.b, (Throwable) e);
                        throw e;
                    }
                }
            }
        }

        /* JADX WARN: Bottom block not found for handler: all -> 0x005e */
        /* JADX WARN: Code duplicated, block: B:28:0x0062  */
        /* JADX WARN: Code duplicated, block: B:38:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        
            r2.call(r9.a);
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x002d, code lost:
        
            r2 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x002e, code lost:
        
            defpackage.tx8.b.a().log(java.util.logging.Level.SEVERE, "Exception while executing callback: " + r9.a + com.blankj.utilcode.util.f.z + r3, (java.lang.Throwable) r2);
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() throws java.lang.Throwable {
            /*
                r9 = this;
            L0:
                r0 = 0
                r1 = 1
                monitor-enter(r9)     // Catch: java.lang.Throwable -> L2b
                boolean r2 = r9.e     // Catch: java.lang.Throwable -> L1f
                defpackage.bqc.checkState(r2)     // Catch: java.lang.Throwable -> L1f
                java.util.Queue<tx8$a<L>> r2 = r9.c     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r2 = r2.poll()     // Catch: java.lang.Throwable -> L1f
                tx8$a r2 = (tx8.a) r2     // Catch: java.lang.Throwable -> L1f
                java.util.Queue<java.lang.Object> r3 = r9.d     // Catch: java.lang.Throwable -> L1f
                java.lang.Object r3 = r3.poll()     // Catch: java.lang.Throwable -> L1f
                if (r2 != 0) goto L24
                r9.e = r0     // Catch: java.lang.Throwable -> L1f
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L1c
                return
            L1c:
                r1 = move-exception
                r2 = r0
                goto L57
            L1f:
                r2 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
                goto L57
            L24:
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L1f
                L r4 = r9.a     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
                r2.call(r4)     // Catch: java.lang.Throwable -> L2b java.lang.Exception -> L2d
                goto L0
            L2b:
                r2 = move-exception
                goto L60
            L2d:
                r2 = move-exception
                uo8 r4 = defpackage.tx8.a()     // Catch: java.lang.Throwable -> L2b
                java.util.logging.Logger r4 = r4.a()     // Catch: java.lang.Throwable -> L2b
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L2b
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2b
                r6.<init>()     // Catch: java.lang.Throwable -> L2b
                java.lang.String r7 = "Exception while executing callback: "
                r6.append(r7)     // Catch: java.lang.Throwable -> L2b
                L r7 = r9.a     // Catch: java.lang.Throwable -> L2b
                r6.append(r7)     // Catch: java.lang.Throwable -> L2b
                java.lang.String r7 = " "
                r6.append(r7)     // Catch: java.lang.Throwable -> L2b
                r6.append(r3)     // Catch: java.lang.Throwable -> L2b
                java.lang.String r3 = r6.toString()     // Catch: java.lang.Throwable -> L2b
                r4.log(r5, r3, r2)     // Catch: java.lang.Throwable -> L2b
                goto L0
            L57:
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L5e
                throw r1     // Catch: java.lang.Throwable -> L59
            L59:
                r1 = move-exception
                r8 = r2
                r2 = r1
                r1 = r8
                goto L60
            L5e:
                r1 = move-exception
                goto L57
            L60:
                if (r1 == 0) goto L6a
                monitor-enter(r9)
                r9.e = r0     // Catch: java.lang.Throwable -> L67
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L67
                goto L6a
            L67:
                r0 = move-exception
                monitor-exit(r9)     // Catch: java.lang.Throwable -> L67
                throw r0
            L6a:
                throw r2
            */
            throw new UnsupportedOperationException("Method not decompiled: tx8.b.run():void");
        }
    }

    private void enqueueHelper(a<L> event, Object label) {
        bqc.checkNotNull(event, "event");
        bqc.checkNotNull(label, "label");
        synchronized (this.a) {
            try {
                Iterator<b<L>> it = this.a.iterator();
                while (it.hasNext()) {
                    it.next().a(event, label);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void addListener(L listener, Executor executor) {
        bqc.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        bqc.checkNotNull(executor, "executor");
        this.a.add(new b<>(listener, executor));
    }

    public void dispatch() throws Exception {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).b();
        }
    }

    public void enqueue(a<L> event) {
        enqueueHelper(event, event);
    }

    public void enqueue(a<L> event, String label) {
        enqueueHelper(event, label);
    }
}
