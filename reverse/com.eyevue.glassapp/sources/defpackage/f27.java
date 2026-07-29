package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class f27 extends d6e {
    public final Handler c;
    public final boolean d;

    public static final class a extends d6e.c {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public a(Handler handler, boolean z) {
            this.a = handler;
            this.b = z;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // d6e.c
        @nrf({"NewApi"})
        public p84 schedule(Runnable runnable, long j, TimeUnit timeUnit) {
            if (runnable == null) {
                throw new NullPointerException("run == null");
            }
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.c) {
                return s94.disposed();
            }
            b bVar = new b(this.a, exd.onSchedule(runnable));
            Message messageObtain = Message.obtain(this.a, bVar);
            messageObtain.obj = this;
            if (this.b) {
                messageObtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.c) {
                return bVar;
            }
            this.a.removeCallbacks(bVar);
            return s94.disposed();
        }
    }

    public static final class b implements Runnable, p84 {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public b(Handler handler, Runnable runnable) {
            this.a = handler;
            this.b = runnable;
        }

        @Override // defpackage.p84
        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                exd.onError(th);
            }
        }
    }

    public f27(Handler handler, boolean z) {
        this.c = handler;
        this.d = z;
    }

    @Override // defpackage.d6e
    public d6e.c createWorker() {
        return new a(this.c, this.d);
    }

    @Override // defpackage.d6e
    @nrf({"NewApi"})
    public p84 scheduleDirect(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.c, exd.onSchedule(runnable));
        Message messageObtain = Message.obtain(this.c, bVar);
        if (this.d) {
            messageObtain.setAsynchronous(true);
        }
        this.c.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
        return bVar;
    }
}
