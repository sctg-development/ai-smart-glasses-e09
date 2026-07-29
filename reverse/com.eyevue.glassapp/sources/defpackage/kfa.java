package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMinLinesConstrainer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,140:1\n26#2:141\n*S KotlinDebug\n*F\n+ 1 MinLinesConstrainer.kt\nandroidx/compose/foundation/text/modifiers/MinLinesConstrainer\n*L\n122#1:141\n*E\n"})
public final class kfa {

    @dza
    public static final a h = new a(null);
    public static final int i = 8;

    @k1b
    public static kfa j;

    @dza
    public final ti8 a;

    @dza
    public final s6g b;

    @dza
    public final cz3 c;

    @dza
    public final lc6.b d;

    @dza
    public final s6g e;
    public float f;
    public float g;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final kfa from(@k1b kfa kfaVar, @dza ti8 ti8Var, @dza s6g s6gVar, @dza cz3 cz3Var, @dza lc6.b bVar) {
            if (kfaVar != null && ti8Var == kfaVar.getLayoutDirection() && t08.areEqual(s6gVar, kfaVar.getInputTextStyle()) && cz3Var.getDensity() == kfaVar.getDensity().getDensity() && bVar == kfaVar.getFontFamilyResolver()) {
                return kfaVar;
            }
            kfa kfaVar2 = kfa.j;
            if (kfaVar2 != null && ti8Var == kfaVar2.getLayoutDirection() && t08.areEqual(s6gVar, kfaVar2.getInputTextStyle()) && cz3Var.getDensity() == kfaVar2.getDensity().getDensity() && bVar == kfaVar2.getFontFamilyResolver()) {
                return kfaVar2;
            }
            kfa kfaVar3 = new kfa(ti8Var, t6g.resolveDefaults(s6gVar, ti8Var), cz3Var, bVar, null);
            a aVar = kfa.h;
            kfa.j = kfaVar3;
            return kfaVar3;
        }

        private a() {
        }
    }

    public /* synthetic */ kfa(ti8 ti8Var, s6g s6gVar, cz3 cz3Var, lc6.b bVar, oo3 oo3Var) {
        this(ti8Var, s6gVar, cz3Var, bVar);
    }

    /* JADX INFO: renamed from: coerceMinLines-Oh53vG4$foundation_release, reason: not valid java name */
    public final long m2886coerceMinLinesOh53vG4$foundation_release(long j2, int i2) {
        float height = this.g;
        float height2 = this.f;
        if (Float.isNaN(height) || Float.isNaN(height2)) {
            height = owb.m3813ParagraphUdtVg6A(lfa.b, this.e, nu2.Constraints$default(0, 0, 0, 0, 15, null), this.c, this.d, (64 & 32) != 0 ? t82.emptyList() : null, (64 & 64) != 0 ? t82.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 1, (64 & 256) != 0 ? false : false).getHeight();
            height2 = owb.m3813ParagraphUdtVg6A(lfa.c, this.e, nu2.Constraints$default(0, 0, 0, 0, 15, null), this.c, this.d, (64 & 32) != 0 ? t82.emptyList() : null, (64 & 64) != 0 ? t82.emptyList() : null, (64 & 128) != 0 ? Integer.MAX_VALUE : 2, (64 & 256) != 0 ? false : false).getHeight() - height;
            this.g = height;
            this.f = height2;
        }
        return nu2.Constraints(ku2.m2964getMinWidthimpl(j2), ku2.m2962getMaxWidthimpl(j2), i2 != 1 ? y6d.coerceAtMost(y6d.coerceAtLeast(Math.round(height + (height2 * (i2 - 1))), 0), ku2.m2961getMaxHeightimpl(j2)) : ku2.m2963getMinHeightimpl(j2), ku2.m2961getMaxHeightimpl(j2));
    }

    @dza
    public final cz3 getDensity() {
        return this.c;
    }

    @dza
    public final lc6.b getFontFamilyResolver() {
        return this.d;
    }

    @dza
    public final s6g getInputTextStyle() {
        return this.b;
    }

    @dza
    public final ti8 getLayoutDirection() {
        return this.a;
    }

    private kfa(ti8 ti8Var, s6g s6gVar, cz3 cz3Var, lc6.b bVar) {
        this.a = ti8Var;
        this.b = s6gVar;
        this.c = cz3Var;
        this.d = bVar;
        this.e = t6g.resolveDefaults(s6gVar, ti8Var);
        this.f = Float.NaN;
        this.g = Float.NaN;
    }
}
