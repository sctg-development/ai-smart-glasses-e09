package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class zx9<T, R> extends fr9<R> {
    public final nw9<? extends T>[] a;
    public final im6<? super Object[], ? extends R> b;

    public final class a implements im6<T, R> {
        public a() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            R rApply = zx9.this.b.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public static final class b<T, R> extends AtomicInteger implements o84 {
        private static final long serialVersionUID = -5556924161382950569L;
        public final yv9<? super R> a;
        public final im6<? super Object[], ? extends R> b;
        public final c<T>[] c;
        public Object[] d;

        public b(yv9<? super R> observer, int n, im6<? super Object[], ? extends R> zipper) {
            super(n);
            this.a = observer;
            this.b = zipper;
            c<T>[] cVarArr = new c[n];
            for (int i = 0; i < n; i++) {
                cVarArr[i] = new c<>(this, i);
            }
            this.c = cVarArr;
            this.d = new Object[n];
        }

        public void a(int index) {
            c<T>[] cVarArr = this.c;
            int length = cVarArr.length;
            for (int i = 0; i < index; i++) {
                cVarArr[i].dispose();
            }
            while (true) {
                index++;
                if (index >= length) {
                    return;
                } else {
                    cVarArr[index].dispose();
                }
            }
        }

        public void b(int index) {
            if (getAndSet(0) > 0) {
                a(index);
                this.d = null;
                this.a.onComplete();
            }
        }

        public void c(Throwable ex, int index) {
            if (getAndSet(0) <= 0) {
                dxd.onError(ex);
                return;
            }
            a(index);
            this.d = null;
            this.a.onError(ex);
        }

        public void d(T value, int index) {
            Object[] objArr = this.d;
            if (objArr != null) {
                objArr[index] = value;
            }
            if (decrementAndGet() == 0) {
                try {
                    R rApply = this.b.apply(objArr);
                    Objects.requireNonNull(rApply, "The zipper returned a null value");
                    this.d = null;
                    this.a.onSuccess(rApply);
                } catch (Throwable th) {
                    fz4.throwIfFatal(th);
                    this.d = null;
                    this.a.onError(th);
                }
            }
        }

        @Override // defpackage.o84
        public void dispose() {
            if (getAndSet(0) > 0) {
                for (c<T> cVar : this.c) {
                    cVar.dispose();
                }
                this.d = null;
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return get() <= 0;
        }
    }

    public static final class c<T> extends AtomicReference<o84> implements yv9<T> {
        private static final long serialVersionUID = 3323743579927613702L;
        public final b<T, ?> a;
        public final int b;

        public c(b<T, ?> parent, int index) {
            this.a = parent;
            this.b = index;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.yv9
        public void onComplete() {
            this.a.b(this.b);
        }

        @Override // defpackage.yv9, defpackage.l1f
        public void onError(Throwable e) {
            this.a.c(e, this.b);
        }

        @Override // defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }

        @Override // defpackage.yv9
        public void onSuccess(T value) {
            this.a.d(value, this.b);
        }
    }

    public zx9(nw9<? extends T>[] sources, im6<? super Object[], ? extends R> zipper) {
        this.a = sources;
        this.b = zipper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        nw9<? extends T>[] nw9VarArr = this.a;
        int length = nw9VarArr.length;
        if (length == 1) {
            nw9VarArr[0].subscribe(new ov9.a(observer, new a()));
            return;
        }
        b bVar = new b(observer, length, this.b);
        observer.onSubscribe(bVar);
        for (int i = 0; i < length && !bVar.isDisposed(); i++) {
            nw9<? extends T> nw9Var = nw9VarArr[i];
            if (nw9Var == null) {
                bVar.c(new NullPointerException("One of the sources is null"), i);
                return;
            }
            nw9Var.subscribe(bVar.c[i]);
        }
    }
}
