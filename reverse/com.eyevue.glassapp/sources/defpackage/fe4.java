package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class fe4 implements Runnable {
    public static final ExecutorService Z = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload Cancel Block", false));
    public static final String g1 = "DownloadChain";
    public long F;
    public volatile ge4 H;
    public long L;
    public volatile Thread M;

    @kya
    public final pf4 Q;
    public final int a;

    @kya
    public final rf4 b;

    @kya
    public final kb1 c;

    @kya
    public final de4 d;
    public final List<zw7.a> e = new ArrayList();
    public final List<zw7.b> f = new ArrayList();
    public int m = 0;
    public int C = 0;
    public final AtomicBoolean X = new AtomicBoolean(false);
    public final Runnable Y = new a();
    public final qm1 N = ajb.with().callbackDispatcher();

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fe4.this.releaseConnection();
        }
    }

    private fe4(int i, @kya rf4 rf4Var, @kya kb1 kb1Var, @kya de4 de4Var, @kya pf4 pf4Var) {
        this.a = i;
        this.b = rf4Var;
        this.d = de4Var;
        this.c = kb1Var;
        this.Q = pf4Var;
    }

    public static fe4 a(int i, rf4 rf4Var, @kya kb1 kb1Var, @kya de4 de4Var, @kya pf4 pf4Var) {
        return new fe4(i, rf4Var, kb1Var, de4Var, pf4Var);
    }

    public boolean b() {
        return this.X.get();
    }

    public void c() {
        Z.execute(this.Y);
    }

    public void cancel() {
        if (this.X.get() || this.M == null) {
            return;
        }
        this.M.interrupt();
    }

    public void d() throws IOException {
        qm1 qm1VarCallbackDispatcher = ajb.with().callbackDispatcher();
        lqd lqdVar = new lqd();
        lb1 lb1Var = new lb1();
        this.e.add(lqdVar);
        this.e.add(lb1Var);
        this.e.add(new y57());
        this.e.add(new cm1());
        this.m = 0;
        ge4.a aVarProcessConnect = processConnect();
        if (this.d.isInterrupt()) {
            throw uz7.a;
        }
        qm1VarCallbackDispatcher.dispatch().fetchStart(this.b, this.a, getResponseContentLength());
        tf5 tf5Var = new tf5(this.a, aVarProcessConnect.getInputStream(), getOutputStream(), this.b);
        this.f.add(lqdVar);
        this.f.add(lb1Var);
        this.f.add(tf5Var);
        this.C = 0;
        qm1VarCallbackDispatcher.dispatch().fetchEnd(this.b, this.a, processFetch());
    }

    public void flushNoCallbackIncreaseBytes() {
        if (this.L == 0) {
            return;
        }
        this.N.dispatch().fetchProgress(this.b, this.a, this.L);
        this.L = 0L;
    }

    public int getBlockIndex() {
        return this.a;
    }

    @kya
    public de4 getCache() {
        return this.d;
    }

    @l1b
    public synchronized ge4 getConnection() {
        return this.H;
    }

    @kya
    public synchronized ge4 getConnectionOrCreate() throws IOException {
        try {
            if (this.d.isInterrupt()) {
                throw uz7.a;
            }
            if (this.H == null) {
                String strC = this.d.c();
                if (strC == null) {
                    strC = this.c.getUrl();
                }
                u8h.d(g1, "create connection on url: " + strC);
                this.H = ajb.with().connectionFactory().create(strC);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.H;
    }

    @kya
    public pf4 getDownloadStore() {
        return this.Q;
    }

    @kya
    public kb1 getInfo() {
        return this.c;
    }

    public jma getOutputStream() {
        return this.d.a();
    }

    public long getResponseContentLength() {
        return this.F;
    }

    @kya
    public rf4 getTask() {
        return this.b;
    }

    public void increaseCallbackBytes(long j) {
        this.L += j;
    }

    public long loopFetch() throws IOException {
        if (this.C == this.f.size()) {
            this.C--;
        }
        return processFetch();
    }

    public ge4.a processConnect() throws IOException {
        if (this.d.isInterrupt()) {
            throw uz7.a;
        }
        List<zw7.a> list = this.e;
        int i = this.m;
        this.m = i + 1;
        return list.get(i).interceptConnect(this);
    }

    public long processFetch() throws IOException {
        if (this.d.isInterrupt()) {
            throw uz7.a;
        }
        List<zw7.b> list = this.f;
        int i = this.C;
        this.C = i + 1;
        return list.get(i).interceptFetch(this);
    }

    public synchronized void releaseConnection() {
        try {
            if (this.H != null) {
                this.H.release();
                u8h.d(g1, "release connection " + this.H + " task[" + this.b.getId() + "] block[" + this.a + "]");
            }
            this.H = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void resetConnectForRetry() {
        this.m = 1;
        releaseConnection();
    }

    @Override // java.lang.Runnable
    public void run() {
        if (b()) {
            throw new IllegalAccessError("The chain has been finished!");
        }
        this.M = Thread.currentThread();
        try {
            d();
        } catch (IOException unused) {
        } finally {
            this.X.set(true);
            c();
        }
    }

    public synchronized void setConnection(@kya ge4 ge4Var) {
        this.H = ge4Var;
    }

    public void setRedirectLocation(String str) {
        this.d.i(str);
    }

    public void setResponseContentLength(long j) {
        this.F = j;
    }
}
