package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class o3f<T, R> extends oxe<R> {
    public final Iterable<? extends n2f<? extends T>> a;
    public final im6<? super Object[], ? extends R> b;

    public final class a implements im6<T, R> {
        public a() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            R rApply = o3f.this.b.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public o3f(Iterable<? extends n2f<? extends T>> sources, im6<? super Object[], ? extends R> zipper) {
        this.a = sources;
        this.b = zipper;
    }

    @Override // defpackage.oxe
    public void subscribeActual(l1f<? super R> observer) {
        n2f[] n2fVarArr = new n2f[8];
        try {
            int i = 0;
            for (n2f<? extends T> n2fVar : this.a) {
                if (n2fVar == null) {
                    ur4.error(new NullPointerException("One of the sources is null"), observer);
                    return;
                }
                if (i == n2fVarArr.length) {
                    n2fVarArr = (n2f[]) Arrays.copyOf(n2fVarArr, (i >> 2) + i);
                }
                int i2 = i + 1;
                n2fVarArr[i] = n2fVar;
                i = i2;
            }
            if (i == 0) {
                ur4.error(new NoSuchElementException(), observer);
                return;
            }
            if (i == 1) {
                n2fVarArr[0].subscribe(new d1f.a(observer, new a()));
                return;
            }
            m3f.b bVar = new m3f.b(observer, i, this.b);
            observer.onSubscribe(bVar);
            for (int i3 = 0; i3 < i && !bVar.isDisposed(); i3++) {
                n2fVarArr[i3].subscribe(bVar.c[i3]);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
