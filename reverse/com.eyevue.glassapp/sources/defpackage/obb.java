package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class obb<T> extends rr2<T> implements u47<T>, rbb<T> {
    public final eeb<T> a;
    public final AtomicReference<b<T>> b;
    public final eeb<T> c;

    public static final class a<T> extends AtomicReference<Object> implements p84 {
        private static final long serialVersionUID = -1100270633763673112L;
        public final vgb<? super T> a;

        public a(vgb<? super T> vgbVar) {
            this.a = vgbVar;
        }

        public void a(b<T> bVar) {
            if (compareAndSet(null, bVar)) {
                return;
            }
            bVar.b(this);
        }

        @Override // defpackage.p84
        public void dispose() {
            Object andSet = getAndSet(this);
            if (andSet == null || andSet == this) {
                return;
            }
            ((b) andSet).b(this);
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return get() == this;
        }
    }

    public static final class b<T> implements vgb<T>, p84 {
        public static final a[] e = new a[0];
        public static final a[] f = new a[0];
        public final AtomicReference<b<T>> a;
        public final AtomicReference<p84> d = new AtomicReference<>();
        public final AtomicReference<a<T>[]> b = new AtomicReference<>(e);
        public final AtomicBoolean c = new AtomicBoolean();

        public b(AtomicReference<b<T>> atomicReference) {
            this.a = atomicReference;
        }

        public boolean a(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.b.get();
                if (aVarArr == f) {
                    return false;
                }
                int length = aVarArr.length;
                aVarArr2 = new a[length + 1];
                System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                aVarArr2[length] = aVar;
            } while (!fra.a(this.b, aVarArr, aVarArr2));
            return true;
        }

        public void b(a<T> aVar) {
            a<T>[] aVarArr;
            a[] aVarArr2;
            do {
                aVarArr = this.b.get();
                int length = aVarArr.length;
                if (length == 0) {
                    return;
                }
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (aVarArr[i].equals(aVar)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i < 0) {
                    return;
                }
                if (length == 1) {
                    aVarArr2 = e;
                } else {
                    a[] aVarArr3 = new a[length - 1];
                    System.arraycopy(aVarArr, 0, aVarArr3, 0, i);
                    System.arraycopy(aVarArr, i + 1, aVarArr3, i, (length - i) - 1);
                    aVarArr2 = aVarArr3;
                }
            } while (!fra.a(this.b, aVarArr, aVarArr2));
        }

        @Override // defpackage.p84
        public void dispose() {
            AtomicReference<a<T>[]> atomicReference = this.b;
            a<T>[] aVarArr = f;
            if (atomicReference.getAndSet(aVarArr) != aVarArr) {
                fra.a(this.a, this, null);
                d94.dispose(this.d);
            }
        }

        @Override // defpackage.p84
        public boolean isDisposed() {
            return this.b.get() == f;
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.nh2
        public void onComplete() {
            fra.a(this.a, this, null);
            for (a<T> aVar : this.b.getAndSet(f)) {
                aVar.a.onComplete();
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            fra.a(this.a, this, null);
            a<T>[] andSet = this.b.getAndSet(f);
            if (andSet.length == 0) {
                exd.onError(th);
                return;
            }
            for (a<T> aVar : andSet) {
                aVar.a.onError(th);
            }
        }

        @Override // defpackage.vgb
        public void onNext(T t) {
            for (a<T> aVar : this.b.get()) {
                aVar.a.onNext(t);
            }
        }

        @Override // defpackage.vgb, defpackage.zv9, defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            d94.setOnce(this.d, p84Var);
        }
    }

    public static final class c<T> implements eeb<T> {
        public final AtomicReference<b<T>> a;

        public c(AtomicReference<b<T>> atomicReference) {
            this.a = atomicReference;
        }

        @Override // defpackage.eeb
        public void subscribe(vgb<? super T> vgbVar) {
            a aVar = new a(vgbVar);
            vgbVar.onSubscribe(aVar);
            while (true) {
                b<T> bVar = this.a.get();
                if (bVar == null || bVar.isDisposed()) {
                    b<T> bVar2 = new b<>(this.a);
                    if (fra.a(this.a, bVar, bVar2)) {
                        bVar = bVar2;
                    } else {
                        continue;
                    }
                }
                if (bVar.a(aVar)) {
                    aVar.a(bVar);
                    return;
                }
            }
        }
    }

    private obb(eeb<T> eebVar, eeb<T> eebVar2, AtomicReference<b<T>> atomicReference) {
        this.c = eebVar;
        this.a = eebVar2;
        this.b = atomicReference;
    }

    public static <T> rr2<T> create(eeb<T> eebVar) {
        AtomicReference atomicReference = new AtomicReference();
        return exd.onAssembly((rr2) new obb(new c(atomicReference), eebVar, atomicReference));
    }

    @Override // defpackage.rr2
    public void connect(su2<? super p84> su2Var) {
        b<T> bVar;
        while (true) {
            bVar = this.b.get();
            if (bVar != null && !bVar.isDisposed()) {
                break;
            }
            b<T> bVar2 = new b<>(this.b);
            if (fra.a(this.b, bVar, bVar2)) {
                bVar = bVar2;
                break;
            }
        }
        boolean z = false;
        if (!bVar.c.get() && bVar.c.compareAndSet(false, true)) {
            z = true;
        }
        try {
            su2Var.accept(bVar);
            if (z) {
                this.a.subscribe(bVar);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            throw az4.wrapOrThrow(th);
        }
    }

    @Override // defpackage.rbb
    public eeb<T> publishSource() {
        return this.a;
    }

    @Override // defpackage.u47
    public eeb<T> source() {
        return this.a;
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(vgb<? super T> vgbVar) {
        this.c.subscribe(vgbVar);
    }
}
