package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class lf4 extends ue4 implements Runnable {
    public static final int C = 0;
    public static final String F = "DownloadSerialQueue";
    public static final Executor m = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), u8h.threadFactory("OkDownload DynamicSerial", false));
    public volatile boolean a;
    public volatile boolean b;
    public volatile boolean c;
    public volatile rf4 d;
    public final ArrayList<rf4> e;

    @kya
    public ze4 f;

    public lf4() {
        this(null);
    }

    public void a() {
        m.execute(this);
    }

    public synchronized void enqueue(rf4 rf4Var) {
        this.e.add(rf4Var);
        Collections.sort(this.e);
        if (!this.c && !this.b) {
            this.b = true;
            a();
        }
    }

    public int getWaitingTaskCount() {
        return this.e.size();
    }

    public int getWorkingTaskId() {
        if (this.d != null) {
            return this.d.getId();
        }
        return 0;
    }

    public synchronized void pause() {
        if (this.c) {
            u8h.w(F, "require pause this queue(remain " + this.e.size() + "), butit has already been paused");
            return;
        }
        this.c = true;
        if (this.d != null) {
            this.d.cancel();
            this.e.add(0, this.d);
            this.d = null;
        }
    }

    public synchronized void resume() {
        if (this.c) {
            this.c = false;
            if (!this.e.isEmpty() && !this.b) {
                this.b = true;
                a();
            }
            return;
        }
        u8h.w(F, "require resume this queue(remain " + this.e.size() + "), but it is still running");
    }

    @Override // java.lang.Runnable
    public void run() {
        rf4 rf4VarRemove;
        while (!this.a) {
            synchronized (this) {
                if (!this.e.isEmpty() && !this.c) {
                    rf4VarRemove = this.e.remove(0);
                }
                this.d = null;
                this.b = false;
                return;
            }
            rf4VarRemove.execute(this.f);
        }
    }

    public void setListener(ye4 ye4Var) {
        this.f = new ze4.a().append(this).append(ye4Var).build();
    }

    public synchronized rf4[] shutdown() {
        rf4[] rf4VarArr;
        try {
            this.a = true;
            if (this.d != null) {
                this.d.cancel();
            }
            rf4VarArr = new rf4[this.e.size()];
            this.e.toArray(rf4VarArr);
            this.e.clear();
        } catch (Throwable th) {
            throw th;
        }
        return rf4VarArr;
    }

    @Override // defpackage.ye4
    public synchronized void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc) {
        if (pt4Var != pt4.CANCELED && rf4Var == this.d) {
            this.d = null;
        }
    }

    @Override // defpackage.ye4
    public void taskStart(@kya rf4 rf4Var) {
        this.d = rf4Var;
    }

    public lf4(ye4 ye4Var, ArrayList<rf4> arrayList) {
        this.a = false;
        this.b = false;
        this.c = false;
        this.f = new ze4.a().append(this).append(ye4Var).build();
        this.e = arrayList;
    }

    public lf4(ye4 ye4Var) {
        this(ye4Var, new ArrayList());
    }
}
