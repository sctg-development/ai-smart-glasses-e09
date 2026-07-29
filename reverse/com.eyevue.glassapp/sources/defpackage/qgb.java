package defpackage;

import java.util.Arrays;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes6.dex */
public final class qgb<T, R> extends w3<T, R> {

    @h1b
    public final deb<?>[] b;

    @h1b
    public final Iterable<? extends deb<?>> c;

    @iya
    public final im6<? super Object[], R> d;

    public final class a implements im6<T, R> {
        public a() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            R rApply = qgb.this.d.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The combiner returned a null value");
            return rApply;
        }
    }

    public static final class b<T, R> extends AtomicInteger implements wgb<T>, o84 {
        private static final long serialVersionUID = 1577321883966341961L;
        public final wgb<? super R> a;
        public final im6<? super Object[], R> b;
        public final c[] c;
        public final AtomicReferenceArray<Object> d;
        public final AtomicReference<o84> e;
        public final mb0 f;
        public volatile boolean m;

        public b(wgb<? super R> actual, im6<? super Object[], R> combiner, int n) {
            this.a = actual;
            this.b = combiner;
            c[] cVarArr = new c[n];
            for (int i = 0; i < n; i++) {
                cVarArr[i] = new c(this, i);
            }
            this.c = cVarArr;
            this.d = new AtomicReferenceArray<>(n);
            this.e = new AtomicReference<>();
            this.f = new mb0();
        }

        public void a(int index) {
            c[] cVarArr = this.c;
            for (int i = 0; i < cVarArr.length; i++) {
                if (i != index) {
                    cVarArr[i].dispose();
                }
            }
        }

        public void b(int index, boolean nonEmpty) {
            if (nonEmpty) {
                return;
            }
            this.m = true;
            a(index);
            q17.onComplete(this.a, this, this.f);
        }

        public void c(int index, Throwable t) {
            this.m = true;
            c94.dispose(this.e);
            a(index);
            q17.onError(this.a, t, this, this.f);
        }

        public void d(int index, Object o) {
            this.d.set(index, o);
        }

        @Override // defpackage.o84
        public void dispose() {
            c94.dispose(this.e);
            for (c cVar : this.c) {
                cVar.dispose();
            }
        }

        public void e(deb<?>[] others, int n) {
            c[] cVarArr = this.c;
            AtomicReference<o84> atomicReference = this.e;
            for (int i = 0; i < n && !c94.isDisposed(atomicReference.get()) && !this.m; i++) {
                others[i].subscribe(cVarArr[i]);
            }
        }

        @Override // defpackage.o84
        public boolean isDisposed() {
            return c94.isDisposed(this.e.get());
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            if (this.m) {
                return;
            }
            this.m = true;
            a(-1);
            q17.onComplete(this.a, this, this.f);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            if (this.m) {
                dxd.onError(t);
                return;
            }
            this.m = true;
            a(-1);
            q17.onError(this.a, t, this, this.f);
        }

        @Override // defpackage.wgb
        public void onNext(T t) {
            if (this.m) {
                return;
            }
            AtomicReferenceArray<Object> atomicReferenceArray = this.d;
            int length = atomicReferenceArray.length();
            Object[] objArr = new Object[length + 1];
            int i = 0;
            objArr[0] = t;
            while (i < length) {
                Object obj = atomicReferenceArray.get(i);
                if (obj == null) {
                    return;
                }
                i++;
                objArr[i] = obj;
            }
            try {
                R rApply = this.b.apply(objArr);
                Objects.requireNonNull(rApply, "combiner returned a null value");
                q17.onNext(this.a, rApply, this, this.f);
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                dispose();
                onError(th);
            }
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this.e, d);
        }
    }

    public static final class c extends AtomicReference<o84> implements wgb<Object> {
        private static final long serialVersionUID = 3256684027868224024L;
        public final b<?, ?> a;
        public final int b;
        public boolean c;

        public c(b<?, ?> parent, int index) {
            this.a = parent;
            this.b = index;
        }

        public void dispose() {
            c94.dispose(this);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onComplete() {
            this.a.b(this.b, this.c);
        }

        @Override // defpackage.wgb
        public void onError(Throwable t) {
            this.a.c(this.b, t);
        }

        @Override // defpackage.wgb
        public void onNext(Object t) {
            if (!this.c) {
                this.c = true;
            }
            this.a.d(this.b, t);
        }

        @Override // defpackage.wgb, defpackage.yv9
        public void onSubscribe(o84 d) {
            c94.setOnce(this, d);
        }
    }

    public qgb(@iya deb<T> source, @iya deb<?>[] otherArray, @iya im6<? super Object[], R> combiner) {
        super(source);
        this.b = otherArray;
        this.c = null;
        this.d = combiner;
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super R> observer) {
        int length;
        deb<?>[] debVarArr = this.b;
        if (debVarArr == null) {
            debVarArr = new deb[8];
            try {
                length = 0;
                for (deb<?> debVar : this.c) {
                    if (length == debVarArr.length) {
                        debVarArr = (deb[]) Arrays.copyOf(debVarArr, (length >> 1) + length);
                    }
                    int i = length + 1;
                    debVarArr[length] = debVar;
                    length = i;
                }
            } catch (Throwable th) {
                fz4.throwIfFatal(th);
                ur4.error(th, observer);
                return;
            }
        } else {
            length = debVarArr.length;
        }
        if (length == 0) {
            new oab(this.a, new a()).subscribeActual(observer);
            return;
        }
        b bVar = new b(observer, this.d, length);
        observer.onSubscribe(bVar);
        bVar.e(debVarArr, length);
        this.a.subscribe(bVar);
    }

    public qgb(@iya deb<T> source, @iya Iterable<? extends deb<?>> otherIterable, @iya im6<? super Object[], R> combiner) {
        super(source);
        this.b = null;
        this.c = otherIterable;
        this.d = combiner;
    }
}
