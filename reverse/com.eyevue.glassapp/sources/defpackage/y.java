package defpackage;

import defpackage.y;

/* JADX INFO: loaded from: classes6.dex */
@aw1
@e9g
public abstract class y<S extends y<S>> extends i5<S> {
    public static final /* synthetic */ boolean c = false;

    public y(as1 as1Var, bm1 bm1Var) {
        super(as1Var, bm1Var);
    }

    public static <T extends i5<T>> T newStub(i5.a<T> aVar, as1 as1Var) {
        return (T) newStub(aVar, as1Var, bm1.k);
    }

    public static <T extends i5<T>> T newStub(i5.a<T> aVar, as1 as1Var, bm1 bm1Var) {
        return (T) aVar.newStub(as1Var, bm1Var.withOption(o02.c, o02.g.ASYNC));
    }
}
