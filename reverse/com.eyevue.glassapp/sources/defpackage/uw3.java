package defpackage;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class uw3 implements d22 {
    public static final /* synthetic */ boolean j = false;
    public volatile boolean a;
    public e22 b;
    public d22 c;

    @i07("this")
    public fhf d;

    @i07("this")
    public p f;

    @i07("this")
    public long g;

    @i07("this")
    public long h;

    @i07("this")
    public List<Runnable> e = new ArrayList();
    public List<Runnable> i = new ArrayList();

    public class a implements Runnable {
        public final /* synthetic */ int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.request(this.a);
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.optimizeForDirectExecutor();
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ mo2 a;

        public c(mo2 mo2Var) {
            this.a = mo2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setCompressor(this.a);
        }
    }

    public class d implements Runnable {
        public final /* synthetic */ boolean a;

        public d(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setFullStreamDecompression(this.a);
        }
    }

    public class e implements Runnable {
        public final /* synthetic */ gk3 a;

        public e(gk3 gk3Var) {
            this.a = gk3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setDecompressorRegistry(this.a);
        }
    }

    public class f implements Runnable {
        public final /* synthetic */ boolean a;

        public f(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setMessageCompression(this.a);
        }
    }

    public class g implements Runnable {
        public final /* synthetic */ int a;

        public g(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setMaxInboundMessageSize(this.a);
        }
    }

    public class h implements Runnable {
        public final /* synthetic */ int a;

        public h(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setMaxOutboundMessageSize(this.a);
        }
    }

    public class i implements Runnable {
        public final /* synthetic */ ii3 a;

        public i(ii3 ii3Var) {
            this.a = ii3Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setDeadline(this.a);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.drainPendingCalls();
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.setAuthority(this.a);
        }
    }

    public class l implements Runnable {
        public final /* synthetic */ InputStream a;

        public l(InputStream inputStream) {
            this.a = inputStream;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.writeMessage(this.a);
        }
    }

    public class m implements Runnable {
        public m() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.flush();
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ fhf a;

        public n(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.cancel(this.a);
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            uw3.this.c.halfClose();
        }
    }

    public static class p implements e22 {
        public static final /* synthetic */ boolean d = false;
        public final e22 a;
        public volatile boolean b;

        @i07("this")
        public List<Runnable> c = new ArrayList();

        public class a implements Runnable {
            public final /* synthetic */ pif.a a;

            public a(pif.a aVar) {
                this.a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.a.messagesAvailable(this.a);
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.a.onReady();
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ bda a;

            public c(bda bdaVar) {
                this.a = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.a.headersRead(this.a);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ fhf a;
            public final /* synthetic */ e22.a b;
            public final /* synthetic */ bda c;

            public d(fhf fhfVar, e22.a aVar, bda bdaVar) {
                this.a = fhfVar;
                this.b = aVar;
                this.c = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                p.this.a.closed(this.a, this.b, this.c);
            }
        }

        public p(e22 e22Var) {
            this.a = e22Var;
        }

        private void delayOrExecute(Runnable runnable) {
            synchronized (this) {
                try {
                    if (this.b) {
                        runnable.run();
                    } else {
                        this.c.add(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.e22
        public void closed(fhf fhfVar, e22.a aVar, bda bdaVar) {
            delayOrExecute(new d(fhfVar, aVar, bdaVar));
        }

        public void drainPendingCallbacks() {
            List<Runnable> list;
            List<Runnable> arrayList = new ArrayList<>();
            while (true) {
                synchronized (this) {
                    try {
                        if (this.c.isEmpty()) {
                            this.c = null;
                            this.b = true;
                            return;
                        } else {
                            list = this.c;
                            this.c = arrayList;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Iterator<Runnable> it = list.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                list.clear();
                arrayList = list;
            }
        }

        @Override // defpackage.e22
        public void headersRead(bda bdaVar) {
            delayOrExecute(new c(bdaVar));
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            if (this.b) {
                this.a.messagesAvailable(aVar);
            } else {
                delayOrExecute(new a(aVar));
            }
        }

        @Override // defpackage.pif
        public void onReady() {
            if (this.b) {
                this.a.onReady();
            } else {
                delayOrExecute(new b());
            }
        }
    }

    private void delayOrExecute(Runnable runnable) {
        bqc.checkState(this.b != null, "May only be called after start");
        synchronized (this) {
            try {
                if (this.a) {
                    runnable.run();
                } else {
                    this.e.add(runnable);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0024, code lost:
    
        r0 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002c, code lost:
    
        if (r0.hasNext() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x002e, code lost:
    
        r0.next().run();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drainPendingCalls() {
        /*
            r3 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
        L5:
            monitor-enter(r3)
            java.util.List<java.lang.Runnable> r1 = r3.e     // Catch: java.lang.Throwable -> L1d
            boolean r1 = r1.isEmpty()     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L1f
            r0 = 0
            r3.e = r0     // Catch: java.lang.Throwable -> L1d
            r0 = 1
            r3.a = r0     // Catch: java.lang.Throwable -> L1d
            uw3$p r0 = r3.f     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            if (r0 == 0) goto L1c
            r0.drainPendingCallbacks()
        L1c:
            return
        L1d:
            r0 = move-exception
            goto L3d
        L1f:
            java.util.List<java.lang.Runnable> r1 = r3.e     // Catch: java.lang.Throwable -> L1d
            r3.e = r0     // Catch: java.lang.Throwable -> L1d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L38
            java.lang.Object r2 = r0.next()
            java.lang.Runnable r2 = (java.lang.Runnable) r2
            r2.run()
            goto L28
        L38:
            r1.clear()
            r0 = r1
            goto L5
        L3d:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L1d
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uw3.drainPendingCalls():void");
    }

    private void internalStart(e22 e22Var) {
        Iterator<Runnable> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.i = null;
        this.c.start(e22Var);
    }

    @i07("this")
    private void setRealStream(d22 d22Var) {
        d22 d22Var2 = this.c;
        bqc.checkState(d22Var2 == null, "realStream already set to %s", d22Var2);
        this.c = d22Var;
        this.h = System.nanoTime();
    }

    @Override // defpackage.d22
    public void appendTimeoutInsight(fs7 fs7Var) {
        synchronized (this) {
            try {
                if (this.b == null) {
                    return;
                }
                if (this.c != null) {
                    fs7Var.appendKeyValue("buffered_nanos", Long.valueOf(this.h - this.g));
                    this.c.appendTimeoutInsight(fs7Var);
                } else {
                    fs7Var.appendKeyValue("buffered_nanos", Long.valueOf(System.nanoTime() - this.g));
                    fs7Var.append("waiting_for_connection");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @nkh
    public d22 c() {
        return this.c;
    }

    @Override // defpackage.d22
    public void cancel(fhf fhfVar) {
        boolean z = false;
        bqc.checkState(this.b != null, "May only be called after start");
        bqc.checkNotNull(fhfVar, "reason");
        synchronized (this) {
            try {
                if (this.c == null) {
                    setRealStream(uya.a);
                    this.d = fhfVar;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            delayOrExecute(new n(fhfVar));
            return;
        }
        drainPendingCalls();
        d(fhfVar);
        this.b.closed(fhfVar, e22.a.PROCESSED, new bda());
    }

    public void d(fhf fhfVar) {
    }

    @aw1
    public final Runnable e(d22 d22Var) {
        synchronized (this) {
            try {
                if (this.c != null) {
                    return null;
                }
                setRealStream((d22) bqc.checkNotNull(d22Var, "stream"));
                e22 e22Var = this.b;
                if (e22Var == null) {
                    this.e = null;
                    this.a = true;
                }
                if (e22Var == null) {
                    return null;
                }
                internalStart(e22Var);
                return new j();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fif
    public void flush() {
        bqc.checkState(this.b != null, "May only be called after start");
        if (this.a) {
            this.c.flush();
        } else {
            delayOrExecute(new m());
        }
    }

    @Override // defpackage.d22
    public cc0 getAttributes() {
        d22 d22Var;
        synchronized (this) {
            d22Var = this.c;
        }
        return d22Var != null ? d22Var.getAttributes() : cc0.c;
    }

    @Override // defpackage.d22
    public void halfClose() {
        bqc.checkState(this.b != null, "May only be called after start");
        delayOrExecute(new o());
    }

    @Override // defpackage.fif
    public boolean isReady() {
        if (this.a) {
            return this.c.isReady();
        }
        return false;
    }

    @Override // defpackage.fif
    public void optimizeForDirectExecutor() {
        bqc.checkState(this.b == null, "May only be called before start");
        this.i.add(new b());
    }

    @Override // defpackage.fif
    public void request(int i2) {
        bqc.checkState(this.b != null, "May only be called after start");
        if (this.a) {
            this.c.request(i2);
        } else {
            delayOrExecute(new a(i2));
        }
    }

    @Override // defpackage.d22
    public void setAuthority(String str) {
        bqc.checkState(this.b == null, "May only be called before start");
        bqc.checkNotNull(str, "authority");
        this.i.add(new k(str));
    }

    @Override // defpackage.fif
    public void setCompressor(mo2 mo2Var) {
        bqc.checkState(this.b == null, "May only be called before start");
        bqc.checkNotNull(mo2Var, "compressor");
        this.i.add(new c(mo2Var));
    }

    @Override // defpackage.d22
    public void setDeadline(ii3 ii3Var) {
        bqc.checkState(this.b == null, "May only be called before start");
        this.i.add(new i(ii3Var));
    }

    @Override // defpackage.d22
    public void setDecompressorRegistry(gk3 gk3Var) {
        bqc.checkState(this.b == null, "May only be called before start");
        bqc.checkNotNull(gk3Var, "decompressorRegistry");
        this.i.add(new e(gk3Var));
    }

    @Override // defpackage.d22
    public void setFullStreamDecompression(boolean z) {
        bqc.checkState(this.b == null, "May only be called before start");
        this.i.add(new d(z));
    }

    @Override // defpackage.d22
    public void setMaxInboundMessageSize(int i2) {
        bqc.checkState(this.b == null, "May only be called before start");
        this.i.add(new g(i2));
    }

    @Override // defpackage.d22
    public void setMaxOutboundMessageSize(int i2) {
        bqc.checkState(this.b == null, "May only be called before start");
        this.i.add(new h(i2));
    }

    @Override // defpackage.fif
    public void setMessageCompression(boolean z) {
        bqc.checkState(this.b != null, "May only be called after start");
        if (this.a) {
            this.c.setMessageCompression(z);
        } else {
            delayOrExecute(new f(z));
        }
    }

    @Override // defpackage.d22
    public void start(e22 e22Var) {
        fhf fhfVar;
        boolean z;
        bqc.checkNotNull(e22Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        bqc.checkState(this.b == null, "already started");
        synchronized (this) {
            try {
                fhfVar = this.d;
                z = this.a;
                if (!z) {
                    p pVar = new p(e22Var);
                    this.f = pVar;
                    e22Var = pVar;
                }
                this.b = e22Var;
                this.g = System.nanoTime();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (fhfVar != null) {
            e22Var.closed(fhfVar, e22.a.PROCESSED, new bda());
        } else if (z) {
            internalStart(e22Var);
        }
    }

    @Override // defpackage.fif
    public void writeMessage(InputStream inputStream) {
        bqc.checkState(this.b != null, "May only be called after start");
        bqc.checkNotNull(inputStream, ax4.h);
        if (this.a) {
            this.c.writeMessage(inputStream);
        } else {
            delayOrExecute(new l(inputStream));
        }
    }
}
