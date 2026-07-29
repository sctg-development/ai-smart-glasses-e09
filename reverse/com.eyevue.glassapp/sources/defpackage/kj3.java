package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kj3 {
    public static final <T, V extends wy> T calculateTargetValue(@dza ij3<T> ij3Var, @dza wtg<T, V> wtgVar, T t, T t2) {
        return (T) wtgVar.getConvertFromVector().invoke(ij3Var.vectorize(wtgVar).getTargetValue(wtgVar.getConvertToVector().invoke(t), wtgVar.getConvertToVector().invoke(t2)));
    }

    @dza
    public static final <T> ij3<T> exponentialDecay(@it5(from = 0.0d, fromInclusive = false) float f, @it5(from = 0.0d, fromInclusive = false) float f2) {
        return generateDecayAnimationSpec(new qs5(f, f2));
    }

    public static /* synthetic */ ij3 exponentialDecay$default(float f, float f2, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            f2 = 0.1f;
        }
        return exponentialDecay(f, f2);
    }

    @dza
    public static final <T> ij3<T> generateDecayAnimationSpec(@dza os5 os5Var) {
        return new jj3(os5Var);
    }

    public static final float calculateTargetValue(@dza ij3<Float> ij3Var, float f, float f2) {
        return ((sy) ij3Var.vectorize(ibh.getVectorConverter(ns5.a)).getTargetValue(xy.AnimationVector(f), xy.AnimationVector(f2))).getValue();
    }
}
