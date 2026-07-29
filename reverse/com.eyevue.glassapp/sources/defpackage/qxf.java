package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qxf implements n40<Float, sy> {

    @dza
    public final my<Float> a;

    public qxf(@dza my<Float> myVar) {
        this.a = myVar;
    }

    @Override // defpackage.n40
    public /* bridge */ /* synthetic */ Object approachAnimation(c9e c9eVar, Float f, Float f2, gm6<? super Float, u1h> gm6Var, uy2 uy2Var) {
        return approachAnimation(c9eVar, f.floatValue(), f2.floatValue(), gm6Var, (uy2<? super jy<Float, sy>>) uy2Var);
    }

    @k1b
    public Object approachAnimation(@dza c9e c9eVar, float f, float f2, @dza gm6<? super Float, u1h> gm6Var, @dza uy2<? super jy<Float, sy>> uy2Var) {
        Object objAnimateWithTarget = b6f.animateWithTarget(c9eVar, Math.abs(f) * Math.signum(f2), f, py.AnimationState$default(0.0f, f2, 0L, 0L, false, 28, null), this.a, gm6Var, uy2Var);
        return objAnimateWithTarget == w08.getCOROUTINE_SUSPENDED() ? objAnimateWithTarget : (jy) objAnimateWithTarget;
    }
}
