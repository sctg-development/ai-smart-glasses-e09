package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class gs9<T, U> extends c3<T, T> {
    public final p1d<U> b;

    public static final class a<T, U> implements zv9<T>, p84 {
        public final b<T> a;
        public final p1d<U> b;
        public p84 c;

        public a(zv9<? super T> zv9Var, p1d<U> p1dVar) {
            this.a = new b<>(zv9Var);
            this.b = p1dVar;
        }

        public void a() {
            this.b.subscribe(this.a);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.dispose();
            this.c = d94.DISPOSED;
            cpf.cancel(this.a);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.a.get() == cpf.CANCELLED;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.c = d94.DISPOSED;
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.c = d94.DISPOSED;
            this.a.c = th;
            a();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            if (d94.validate(this.c, p84Var)) {
                this.c = p84Var;
                this.a.a.onSubscribe(this);
            }
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.c = d94.DISPOSED;
            this.a.b = t;
            a();
        }
    }

    public static final class b<T> extends AtomicReference<vof> implements v76<Object> {
        private static final long serialVersionUID = -1215060610805418006L;
        public final zv9<? super T> a;
        public T b;
        public Throwable c;

        public b(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.oof
        public void onComplete() {
            Throwable th = this.c;
            if (th != null) {
                this.a.onError(th);
                return;
            }
            T t = this.b;
            if (t != null) {
                this.a.onSuccess(t);
            } else {
                this.a.onComplete();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            Throwable th2 = this.c;
            if (th2 == null) {
                this.a.onError(th);
            } else {
                this.a.onError(new zm2(th2, th));
            }
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            vof vofVar = get();
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                lazySet(cpfVar);
                vofVar.cancel();
                onComplete();
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            cpf.setOnce(this, vofVar, Long.MAX_VALUE);
        }
    }

    public gs9(ow9<T> ow9Var, p1d<U> p1dVar) {
        super(ow9Var);
        this.b = p1dVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.a.subscribe(new a(zv9Var, this.b));
    }
}
