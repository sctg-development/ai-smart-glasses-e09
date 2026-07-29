package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class g27 extends e6e {
    public final Handler c;
    public final boolean d;

    public static final class a extends e6e.c {
        public final Handler a;
        public final boolean b;
        public volatile boolean c;

        public a(Handler handler, boolean async) {
            this.a = handler;
            this.b = async;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.c = true;
            this.a.removeCallbacksAndMessages(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // e6e.c
        @nrf({"NewApi"})
        public o84 schedule(Runnable run, long delay, TimeUnit unit) {
            if (run == null) {
                throw new NullPointerException("run == null");
            }
            if (unit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.c) {
                return o84.disposed();
            }
            b bVar = new b(this.a, dxd.onSchedule(run));
            Message messageObtain = Message.obtain(this.a, bVar);
            messageObtain.obj = this;
            if (this.b) {
                messageObtain.setAsynchronous(true);
            }
            this.a.sendMessageDelayed(messageObtain, unit.toMillis(delay));
            if (!this.c) {
                return bVar;
            }
            this.a.removeCallbacks(bVar);
            return o84.disposed();
        }
    }

    public static final class b implements Runnable, o84 {
        public final Handler a;
        public final Runnable b;
        public volatile boolean c;

        public b(Handler handler, Runnable delegate) {
            this.a = handler;
            this.b = delegate;
        }

        @Override // defpackage.o84
        public void dispose() {
            this.a.removeCallbacks(this);
            this.c = true;
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return this.c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.b.run();
            } catch (Throwable th) {
                dxd.onError(th);
            }
        }
    }

    public g27(Handler handler, boolean async) {
        this.c = handler;
        this.d = async;
    }

    @Override // defpackage.e6e
    public e6e.c createWorker() {
        return new a(this.c, this.d);
    }

    @Override // defpackage.e6e
    @nrf({"NewApi"})
    public o84 scheduleDirect(Runnable run, long delay, TimeUnit unit) {
        if (run == null) {
            throw new NullPointerException("run == null");
        }
        if (unit == null) {
            throw new NullPointerException("unit == null");
        }
        b bVar = new b(this.c, dxd.onSchedule(run));
        Message messageObtain = Message.obtain(this.c, bVar);
        if (this.d) {
            messageObtain.setAsynchronous(true);
        }
        this.c.sendMessageDelayed(messageObtain, unit.toMillis(delay));
        return bVar;
    }
}
