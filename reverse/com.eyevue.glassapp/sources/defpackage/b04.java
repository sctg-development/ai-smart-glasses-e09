package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nWindowInsetsSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/DerivedWidthModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,214:1\n81#2:215\n107#2,2:216\n*S KotlinDebug\n*F\n+ 1 WindowInsetsSize.kt\nandroidx/compose/foundation/layout/DerivedWidthModifier\n*L\n135#1:215\n135#1:216,2\n*E\n"})
@edf
public final class b04 extends ns7 implements hj8, uga {

    @dza
    public final ysh d;

    @dza
    public final an6<ysh, ti8, cz3, Integer> e;

    @dza
    public final jqa f;

    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
        }
    }

    public static final class b extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.placeRelative$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b04(@dza ysh yshVar, @dza gm6<? super ms7, u1h> gm6Var, @dza an6<? super ysh, ? super ti8, ? super cz3, Integer> an6Var) {
        super(gm6Var);
        this.d = yshVar;
        this.e = an6Var;
        this.f = o7f.mutableStateOf$default(yshVar, null, 2, null);
    }

    private final ysh getUnconsumedInsets() {
        return (ysh) this.f.getValue();
    }

    private final void setUnconsumedInsets(ysh yshVar) {
        this.f.setValue(yshVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b04)) {
            return false;
        }
        b04 b04Var = (b04) obj;
        return t08.areEqual(this.d, b04Var.d) && this.e == b04Var.e;
    }

    public int hashCode() {
        return (this.d.hashCode() * 31) + this.e.hashCode();
    }

    @Override // defpackage.hj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo214measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        int iIntValue = this.e.invoke(getUnconsumedInsets(), nVar.getLayoutDirection(), nVar).intValue();
        if (iIntValue == 0) {
            return n.layout$default(nVar, 0, 0, null, a.a, 4, null);
        }
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(ku2.m2953copyZbe2FdA$default(j, iIntValue, iIntValue, 0, 0, 12, null));
        return n.layout$default(nVar, iIntValue, tVarMo1911measureBRTryo0.getHeight(), null, new b(tVarMo1911measureBRTryo0), 4, null);
    }

    @Override // defpackage.uga
    public void onModifierLocalsUpdated(@dza eha ehaVar) {
        setUnconsumedInsets(jvh.exclude(this.d, (ysh) ehaVar.getCurrent(vvh.getModifierLocalConsumedWindowInsets())));
    }
}
