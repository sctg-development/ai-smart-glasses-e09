package defpackage;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class pze<T> extends oxe<Boolean> {
    public final n2f<? extends T> a;
    public final n2f<? extends T> b;

    public static class a<T> implements l1f<T> {
        public final int a;
        public final wm2 b;
        public final Object[] c;
        public final l1f<? super Boolean> d;
        public final AtomicInteger e;

        public a(int index, wm2 set, Object[] values, l1f<? super Boolean> observer, AtomicInteger count) {
            this.a = index;
            this.b = set;
            this.c = values;
            this.d = observer;
            this.e = count;
        }

        @Override // defpackage.l1f
        public void onError(Throwable e) {
            int andSet = this.e.getAndSet(-1);
            if (andSet != 0 && andSet != 1) {
                dxd.onError(e);
            } else {
                this.b.dispose();
                this.d.onError(e);
            }
        }

        @Override // defpackage.l1f
        public void onSubscribe(o84 d) {
            this.b.add(d);
        }

        @Override // defpackage.l1f
        public void onSuccess(T value) {
            this.c[this.a] = value;
            if (this.e.incrementAndGet() == 2) {
                l1f<? super Boolean> l1fVar = this.d;
                Object[] objArr = this.c;
                l1fVar.onSuccess(Boolean.valueOf(Objects.equals(objArr[0], objArr[1])));
            }
        }
    }

    public pze(n2f<? extends T> first, n2f<? extends T> second) {
        this.a = first;
        this.b = second;
    }

    @Override // defpackage.oxe
    public void subscribeActual(final l1f<? super Boolean> observer) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        wm2 wm2Var = new wm2();
        observer.onSubscribe(wm2Var);
        this.a.subscribe(new a(0, wm2Var, objArr, observer, atomicInteger));
        this.b.subscribe(new a(1, wm2Var, objArr, observer, atomicInteger));
    }
}
