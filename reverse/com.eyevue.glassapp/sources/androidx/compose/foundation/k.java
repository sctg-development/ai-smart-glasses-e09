package androidx.compose.foundation;

import defpackage.ah8;
import defpackage.an6;
import defpackage.cs5;
import defpackage.dm6;
import defpackage.dza;
import defpackage.egd;
import defpackage.gm6;
import defpackage.jm2;
import defpackage.js7;
import defpackage.k1b;
import defpackage.k9e;
import defpackage.ms7;
import defpackage.o3e;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.u1h;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,487:1\n1223#2,6:488\n135#3:494\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n*L\n71#1:488,6\n297#1:494\n*E\n"})
public final class k {

    public static final class a extends ah8 implements dm6<l> {
        public final /* synthetic */ int a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(0);
            this.a = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final l invoke() {
            return new l(this.a);
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Scroll.kt\nandroidx/compose/foundation/ScrollKt\n*L\n1#1,178:1\n298#2,7:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ l a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ cs5 c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l lVar, boolean z, cs5 cs5Var, boolean z2, boolean z3) {
            super(1);
            this.a = lVar;
            this.b = z;
            this.c = cs5Var;
            this.d = z2;
            this.e = z3;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("scroll");
            ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.a);
            ms7Var.getProperties().set("reverseScrolling", Boolean.valueOf(this.b));
            ms7Var.getProperties().set("flingBehavior", this.c);
            ms7Var.getProperties().set("isScrollable", Boolean.valueOf(this.d));
            ms7Var.getProperties().set("isVertical", Boolean.valueOf(this.e));
        }
    }

    public static final class c extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ l a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ cs5 c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(l lVar, boolean z, cs5 cs5Var, boolean z2, boolean z3) {
            super(3);
            this.a = lVar;
            this.b = z;
            this.c = cs5Var;
            this.d = z2;
            this.e = z3;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(1478351300);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(1478351300, i, -1, "androidx.compose.foundation.scroll.<anonymous> (Scroll.kt:276)");
            }
            androidx.compose.ui.e eVarThen = androidx.compose.ui.e.m0.then(new ScrollSemanticsElement(this.a, this.b, this.c, this.d, this.e));
            l lVar = this.a;
            androidx.compose.ui.e eVarThen2 = k9e.scrollingContainer(eVarThen, lVar, this.e ? xqb.Vertical : xqb.Horizontal, this.d, this.b, this.c, lVar.getInternalInteractionSource$foundation_release(), null, jm2Var, 0, 64).then(new ScrollingLayoutElement(this.a, this.b, this.e));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen2;
        }
    }

    @dza
    public static final androidx.compose.ui.e horizontalScroll(@dza androidx.compose.ui.e eVar, @dza l lVar, boolean z, @k1b cs5 cs5Var, boolean z2) {
        return scroll(eVar, lVar, z2, cs5Var, z, false);
    }

    public static /* synthetic */ androidx.compose.ui.e horizontalScroll$default(androidx.compose.ui.e eVar, l lVar, boolean z, cs5 cs5Var, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            cs5Var = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return horizontalScroll(eVar, lVar, z, cs5Var, z2);
    }

    @dza
    @rk2
    public static final l rememberScrollState(int i, @k1b jm2 jm2Var, int i2, int i3) {
        boolean z = true;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-1464256199, i2, -1, "androidx.compose.foundation.rememberScrollState (Scroll.kt:69)");
        }
        Object[] objArr = new Object[0];
        o3e<l, ?> saver = l.i.getSaver();
        if ((((i2 & 14) ^ 6) <= 4 || !jm2Var.changed(i)) && (i2 & 6) != 4) {
            z = false;
        }
        Object objRememberedValue = jm2Var.rememberedValue();
        if (z || objRememberedValue == jm2.a.getEmpty()) {
            objRememberedValue = new a(i);
            jm2Var.updateRememberedValue(objRememberedValue);
        }
        l lVar = (l) egd.rememberSaveable(objArr, (o3e) saver, (String) null, (dm6) objRememberedValue, jm2Var, 0, 4);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return lVar;
    }

    private static final androidx.compose.ui.e scroll(androidx.compose.ui.e eVar, l lVar, boolean z, cs5 cs5Var, boolean z2, boolean z3) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new b(lVar, z, cs5Var, z2, z3) : js7.getNoInspectorInfo(), new c(lVar, z, cs5Var, z2, z3));
    }

    @dza
    public static final androidx.compose.ui.e verticalScroll(@dza androidx.compose.ui.e eVar, @dza l lVar, boolean z, @k1b cs5 cs5Var, boolean z2) {
        return scroll(eVar, lVar, z2, cs5Var, z, true);
    }

    public static /* synthetic */ androidx.compose.ui.e verticalScroll$default(androidx.compose.ui.e eVar, l lVar, boolean z, cs5 cs5Var, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            cs5Var = null;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return verticalScroll(eVar, lVar, z, cs5Var, z2);
    }
}
