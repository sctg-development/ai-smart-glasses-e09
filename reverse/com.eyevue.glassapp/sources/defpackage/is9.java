package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class is9<T, U> extends c3<T, T> {
    public final p1d<U> b;

    public static final class a<T> extends AtomicReference<p84> implements zv9<T> {
        private static final long serialVersionUID = 706635022205076709L;
        public final zv9<? super T> a;

        public a(zv9<? super T> zv9Var) {
            this.a = zv9Var;
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.onComplete();
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.onError(th);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.onSuccess(t);
        }
    }

    public static final class b<T> implements v76<Object>, p84 {
        public final a<T> a;
        public ow9<T> b;
        public vof c;

        public b(zv9<? super T> zv9Var, ow9<T> ow9Var) {
            this.a = new a<>(zv9Var);
            this.b = ow9Var;
        }

        public void a() {
            ow9<T> ow9Var = this.b;
            this.b = null;
            ow9Var.subscribe(this.a);
        }

        @Override // defpackage.p84
        public void dispose() {
            this.c.cancel();
            this.c = cpf.CANCELLED;
            d94.dispose(this.a);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return d94.isDisposed(this.a.get());
        }

        @Override // defpackage.oof
        public void onComplete() {
            vof vofVar = this.c;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                this.c = cpfVar;
                a();
            }
        }

        @Override // defpackage.oof
        public void onError(Throwable th) {
            vof vofVar = this.c;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar == cpfVar) {
                exd.onError(th);
            } else {
                this.c = cpfVar;
                this.a.a.onError(th);
            }
        }

        @Override // defpackage.oof
        public void onNext(Object obj) {
            vof vofVar = this.c;
            cpf cpfVar = cpf.CANCELLED;
            if (vofVar != cpfVar) {
                vofVar.cancel();
                this.c = cpfVar;
                a();
            }
        }

        @Override // defpackage.v76, defpackage.oof
        public void onSubscribe(vof vofVar) {
            if (cpf.validate(this.c, vofVar)) {
                this.c = vofVar;
                this.a.a.onSubscribe(this);
                vofVar.request(Long.MAX_VALUE);
            }
        }
    }

    public is9(ow9<T> ow9Var, p1d<U> p1dVar) {
        super(ow9Var);
        this.b = p1dVar;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super T> zv9Var) {
        this.b.subscribe(new b(zv9Var, this.a));
    }
}
