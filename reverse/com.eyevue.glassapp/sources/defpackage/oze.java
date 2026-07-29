package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class oze<T> extends pxe<Boolean> {
    public final o2f<? extends T> a;
    public final o2f<? extends T> b;

    public static class a<T> implements m1f<T> {
        public final int a;
        public final xm2 b;
        public final Object[] c;
        public final m1f<? super Boolean> d;
        public final AtomicInteger e;

        public a(int i, xm2 xm2Var, Object[] objArr, m1f<? super Boolean> m1fVar, AtomicInteger atomicInteger) {
            this.a = i;
            this.b = xm2Var;
            this.c = objArr;
            this.d = m1fVar;
            this.e = atomicInteger;
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onError(Throwable th) {
            int i;
            do {
                i = this.e.get();
                if (i >= 2) {
                    exd.onError(th);
                    return;
                }
            } while (!this.e.compareAndSet(i, 2));
            this.b.dispose();
            this.d.onError(th);
        }

        @Override // defpackage.m1f, defpackage.nh2
        public void onSubscribe(p84 p84Var) {
            this.b.add(p84Var);
        }

        @Override // defpackage.m1f
        public void onSuccess(T t) {
            this.c[this.a] = t;
            if (this.e.incrementAndGet() == 2) {
                m1f<? super Boolean> m1fVar = this.d;
                Object[] objArr = this.c;
                m1fVar.onSuccess(Boolean.valueOf(d3b.equals(objArr[0], objArr[1])));
            }
        }
    }

    public oze(o2f<? extends T> o2fVar, o2f<? extends T> o2fVar2) {
        this.a = o2fVar;
        this.b = o2fVar2;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super Boolean> m1fVar) {
        AtomicInteger atomicInteger = new AtomicInteger();
        Object[] objArr = {null, null};
        xm2 xm2Var = new xm2();
        m1fVar.onSubscribe(xm2Var);
        this.a.subscribe(new a(0, xm2Var, objArr, m1fVar, atomicInteger));
        this.b.subscribe(new a(1, xm2Var, objArr, m1fVar, atomicInteger));
    }
}
