package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class dye<T> extends pxe<T> {
    public final o2f<? extends T> a;
    public final long b;
    public final TimeUnit c;
    public final d6e d;
    public final boolean e;

    public final class a implements m1f<T> {
        public final dhe a;
        public final m1f<? super T> b;

        /* JADX INFO: renamed from: dye$a$a, reason: collision with other inner class name */
        public final class RunnableC0328a implements Runnable {
            public final Throwable a;

            public RunnableC0328a(Throwable th) {
                this.a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.onError(this.a);
            }
        }

        public final class b implements Runnable {
            public final T a;

            public b(T t) {
                this.a = t;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.b.onSuccess(this.a);
            }
        }

        public a(dhe dheVar, m1f<? super T> m1fVar) {
            this.a = dheVar;
            this.b = m1fVar;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            dhe dheVar = this.a;
            d6e d6eVar = dye.this.d;
            RunnableC0328a runnableC0328a = new RunnableC0328a(th);
            dye dyeVar = dye.this;
            dheVar.replace(d6eVar.scheduleDirect(runnableC0328a, dyeVar.e ? dyeVar.b : 0L, dyeVar.c));
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.a.replace(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            dhe dheVar = this.a;
            d6e d6eVar = dye.this.d;
            b bVar = new b(t);
            dye dyeVar = dye.this;
            dheVar.replace(d6eVar.scheduleDirect(bVar, dyeVar.b, dyeVar.c));
        }
    }

    public dye(o2f<? extends T> o2fVar, long j, TimeUnit timeUnit, d6e d6eVar, boolean z) {
        this.a = o2fVar;
        this.b = j;
        this.c = timeUnit;
        this.d = d6eVar;
        this.e = z;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        dhe dheVar = new dhe();
        m1fVar.onSubscribe(dheVar);
        this.a.subscribe(new a(dheVar, m1fVar));
    }
}
