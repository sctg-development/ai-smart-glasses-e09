package androidx.compose.foundation.selection;

import androidx.compose.foundation.g;
import androidx.compose.ui.e;
import defpackage.ah8;
import defpackage.an6;
import defpackage.asd;
import defpackage.dm6;
import defpackage.do7;
import defpackage.dza;
import defpackage.gm6;
import defpackage.ho7;
import defpackage.jm2;
import defpackage.js7;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.p9f;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.u1h;
import defpackage.voa;
import defpackage.xw7;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,263:1\n135#2:264\n363#3,13:265\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n69#1:264\n142#1:265,13\n*E\n"})
public final class a {

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.a$a, reason: collision with other inner class name */
    @p9f({"SMAP\nSelectable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt$selectable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,263:1\n77#2:264\n1223#3,6:265\n*S KotlinDebug\n*F\n+ 1 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt$selectable$2\n*L\n77#1:264\n84#1:265,6\n*E\n"})
    public static final class C0092a extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6<u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0092a(boolean z, boolean z2, asd asdVar, dm6<u1h> dm6Var) {
            super(3);
            this.a = z;
            this.b = z2;
            this.c = asdVar;
            this.d = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            voa voaVar;
            jm2Var.startReplaceGroup(-2124609672);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-2124609672, i, -1, "androidx.compose.foundation.selection.selectable.<anonymous> (Selectable.kt:76)");
            }
            do7 do7Var = (do7) jm2Var.consume(g.getLocalIndication());
            if (do7Var instanceof ho7) {
                jm2Var.startReplaceGroup(-1412264498);
                jm2Var.endReplaceGroup();
                voaVar = null;
            } else {
                jm2Var.startReplaceGroup(-1412156525);
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                voaVar = (voa) objRememberedValue;
                jm2Var.endReplaceGroup();
            }
            e eVarM446selectableO2vRcR0 = a.m446selectableO2vRcR0(e.m0, this.a, voaVar, do7Var, this.b, this.c, this.d);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM446selectableO2vRcR0;
        }
    }

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,1301:1\n1223#2,6:1302\n146#3,7:1308\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class b extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ asd d;
        public final /* synthetic */ dm6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(do7 do7Var, boolean z, boolean z2, asd asdVar, dm6 dm6Var) {
            super(3);
            this.a = do7Var;
            this.b = z;
            this.c = z2;
            this.d = asdVar;
            this.e = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-1525724089);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1525724089, i, -1, "androidx.compose.foundation.clickableWithIndicationIfNeeded.<anonymous> (Clickable.kt:375)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            if (objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = xw7.MutableInteractionSource();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            voa voaVar = (voa) objRememberedValue;
            e eVarThen = g.indication(e.m0, voaVar, this.a).then(new SelectableElement(this.b, voaVar, null, this.c, this.d, this.e, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Selectable.kt\nandroidx/compose/foundation/selection/SelectableKt\n*L\n1#1,178:1\n70#2,6:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, boolean z2, asd asdVar, dm6 dm6Var) {
            super(1);
            this.a = z;
            this.b = z2;
            this.c = asdVar;
            this.d = dm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("selectable");
            ms7Var.getProperties().set("selected", Boolean.valueOf(this.a));
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.b));
            ms7Var.getProperties().set("role", this.c);
            ms7Var.getProperties().set("onClick", this.d);
        }
    }

    @dza
    /* JADX INFO: renamed from: selectable-O2vRcR0, reason: not valid java name */
    public static final e m446selectableO2vRcR0(@dza e eVar, boolean z, @k1b voa voaVar, @k1b do7 do7Var, boolean z2, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = new SelectableElement(z, voaVar, (ho7) do7Var, z2, asdVar, dm6Var, null);
        } else if (do7Var == null) {
            eVarThen = new SelectableElement(z, voaVar, null, z2, asdVar, dm6Var, null);
        } else {
            eVarThen = voaVar != null ? g.indication(e.m0, voaVar, do7Var).then(new SelectableElement(z, voaVar, null, z2, asdVar, dm6Var, null)) : androidx.compose.ui.c.composed$default(e.m0, null, new b(do7Var, z, z2, asdVar, dm6Var), 1, null);
        }
        return eVar.then(eVarThen);
    }

    /* JADX INFO: renamed from: selectable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ e m447selectableO2vRcR0$default(e eVar, boolean z, voa voaVar, do7 do7Var, boolean z2, asd asdVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i & 16) != 0) {
            asdVar = null;
        }
        return m446selectableO2vRcR0(eVar, z, voaVar, do7Var, z3, asdVar, dm6Var);
    }

    @dza
    /* JADX INFO: renamed from: selectable-XHw0xAI, reason: not valid java name */
    public static final e m448selectableXHw0xAI(@dza e eVar, boolean z, boolean z2, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new c(z, z2, asdVar, dm6Var) : js7.getNoInspectorInfo(), new C0092a(z, z2, asdVar, dm6Var));
    }

    /* JADX INFO: renamed from: selectable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ e m449selectableXHw0xAI$default(e eVar, boolean z, boolean z2, asd asdVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            asdVar = null;
        }
        return m448selectableXHw0xAI(eVar, z, z2, asdVar, dm6Var);
    }
}
