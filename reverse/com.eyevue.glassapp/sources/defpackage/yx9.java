package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class yx9<T, R> extends gr9<R> {
    public final ow9<? extends T>[] a;
    public final fm6<? super Object[], ? extends R> b;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(yx9.this.b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }

    public static final class b<T, R> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = -5556924161382950569L;
        public final zv9<? super R> a;
        public final fm6<? super Object[], ? extends R> b;
        public final c<T>[] c;
        public final Object[] d;

        public b(zv9<? super R> zv9Var, int i, fm6<? super Object[], ? extends R> fm6Var) {
            super(i);
            this.a = zv9Var;
            this.b = fm6Var;
            c<T>[] cVarArr = new c[i];
            for (int i2 = 0; i2 < i; i2++) {
                cVarArr[i2] = new c<>(this, i2);
            }
            this.c = cVarArr;
            this.d = new Object[i];
        }

        public void a(int i) {
            c<T>[] cVarArr = this.c;
            int length = cVarArr.length;
            for (int i2 = 0; i2 < i; i2++) {
                cVarArr[i2].dispose();
            }
            while (true) {
                i++;
                if (i >= length) {
                    return;
                } else {
                    cVarArr[i].dispose();
                }
            }
        }

        public void b(int i) {
            if (getAndSet(0) > 0) {
                a(i);
                this.a.onComplete();
            }
        }

        public void c(Throwable th, int i) {
            if (getAndSet(0) <= 0) {
                exd.onError(th);
            } else {
                a(i);
                this.a.onError(th);
            }
        }

        public void d(T t, int i) {
            this.d[i] = t;
            if (decrementAndGet() == 0) {
                try {
                    this.a.onSuccess(d3b.requireNonNull(this.b.apply(this.d), "The zipper returned a null value"));
                } catch (Throwable th) {
                    ez4.throwIfFatal(th);
                    this.a.onError(th);
                }
            }
        }

        @Override // defpackage.p84
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.c) {
                    cVar.dispose();
                }
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    public static final class c<T> extends AtomicReference<p84> implements zv9<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        public final b<T, ?> a;
        public final int b;

        public c(b<T, ?> bVar, int i) {
            this.a = bVar;
            this.b = i;
        }

        public void dispose() {
            d94.dispose(this);
        }

        @Override // defpackage.zv9, defpackage.nh2
        public void onComplete() {
            this.a.b(this.b);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.c(th, this.b);
        }

        @Override // defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.zv9, defpackage.m1f
        public void onSuccess(T t) {
            this.a.d(t, this.b);
        }
    }

    public yx9(ow9<? extends T>[] ow9VarArr, fm6<? super Object[], ? extends R> fm6Var) {
        this.a = ow9VarArr;
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        ow9<? extends T>[] ow9VarArr = this.a;
        int length = ow9VarArr.length;
        if (length == 1) {
            ow9VarArr[0].subscribe(new nv9.a(zv9Var, new a()));
            return;
        }
        b bVar = new b(zv9Var, length, this.b);
        zv9Var.onSubscribe(bVar);
        for (int i = 0; i < length && !bVar.isDisposed(); i++) {
            ow9<? extends T> ow9Var = ow9VarArr[i];
            if (ow9Var == null) {
                bVar.c(new NullPointerException("One of the sources is null"), i);
                return;
            }
            ow9Var.subscribe(bVar.c[i]);
        }
    }
}
