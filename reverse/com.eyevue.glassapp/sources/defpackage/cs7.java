package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,490:1\n81#2:491\n107#2,2:492\n81#2:494\n107#2,2:495\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n*L\n343#1:491\n343#1:492,2\n344#1:494\n344#1:495,2\n*E\n"})
public final class cs7 implements hj8, uga, cha<ysh> {
    public static final int d = 0;

    @dza
    public final ysh a;

    @dza
    public final jqa b;

    @dza
    public final jqa c;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar, int i, int i2) {
            super(1);
            this.a = tVar;
            this.b = i;
            this.c = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.place$default(aVar, this.a, this.b, this.c, 0.0f, 4, null);
        }
    }

    public cs7(@dza ysh yshVar) {
        this.a = yshVar;
        this.b = o7f.mutableStateOf$default(yshVar, null, 2, null);
        this.c = o7f.mutableStateOf$default(yshVar, null, 2, null);
    }

    private final ysh getConsumedInsets() {
        return (ysh) this.c.getValue();
    }

    private final ysh getUnconsumedInsets() {
        return (ysh) this.b.getValue();
    }

    private final void setConsumedInsets(ysh yshVar) {
        this.c.setValue(yshVar);
    }

    private final void setUnconsumedInsets(ysh yshVar) {
        this.b.setValue(yshVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cs7) {
            return t08.areEqual(((cs7) obj).a, this.a);
        }
        return false;
    }

    @Override // defpackage.cha
    @dza
    public vzc<ysh> getKey() {
        return vvh.getModifierLocalConsumedWindowInsets();
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.hj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo214measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        int left = getUnconsumedInsets().getLeft(nVar, nVar.getLayoutDirection());
        int top = getUnconsumedInsets().getTop(nVar);
        int right = getUnconsumedInsets().getRight(nVar, nVar.getLayoutDirection()) + left;
        int bottom = getUnconsumedInsets().getBottom(nVar) + top;
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(nu2.m3485offsetNN6EwU(j, -right, -bottom));
        return n.layout$default(nVar, nu2.m3483constrainWidthK40F9xA(j, tVarMo1911measureBRTryo0.getWidth() + right), nu2.m3482constrainHeightK40F9xA(j, tVarMo1911measureBRTryo0.getHeight() + bottom), null, new a(tVarMo1911measureBRTryo0, left, top), 4, null);
    }

    @Override // defpackage.uga
    public void onModifierLocalsUpdated(@dza eha ehaVar) {
        ysh yshVar = (ysh) ehaVar.getCurrent(vvh.getModifierLocalConsumedWindowInsets());
        setUnconsumedInsets(jvh.exclude(this.a, yshVar));
        setConsumedInsets(jvh.union(yshVar, this.a));
    }

    @Override // defpackage.cha
    @dza
    public ysh getValue() {
        return getConsumedInsets();
    }
}
