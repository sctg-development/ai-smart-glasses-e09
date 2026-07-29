package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFontScaling.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.kt\nandroidx/compose/ui/unit/FontScalingLinear\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,84:1\n1#2:85\n*E\n"})
@fpd({fpd.a.LIBRARY_GROUP})
@bk7
public interface md6 {

    public static final class a {
        @edf
        public static /* synthetic */ void getFontScale$annotations() {
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
        public static float m3269toDpGaN1DYA(@dza md6 md6Var, long j) {
            return md6.super.m3267toDpGaN1DYA(j);
        }

        @edf
        @Deprecated
        /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
        public static long m3270toSp0xMU5do(@dza md6 md6Var, float f) {
            return md6.super.m3268toSp0xMU5do(f);
        }
    }

    float getFontScale();

    @edf
    /* JADX INFO: renamed from: toDp-GaN1DYA, reason: not valid java name */
    default float m3267toDpGaN1DYA(long j) {
        if (f7g.m1773equalsimpl0(d7g.m1255getTypeUIouoOA(j), f7g.b.m1778getSpUIouoOA())) {
            return yf4.m5426constructorimpl(d7g.m1256getValueimpl(j) * getFontScale());
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @edf
    /* JADX INFO: renamed from: toSp-0xMU5do, reason: not valid java name */
    default long m3268toSp0xMU5do(float f) {
        return e7g.getSp(f / getFontScale());
    }
}
