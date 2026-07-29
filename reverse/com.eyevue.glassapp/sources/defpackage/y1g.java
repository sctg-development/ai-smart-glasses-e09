package defpackage;

/* JADX INFO: loaded from: classes.dex */
@fb8(name = "TextDrawStyleKt")
public final class y1g {
    @dza
    public static final x3g lerp(@dza x3g x3gVar, @dza x3g x3gVar2, float f) {
        boolean z = x3gVar instanceof tc1;
        if (z || (x3gVar2 instanceof tc1)) {
            return (z && (x3gVar2 instanceof tc1)) ? x3g.a.from((qc1) faf.lerpDiscrete(((tc1) x3gVar).getBrush(), ((tc1) x3gVar2).getBrush(), f), cq9.lerp(x3gVar.getAlpha(), x3gVar2.getAlpha(), f)) : (x3g) faf.lerpDiscrete(x3gVar, x3gVar2, f);
        }
        return x3g.a.m5169from8_81llA(p92.m3836lerpjxsXWHM(x3gVar.mo4488getColor0d7_KjU(), x3gVar2.mo4488getColor0d7_KjU(), f));
    }

    /* JADX INFO: renamed from: modulate-DxMtmZc, reason: not valid java name */
    public static final long m5355modulateDxMtmZc(long j, float f) {
        return (Float.isNaN(f) || f >= 1.0f) ? j : e92.m1583copywmQWz5c$default(j, e92.m1586getAlphaimpl(j) * f, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float takeOrElse(float f, dm6<Float> dm6Var) {
        return Float.isNaN(f) ? dm6Var.invoke().floatValue() : f;
    }
}
