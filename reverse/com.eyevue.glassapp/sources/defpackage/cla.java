package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class cla<T> implements zwe<T> {
    public final AtomicReference<a<T>> a = new AtomicReference<>();
    public final AtomicReference<a<T>> b = new AtomicReference<>();

    public static final class a<E> extends AtomicReference<a<E>> {
        private static final long serialVersionUID = 2404266111789071508L;
        public E a;

        public a() {
        }

        public E getAndNullValue() {
            E eLpValue = lpValue();
            spValue(null);
            return eLpValue;
        }

        public E lpValue() {
            return this.a;
        }

        public a<E> lvNext() {
            return get();
        }

        public void soNext(a<E> aVar) {
            lazySet(aVar);
        }

        public void spValue(E e) {
            this.a = e;
        }

        public a(E e) {
            spValue(e);
        }
    }

    public cla() {
        a<T> aVar = new a<>();
        d(aVar);
        e(aVar);
    }

    public a<T> a() {
        return this.b.get();
    }

    public a<T> b() {
        return this.b.get();
    }

    public a<T> c() {
        return this.a.get();
    }

    @Override // defpackage.fxe
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    public void d(a<T> aVar) {
        this.b.lazySet(aVar);
    }

    public a<T> e(a<T> aVar) {
        return this.a.getAndSet(aVar);
    }

    @Override // defpackage.fxe
    public boolean isEmpty() {
        return b() == c();
    }

    @Override // defpackage.fxe
    public boolean offer(T t) {
        if (t == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(t);
        e(aVar).soNext(aVar);
        return true;
    }

    @Override // defpackage.zwe, defpackage.fxe
    @g1b
    public T poll() {
        a<T> aVarLvNext;
        a<T> aVarA = a();
        a<T> aVarLvNext2 = aVarA.lvNext();
        if (aVarLvNext2 != null) {
            T andNullValue = aVarLvNext2.getAndNullValue();
            d(aVarLvNext2);
            return andNullValue;
        }
        if (aVarA == c()) {
            return null;
        }
        do {
            aVarLvNext = aVarA.lvNext();
        } while (aVarLvNext == null);
        T andNullValue2 = aVarLvNext.getAndNullValue();
        d(aVarLvNext);
        return andNullValue2;
    }

    @Override // defpackage.fxe
    public boolean offer(T t, T t2) {
        offer(t);
        offer(t2);
        return true;
    }
}
