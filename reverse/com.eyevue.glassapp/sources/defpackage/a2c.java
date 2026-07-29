package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nPathEasing.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n+ 2 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 3 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 4 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n*L\n1#1,120:1\n66#2,8:121\n54#2,7:129\n33#2,7:136\n33#2,7:146\n48#3:143\n54#3:145\n22#4:144\n*S KotlinDebug\n*F\n+ 1 PathEasing.kt\nandroidx/compose/animation/core/PathEasing\n*L\n72#1:121,8\n77#1:129,7\n101#1:136,7\n113#1:146,7\n108#1:143\n108#1:145\n108#1:144\n*E\n"})
public final class a2c implements en4 {
    public static final int c = 0;

    @dza
    public final w1c a;
    public f08<c3c> b;

    public a2c(@dza w1c w1cVar) {
        this.a = w1cVar;
    }

    private final void initializeEasing() {
        float[] fArr = new float[5];
        f08<c3c> f08Var = new f08<>();
        j2c it = this.a.iterator(j2c.a.AsQuadratics, 2.0E-4f);
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            c3c next = it.next();
            if (!(next.getType() != c3c.a.Close)) {
                iqc.throwIllegalArgumentException("The path cannot contain a close() command.");
            }
            if (next.getType() != c3c.a.Move && next.getType() != c3c.a.Done) {
                long jComputeHorizontalBounds$default = zy0.computeHorizontalBounds$default(next, fArr, 0, 4, null);
                f08Var.addInterval(Float.intBitsToFloat((int) (jComputeHorizontalBounds$default >> 32)), Float.intBitsToFloat((int) (jComputeHorizontalBounds$default & 4294967295L)), next);
            }
        }
        if (!(f08Var.contains(0.0f) && f08Var.contains(1.0f))) {
            iqc.throwIllegalArgumentException("The easing path must start at 0.0f and end at 1.0f.");
        }
        this.b = f08Var;
    }

    @Override // defpackage.en4
    public float transform(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (this.b == null) {
            initializeEasing();
        }
        f08<c3c> f08Var = this.b;
        if (f08Var == null) {
            t08.throwUninitializedPropertyAccessException("intervals");
            f08Var = null;
        }
        Object data = f08.findFirstOverlap$default(f08Var, f, 0.0f, 2, null).getData();
        if (data == null) {
            iqc.throwIllegalStateExceptionForNullCheck("The easing path is invalid. Make sure it is continuous on the x axis.");
            throw new bg8();
        }
        c3c c3cVar = (c3c) data;
        float fFindFirstRoot = zy0.findFirstRoot(c3cVar, f);
        if (Float.isNaN(fFindFirstRoot)) {
            iqc.throwIllegalStateException("The easing path is invalid. Make sure it does not contain NaN/Infinity values.");
        }
        return zy0.evaluateY(c3cVar, fFindFirstRoot);
    }
}
