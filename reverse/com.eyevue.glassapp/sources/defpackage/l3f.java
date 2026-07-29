package defpackage;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class l3f<T, R> extends pxe<R> {
    public final o2f<? extends T>[] a;
    public final fm6<? super Object[], ? extends R> b;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(l3f.this.b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }

    public static final class b<T, R> extends AtomicInteger implements p84 {
        private static final long serialVersionUID = -5556924161382950569L;
        public final m1f<? super R> a;
        public final fm6<? super Object[], ? extends R> b;
        public final c<T>[] c;
        public final Object[] d;

        public b(m1f<? super R> m1fVar, int i, fm6<? super Object[], ? extends R> fm6Var) {
            super(i);
            this.a = m1fVar;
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

        public void b(Throwable th, int i) {
            if (getAndSet(0) <= 0) {
                exd.onError(th);
            } else {
                a(i);
                this.a.onError(th);
            }
        }

        public void c(T t, int i) {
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

    public static final class c<T> extends AtomicReference<p84> implements m1f<T> {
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

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            this.a.b(th, this.b);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this, p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.a.c(t, this.b);
        }
    }

    public l3f(o2f<? extends T>[] o2fVarArr, fm6<? super Object[], ? extends R> fm6Var) {
        this.a = o2fVarArr;
        this.b = fm6Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        o2f<? extends T>[] o2fVarArr = this.a;
        int length = o2fVarArr.length;
        if (length == 1) {
            o2fVarArr[0].subscribe(new c1f.a(m1fVar, new a()));
            return;
        }
        b bVar = new b(m1fVar, length, this.b);
        m1fVar.onSubscribe(bVar);
        for (int i = 0; i < length && !bVar.isDisposed(); i++) {
            o2f<? extends T> o2fVar = o2fVarArr[i];
            if (o2fVar == null) {
                bVar.b(new NullPointerException("One of the sources is null"), i);
                return;
            }
            o2fVar.subscribe(bVar.c[i]);
        }
    }
}
