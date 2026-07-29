package defpackage;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes6.dex */
public final class by9<T, R> extends fr9<R> {
    public final Iterable<? extends nw9<? extends T>> a;
    public final im6<? super Object[], ? extends R> b;

    public final class a implements im6<T, R> {
        public a() {
        }

        @Override // defpackage.im6
        public R apply(T t) throws Throwable {
            R rApply = by9.this.b.apply(new Object[]{t});
            Objects.requireNonNull(rApply, "The zipper returned a null value");
            return rApply;
        }
    }

    public by9(Iterable<? extends nw9<? extends T>> sources, im6<? super Object[], ? extends R> zipper) {
        this.a = sources;
        this.b = zipper;
    }

    @Override // defpackage.fr9
    public void subscribeActual(yv9<? super R> observer) {
        nw9[] nw9VarArr = new nw9[8];
        try {
            int i = 0;
            for (nw9<? extends T> nw9Var : this.a) {
                if (nw9Var == null) {
                    ur4.error(new NullPointerException("One of the sources is null"), observer);
                    return;
                }
                if (i == nw9VarArr.length) {
                    nw9VarArr = (nw9[]) Arrays.copyOf(nw9VarArr, (i >> 2) + i);
                }
                int i2 = i + 1;
                nw9VarArr[i] = nw9Var;
                i = i2;
            }
            if (i == 0) {
                ur4.complete(observer);
                return;
            }
            if (i == 1) {
                nw9VarArr[0].subscribe(new ov9.a(observer, new a()));
                return;
            }
            zx9.b bVar = new zx9.b(observer, i, this.b);
            observer.onSubscribe(bVar);
            for (int i3 = 0; i3 < i && !bVar.isDisposed(); i3++) {
                nw9VarArr[i3].subscribe(bVar.c[i3]);
            }
        } catch (Throwable th) {
            fz4.throwIfFatal(th);
            ur4.error(th, observer);
        }
    }
}
