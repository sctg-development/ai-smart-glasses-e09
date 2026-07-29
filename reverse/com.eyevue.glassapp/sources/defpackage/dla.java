package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes6.dex */
public final class dla<T> implements ywe<T> {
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

        public void soNext(a<E> n) {
            lazySet(n);
        }

        public void spValue(E newValue) {
            this.a = newValue;
        }

        public a(E val) {
            spValue(val);
        }
    }

    public dla() {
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

    @Override // defpackage.exe
    public void clear() {
        while (poll() != null && !isEmpty()) {
        }
    }

    public void d(a<T> node) {
        this.b.lazySet(node);
    }

    public a<T> e(a<T> node) {
        return this.a.getAndSet(node);
    }

    @Override // defpackage.exe
    public boolean isEmpty() {
        return b() == c();
    }

    @Override // defpackage.exe
    public boolean offer(final T e) {
        if (e == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        a<T> aVar = new a<>(e);
        e(aVar).soNext(aVar);
        return true;
    }

    @Override // defpackage.ywe, defpackage.exe
    @h1b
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

    @Override // defpackage.exe
    public boolean offer(T v1, T v2) {
        offer(v1);
        offer(v2);
        return true;
    }
}
