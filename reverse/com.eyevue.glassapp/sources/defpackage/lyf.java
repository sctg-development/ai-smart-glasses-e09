package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface lyf extends cs5 {
    static /* synthetic */ Object performFling$suspendImpl(lyf lyfVar, c9e c9eVar, float f, uy2<? super Float> uy2Var) {
        return lyfVar.performFling(c9eVar, f, myf.a, uy2Var);
    }

    @k1b
    Object performFling(@dza c9e c9eVar, float f, @dza gm6<? super Float, u1h> gm6Var, @dza uy2<? super Float> uy2Var);

    @Override // defpackage.cs5
    @k1b
    default Object performFling(@dza c9e c9eVar, float f, @dza uy2<? super Float> uy2Var) {
        return performFling$suspendImpl(this, c9eVar, f, uy2Var);
    }
}
