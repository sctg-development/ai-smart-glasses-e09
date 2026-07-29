package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes6.dex */
public final class n3f<T, R> extends pxe<R> {
    public final Iterable<? extends o2f<? extends T>> a;
    public final fm6<? super Object[], ? extends R> b;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(n3f.this.b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }

    public n3f(Iterable<? extends o2f<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        this.a = iterable;
        this.b = fm6Var;
    }

    @Override // defpackage.pxe
    public void subscribeActual(m1f<? super R> m1fVar) {
        o2f[] o2fVarArr = new o2f[8];
        try {
            int i = 0;
            for (o2f<? extends T> o2fVar : this.a) {
                if (o2fVar == null) {
                    vr4.error(new NullPointerException("One of the sources is null"), m1fVar);
                    return;
                }
                if (i == o2fVarArr.length) {
                    o2fVarArr = (o2f[]) Arrays.copyOf(o2fVarArr, (i >> 2) + i);
                }
                int i2 = i + 1;
                o2fVarArr[i] = o2fVar;
                i = i2;
            }
            if (i == 0) {
                vr4.error(new NoSuchElementException(), m1fVar);
                return;
            }
            if (i == 1) {
                o2fVarArr[0].subscribe(new c1f.a(m1fVar, new a()));
                return;
            }
            l3f.b bVar = new l3f.b(m1fVar, i, this.b);
            m1fVar.onSubscribe(bVar);
            for (int i3 = 0; i3 < i && !bVar.isDisposed(); i3++) {
                o2fVarArr[i3].subscribe(bVar.c[i3]);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, m1fVar);
        }
    }
}
