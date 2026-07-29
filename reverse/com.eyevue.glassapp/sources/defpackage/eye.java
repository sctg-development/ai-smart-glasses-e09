package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class eye<T> extends oxe<T> {
    public final n2f<? extends T> a;
    public final long b;
    public final TimeUnit c;
    public final e6e d;
    public final boolean e;

    public final class a implements l1f<T> {
        public final che a;
        public final l1f<? super T> b;

        /* JADX INFO: renamed from: eye$a$a, reason: collision with other inner class name */
        public final class RunnableC0349a implements Runnable {
            public final Throwable a;

            public RunnableC0349a(Throwable e) {
                this.a = e;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.onError(this.a);
            }
        }

        public final class b implements Runnable {
            public final T a;

            public b(T value) {
                this.a = value;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.onSuccess(this.a);
            }
        }

        public a(che sd, l1f<? super T> observer) {
            this.a = sd;
            this.b = observer;
        }

        @Override // defpackage.l1f
        public void onError(final Throwable e) {
            che cheVar = this.a;
            e6e e6eVar = eye.this.d;
            RunnableC0349a runnableC0349a = new RunnableC0349a(e);
            eye eyeVar = eye.this;
            cheVar.replace(e6eVar.scheduleDirect(runnableC0349a, eyeVar.e ? eyeVar.b : 0L, eyeVar.c));
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.a.replace(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(final T value) {
            che cheVar = this.a;
            e6e e6eVar = eye.this.d;
            b bVar = new b(value);
            eye eyeVar = eye.this;
            cheVar.replace(e6eVar.scheduleDirect(bVar, eyeVar.b, eyeVar.c));
        }
    }

    public eye(n2f<? extends T> source, long time, TimeUnit unit, e6e scheduler, boolean delayError) {
        this.a = source;
        this.b = time;
        this.c = unit;
        this.d = scheduler;
        this.e = delayError;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super T> observer) {
        che cheVar = new che();
        observer.onSubscribe(cheVar);
        this.a.subscribe(new a(cheVar, observer));
    }
}
