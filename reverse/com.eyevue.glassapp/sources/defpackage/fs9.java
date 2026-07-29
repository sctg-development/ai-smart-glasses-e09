package defpackage;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class fs9<T> extends b3<T, T> {
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public static final class a<T> extends AtomicReference<o84> implements yv9<T>, o84, Runnable {
        private static final long serialVersionUID = 5566860102500855068L;
        public final yv9<? super T> a;
        public final long b;
        public final TimeUnit c;
        public final e6e d;
        public final boolean e;
        public T f;
        public Throwable m;

        public a(yv9<? super T> actual, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
            this.a = actual;
            this.b = delay;
            this.c = unit;
            this.d = scheduler;
            this.e = delayError;
        }

        public void a(long delay) {
            c94.replace(this, this.d.scheduleDirect(this, delay, this.c));
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(get());
        }

        @Override // defpackage.yv9
        public void onComplete() {
            a(this.b);
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.m = e;
            a(this.e ? this.b : 0L);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            if (c94.setOnce(this, d)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.f = value;
            a(this.b);
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.m;
            if (th != null) {
                this.a.onError(th);
                return;
            }
            T t = this.f;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }
    }

    public fs9(nw9<T> source, long delay, TimeUnit unit, e6e scheduler, boolean delayError) {
        super(source);
        this.b = delay;
        this.c = unit;
        this.d = scheduler;
        this.e = delayError;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super T> observer) {
        this.a.subscribe(new a(observer, this.b, this.c, this.d, this.e));
    }
}
