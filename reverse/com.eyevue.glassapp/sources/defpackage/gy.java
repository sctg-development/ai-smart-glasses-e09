package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class gy {
    public static final long g = 10;
    public static final ThreadLocal<gy> h = new ThreadLocal<>();
    public c d;
    public final rte<b, Long> a = new rte<>();
    public final ArrayList<b> b = new ArrayList<>();
    public final a c = new a();
    public long e = 0;
    public boolean f = false;

    public class a {
        public a() {
        }

        public void a() {
            gy.this.e = SystemClock.uptimeMillis();
            gy gyVar = gy.this;
            gyVar.a(gyVar.e);
            if (gy.this.b.size() > 0) {
                gy.this.b().a();
            }
        }
    }

    public interface b {
        boolean doAnimationFrame(long j);
    }

    public static abstract class c {
        public final a a;

        public c(a aVar) {
            this.a = aVar;
        }

        public abstract void a();
    }

    public static class d extends c {
        public final Runnable b;
        public final Handler c;
        public long d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.d = SystemClock.uptimeMillis();
                d.this.a.a();
            }
        }

        public d(a aVar) {
            super(aVar);
            this.d = -1L;
            this.b = new a();
            this.c = new Handler(Looper.myLooper());
        }

        @Override // gy.c
        public void a() {
            this.c.postDelayed(this.b, Math.max(10 - (SystemClock.uptimeMillis() - this.d), 0L));
        }
    }

    @smd(16)
    public static class e extends c {
        public final Choreographer b;
        public final Choreographer.FrameCallback c;

        public class a implements Choreographer.FrameCallback {
            public a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public void doFrame(long j) {
                e.this.a.a();
            }
        }

        public e(a aVar) {
            super(aVar);
            this.b = Choreographer.getInstance();
            this.c = new a();
        }

        @Override // gy.c
        public void a() {
            this.b.postFrameCallback(this.c);
        }
    }

    private void cleanUpList() {
        if (this.f) {
            for (int size = this.b.size() - 1; size >= 0; size--) {
                if (this.b.get(size) == null) {
                    this.b.remove(size);
                }
            }
            this.f = false;
        }
    }

    public static long getFrameTime() {
        ThreadLocal<gy> threadLocal = h;
        if (threadLocal.get() == null) {
            return 0L;
        }
        return threadLocal.get().e;
    }

    public static gy getInstance() {
        ThreadLocal<gy> threadLocal = h;
        if (threadLocal.get() == null) {
            threadLocal.set(new gy());
        }
        return threadLocal.get();
    }

    private boolean isCallbackDue(b bVar, long j) {
        Long l = this.a.get(bVar);
        if (l == null) {
            return true;
        }
        if (l.longValue() >= j) {
            return false;
        }
        this.a.remove(bVar);
        return true;
    }

    public void a(long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        for (int i = 0; i < this.b.size(); i++) {
            b bVar = this.b.get(i);
            if (bVar != null && isCallbackDue(bVar, jUptimeMillis)) {
                bVar.doAnimationFrame(j);
            }
        }
        cleanUpList();
    }

    public void addAnimationFrameCallback(b bVar, long j) {
        if (this.b.size() == 0) {
            b().a();
        }
        if (!this.b.contains(bVar)) {
            this.b.add(bVar);
        }
        if (j > 0) {
            this.a.put(bVar, Long.valueOf(SystemClock.uptimeMillis() + j));
        }
    }

    public c b() {
        if (this.d == null) {
            this.d = new e(this.c);
        }
        return this.d;
    }

    public void removeCallback(b bVar) {
        this.a.remove(bVar);
        int iIndexOf = this.b.indexOf(bVar);
        if (iIndexOf >= 0) {
            this.b.set(iIndexOf, null);
            this.f = true;
        }
    }

    public void setProvider(c cVar) {
        this.d = cVar;
    }
}
