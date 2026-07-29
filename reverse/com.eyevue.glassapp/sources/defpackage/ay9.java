package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class ay9<T, R> extends gr9<R> {
    public final Iterable<? extends ow9<? extends T>> a;
    public final fm6<? super Object[], ? extends R> b;

    public final class a implements fm6<T, R> {
        public a() {
        }

        @Override // defpackage.fm6
        public R apply(T t) throws Exception {
            return (R) d3b.requireNonNull(ay9.this.b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }

    public ay9(Iterable<? extends ow9<? extends T>> iterable, fm6<? super Object[], ? extends R> fm6Var) {
        this.a = iterable;
        this.b = fm6Var;
    }

    @Override // defpackage.gr9
    public void subscribeActual(zv9<? super R> zv9Var) {
        ow9[] ow9VarArr = new ow9[8];
        try {
            int i = 0;
            for (ow9<? extends T> ow9Var : this.a) {
                if (ow9Var == null) {
                    vr4.error(new NullPointerException("One of the sources is null"), zv9Var);
                    return;
                }
                if (i == ow9VarArr.length) {
                    ow9VarArr = (ow9[]) Arrays.copyOf(ow9VarArr, (i >> 2) + i);
                }
                int i2 = i + 1;
                ow9VarArr[i] = ow9Var;
                i = i2;
            }
            if (i == 0) {
                vr4.complete(zv9Var);
                return;
            }
            if (i == 1) {
                ow9VarArr[0].subscribe(new nv9.a(zv9Var, new a()));
                return;
            }
            yx9.b bVar = new yx9.b(zv9Var, i, this.b);
            zv9Var.onSubscribe(bVar);
            for (int i3 = 0; i3 < i && !bVar.isDisposed(); i3++) {
                ow9VarArr[i3].subscribe(bVar.c[i3]);
            }
        } catch (Throwable th) {
            ez4.throwIfFatal(th);
            vr4.error(th, zv9Var);
        }
    }
}
