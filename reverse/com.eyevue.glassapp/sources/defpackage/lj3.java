package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class lj3 implements n40<Float, sy> {

    @dza
    public final ij3<Float> a;

    public lj3(@dza ij3<Float> ij3Var) {
        this.a = ij3Var;
    }

    @Override // defpackage.n40
    public /* bridge */ /* synthetic */ Object approachAnimation(c9e c9eVar, Float f, Float f2, gm6<? super Float, u1h> gm6Var, uy2 uy2Var) {
        return approachAnimation(c9eVar, f.floatValue(), f2.floatValue(), gm6Var, (uy2<? super jy<Float, sy>>) uy2Var);
    }

    @k1b
    public Object approachAnimation(@dza c9e c9eVar, float f, float f2, @dza gm6<? super Float, u1h> gm6Var, @dza uy2<? super jy<Float, sy>> uy2Var) {
        Object objAnimateDecay = b6f.animateDecay(c9eVar, f, py.AnimationState$default(0.0f, f2, 0L, 0L, false, 28, null), this.a, gm6Var, uy2Var);
        return objAnimateDecay == w08.getCOROUTINE_SUSPENDED() ? objAnimateDecay : (jy) objAnimateDecay;
    }
}
