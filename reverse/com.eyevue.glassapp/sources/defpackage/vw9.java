package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class vw9<T> extends pxe<T> implements s47<T> {
    public final ow9<T> a;
    public final o2f<? extends T> b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T>, p84 {
        private static final long serialVersionUID = 4603919676453758899L;
        public final m1f<? super T> a;
        public final o2f<? extends T> b;

        /* JADX INFO: renamed from: vw9$a$a, reason: collision with other inner class name */
        public static final class C0752a<T> implements m1f<T> {
            public final m1f<? super T> a;
            public final AtomicReference<p84> b;

            public C0752a(m1f<? super T> m1fVar, AtomicReference<p84> atomicReference) {
                this.a = m1fVar;
                this.b = atomicReference;
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onError(Throwable th) {
                this.a.onError(th);
            }

            @Override // defpackage.m1f, defpackage.nh2
            public void onSubscribe(p84 p84Var) {
                d94.setOnce(this.b, p84Var);
            }

            @Override // defpackage.m1f
            public void onSuccess(T t) {
                this.a.onSuccess(t);
            }
        }

        public a(m1f<? super T> m1fVar, o2f<? extends T> o2fVar) {
            this.a = m1fVar;
            this.b = o2fVar;
        }

        @Override // defpackage.p84
        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(get());
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            p84 p84Var = get();
            if (p84Var == d94.DISPOSED || !compareAndSet(p84Var, null)) {
                return;
            }
            this.b.subscribe(new C0752a(this.a, this));
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.setOnce(this, p84Var)) {
                this.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public vw9(ow9<T> ow9Var, o2f<? extends T> o2fVar) {
        this.a = ow9Var;
        this.b = o2fVar;
    }

    @Override // defpackage.s47
    public ow9<T> source() {
        return this.a;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super T> m1fVar) {
        this.a.subscribe(new a(m1fVar, this.b));
    }
}
