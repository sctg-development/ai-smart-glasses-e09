package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nFontScaling.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,68:1\n54#2,7:69\n*S KotlinDebug\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n*L\n59#1:69,7\n*E\n"})
public interface ld6 {

    public static final class a {
        @edf
        public static /* synthetic */ void getFontScale$annotations() {
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m3058toDpGaN1DYA(@dza ld6 ld6Var, long j) {
            return ld6.super.mo643toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m3059toSp0xMU5do(@dza ld6 ld6Var, float f) {
            return ld6.super.mo650toSp0xMU5do(f);
        }
    }

    float getFontScale();

    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA */
    default float mo643toDpGaN1DYA(long j) {
        if (!f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA())) {
            pp7.throwIllegalStateException("Only Sp can convert to Px");
        }
        jd6 jd6Var = jd6.a;
        if (!jd6Var.isNonLinearFontScalingActive(getFontScale())) {
            return yf4.m5426constructorimpl(d7g.m1256getValueimpl(j) * getFontScale());
        }
        id6 id6VarForScale = jd6Var.forScale(getFontScale());
        float fM1256getValueimpl = d7g.m1256getValueimpl(j);
        return yf4.m5426constructorimpl(id6VarForScale == null ? fM1256getValueimpl * getFontScale() : id6VarForScale.convertSpToDp(fM1256getValueimpl));
    }

    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do */
    default long mo650toSp0xMU5do(float f) {
        jd6 jd6Var = jd6.a;
        if (!jd6Var.isNonLinearFontScalingActive(getFontScale())) {
            return e7g.getSp(f / getFontScale());
        }
        id6 id6VarForScale = jd6Var.forScale(getFontScale());
        return e7g.getSp(id6VarForScale != null ? id6VarForScale.convertDpToSp(f) : f / getFontScale());
    }
}
