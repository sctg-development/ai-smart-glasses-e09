package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class akd<T> implements y13<T> {

    @dza
    public final gm6<x13, T> a;

    /* JADX WARN: Multi-variable type inference failed */
    public akd(@dza gm6<? super x13, ? extends T> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "produceNewData");
        this.a = gm6Var;
    }

    @Override // defpackage.y13
    @k1b
    public Object handleCorruption(@dza x13 x13Var, @dza uy2<? super T> uy2Var) throws IOException {
        return this.a.invoke(x13Var);
    }
}
