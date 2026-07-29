package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nSelectionHandles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/HandlePositionProvider\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,169:1\n310#2:170\n*S KotlinDebug\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/HandlePositionProvider\n*L\n128#1:170\n*E\n"})
public final class u17 implements enc {
    public static final int d = 0;

    @dza
    public final om a;

    @dza
    public final sib b;
    public long c = kib.b.m2915getZeroF1C5BW0();

    public u17(@dza om omVar, @dza sib sibVar) {
        this.a = omVar;
        this.b = sibVar;
    }

    @Override // defpackage.enc
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo1716calculatePositionllwVHH4(@dza ru7 ru7Var, long j, @dza ti8 ti8Var, long j2) {
        long jMo1740provideF1C5BW0 = this.b.mo1740provideF1C5BW0();
        if (!oib.m3586isSpecifiedk4lQ0M(jMo1740provideF1C5BW0)) {
            jMo1740provideF1C5BW0 = this.c;
        }
        this.c = jMo1740provideF1C5BW0;
        return gu7.m2083plusqkQi6aY(gu7.m2083plusqkQi6aY(ru7Var.m4208getTopLeftnOccac(), hu7.m2238roundk4lQ0M(jMo1740provideF1C5BW0)), this.a.mo2526alignKFBX0sM(j2, xu7.b.m5253getZeroYbymL2g(), ti8Var));
    }
}
