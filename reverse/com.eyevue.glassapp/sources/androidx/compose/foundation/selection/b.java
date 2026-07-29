package androidx.compose.foundation.selection;

import androidx.compose.foundation.g;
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
import defpackage.ydg;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Clickable.kt\nandroidx/compose/foundation/ClickableKt\n*L\n1#1,493:1\n135#2:494\n135#2:508\n363#3,13:495\n363#3,13:509\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n67#1:494\n299#1:508\n136#1:495,13\n371#1:509,13\n*E\n"})
public final class b {

    @p9f({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$toggleable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,493:1\n77#2:494\n1223#3,6:495\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$toggleable$2\n*L\n75#1:494\n82#1:495,6\n*E\n"})
    public static final class a extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ gm6<Boolean, u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z, boolean z2, asd asdVar, gm6<? super Boolean, u1h> gm6Var) {
            super(3);
            this.a = z;
            this.b = z2;
            this.c = asdVar;
            this.d = gm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            voa voaVar;
            jm2Var.startReplaceGroup(290332169);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(290332169, i, -1, "androidx.compose.foundation.selection.toggleable.<anonymous> (Toggleable.kt:74)");
            }
            do7 do7Var = (do7) jm2Var.consume(g.getLocalIndication());
            if (do7Var instanceof ho7) {
                jm2Var.startReplaceGroup(-2130154122);
                jm2Var.endReplaceGroup();
                voaVar = null;
            } else {
                jm2Var.startReplaceGroup(-2130046149);
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                voaVar = (voa) objRememberedValue;
                jm2Var.endReplaceGroup();
            }
            androidx.compose.ui.e eVarM450toggleableO2vRcR0 = b.m450toggleableO2vRcR0(androidx.compose.ui.e.m0, this.a, voaVar, do7Var, this.b, this.c, this.d);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM450toggleableO2vRcR0;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.selection.b$b, reason: collision with other inner class name */
    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1301:1\n1223#2,6:1302\n140#3,7:1308\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class C0093b extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ asd d;
        public final /* synthetic */ gm6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0093b(do7 do7Var, boolean z, boolean z2, asd asdVar, gm6 gm6Var) {
            super(3);
            this.a = do7Var;
            this.b = z;
            this.c = z2;
            this.d = asdVar;
            this.e = gm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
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
            androidx.compose.ui.e eVarThen = g.indication(androidx.compose.ui.e.m0, voaVar, this.a).then(new ToggleableElement(this.b, voaVar, null, this.c, this.d, this.e, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,178:1\n68#2,6:179\n*E\n"})
    public static final class c extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ gm6 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, boolean z2, asd asdVar, gm6 gm6Var) {
            super(1);
            this.a = z;
            this.b = z2;
            this.c = asdVar;
            this.d = gm6Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("toggleable");
            ms7Var.getProperties().set("value", Boolean.valueOf(this.a));
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.b));
            ms7Var.getProperties().set("role", this.c);
            ms7Var.getProperties().set("onValueChange", this.d);
        }
    }

    @p9f({"SMAP\nToggleable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$triStateToggleable$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,493:1\n77#2:494\n1223#3,6:495\n*S KotlinDebug\n*F\n+ 1 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt$triStateToggleable$2\n*L\n307#1:494\n314#1:495,6\n*E\n"})
    public static final class d extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ ydg a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6<u1h> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ydg ydgVar, boolean z, asd asdVar, dm6<u1h> dm6Var) {
            super(3);
            this.a = ydgVar;
            this.b = z;
            this.c = asdVar;
            this.d = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            voa voaVar;
            jm2Var.startReplaceGroup(-1808118329);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1808118329, i, -1, "androidx.compose.foundation.selection.triStateToggleable.<anonymous> (Toggleable.kt:306)");
            }
            do7 do7Var = (do7) jm2Var.consume(g.getLocalIndication());
            if (do7Var instanceof ho7) {
                jm2Var.startReplaceGroup(-1060535216);
                jm2Var.endReplaceGroup();
                voaVar = null;
            } else {
                jm2Var.startReplaceGroup(-1060427243);
                Object objRememberedValue = jm2Var.rememberedValue();
                if (objRememberedValue == jm2.a.getEmpty()) {
                    objRememberedValue = xw7.MutableInteractionSource();
                    jm2Var.updateRememberedValue(objRememberedValue);
                }
                voaVar = (voa) objRememberedValue;
                jm2Var.endReplaceGroup();
            }
            androidx.compose.ui.e eVarM454triStateToggleableO2vRcR0 = b.m454triStateToggleableO2vRcR0(androidx.compose.ui.e.m0, this.a, voaVar, do7Var, this.b, this.c, this.d);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM454triStateToggleableO2vRcR0;
        }
    }

    @p9f({"SMAP\nClickable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,1301:1\n1223#2,6:1302\n375#3,7:1308\n*S KotlinDebug\n*F\n+ 1 Clickable.kt\nandroidx/compose/foundation/ClickableKt$clickableWithIndicationIfNeeded$1\n*L\n376#1:1302,6\n*E\n"})
    public static final class e extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ ydg b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ asd d;
        public final /* synthetic */ dm6 e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(do7 do7Var, ydg ydgVar, boolean z, asd asdVar, dm6 dm6Var) {
            super(3);
            this.a = do7Var;
            this.b = ydgVar;
            this.c = z;
            this.d = asdVar;
            this.e = dm6Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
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
            androidx.compose.ui.e eVarThen = g.indication(androidx.compose.ui.e.m0, voaVar, this.a).then(new TriStateToggleableElement(this.b, voaVar, null, this.c, this.d, this.e, null));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarThen;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Toggleable.kt\nandroidx/compose/foundation/selection/ToggleableKt\n*L\n1#1,178:1\n300#2,6:179\n*E\n"})
    public static final class f extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ydg a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ asd c;
        public final /* synthetic */ dm6 d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ydg ydgVar, boolean z, asd asdVar, dm6 dm6Var) {
            super(1);
            this.a = ydgVar;
            this.b = z;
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
            ms7Var.setName("triStateToggleable");
            ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.a);
            ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.b));
            ms7Var.getProperties().set("role", this.c);
            ms7Var.getProperties().set("onClick", this.d);
        }
    }

    @dza
    /* JADX INFO: renamed from: toggleable-O2vRcR0, reason: not valid java name */
    public static final androidx.compose.ui.e m450toggleableO2vRcR0(@dza androidx.compose.ui.e eVar, boolean z, @k1b voa voaVar, @k1b do7 do7Var, boolean z2, @k1b asd asdVar, @dza gm6<? super Boolean, u1h> gm6Var) {
        androidx.compose.ui.e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = new ToggleableElement(z, voaVar, (ho7) do7Var, z2, asdVar, gm6Var, null);
        } else if (do7Var == null) {
            eVarThen = new ToggleableElement(z, voaVar, null, z2, asdVar, gm6Var, null);
        } else {
            eVarThen = voaVar != null ? g.indication(androidx.compose.ui.e.m0, voaVar, do7Var).then(new ToggleableElement(z, voaVar, null, z2, asdVar, gm6Var, null)) : androidx.compose.ui.c.composed$default(androidx.compose.ui.e.m0, null, new C0093b(do7Var, z, z2, asdVar, gm6Var), 1, null);
        }
        return eVar.then(eVarThen);
    }

    /* JADX INFO: renamed from: toggleable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m451toggleableO2vRcR0$default(androidx.compose.ui.e eVar, boolean z, voa voaVar, do7 do7Var, boolean z2, asd asdVar, gm6 gm6Var, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i & 16) != 0) {
            asdVar = null;
        }
        return m450toggleableO2vRcR0(eVar, z, voaVar, do7Var, z3, asdVar, gm6Var);
    }

    @dza
    /* JADX INFO: renamed from: toggleable-XHw0xAI, reason: not valid java name */
    public static final androidx.compose.ui.e m452toggleableXHw0xAI(@dza androidx.compose.ui.e eVar, boolean z, boolean z2, @k1b asd asdVar, @dza gm6<? super Boolean, u1h> gm6Var) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new c(z, z2, asdVar, gm6Var) : js7.getNoInspectorInfo(), new a(z, z2, asdVar, gm6Var));
    }

    /* JADX INFO: renamed from: toggleable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m453toggleableXHw0xAI$default(androidx.compose.ui.e eVar, boolean z, boolean z2, asd asdVar, gm6 gm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        if ((i & 4) != 0) {
            asdVar = null;
        }
        return m452toggleableXHw0xAI(eVar, z, z2, asdVar, gm6Var);
    }

    @dza
    /* JADX INFO: renamed from: triStateToggleable-O2vRcR0, reason: not valid java name */
    public static final androidx.compose.ui.e m454triStateToggleableO2vRcR0(@dza androidx.compose.ui.e eVar, @dza ydg ydgVar, @k1b voa voaVar, @k1b do7 do7Var, boolean z, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        androidx.compose.ui.e eVarThen;
        if (do7Var instanceof ho7) {
            eVarThen = new TriStateToggleableElement(ydgVar, voaVar, (ho7) do7Var, z, asdVar, dm6Var, null);
        } else if (do7Var == null) {
            eVarThen = new TriStateToggleableElement(ydgVar, voaVar, null, z, asdVar, dm6Var, null);
        } else {
            eVarThen = voaVar != null ? g.indication(androidx.compose.ui.e.m0, voaVar, do7Var).then(new TriStateToggleableElement(ydgVar, voaVar, null, z, asdVar, dm6Var, null)) : androidx.compose.ui.c.composed$default(androidx.compose.ui.e.m0, null, new e(do7Var, ydgVar, z, asdVar, dm6Var), 1, null);
        }
        return eVar.then(eVarThen);
    }

    /* JADX INFO: renamed from: triStateToggleable-O2vRcR0$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m455triStateToggleableO2vRcR0$default(androidx.compose.ui.e eVar, ydg ydgVar, voa voaVar, do7 do7Var, boolean z, asd asdVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 8) != 0) {
            z = true;
        }
        boolean z2 = z;
        if ((i & 16) != 0) {
            asdVar = null;
        }
        return m454triStateToggleableO2vRcR0(eVar, ydgVar, voaVar, do7Var, z2, asdVar, dm6Var);
    }

    @dza
    /* JADX INFO: renamed from: triStateToggleable-XHw0xAI, reason: not valid java name */
    public static final androidx.compose.ui.e m456triStateToggleableXHw0xAI(@dza androidx.compose.ui.e eVar, @dza ydg ydgVar, boolean z, @k1b asd asdVar, @dza dm6<u1h> dm6Var) {
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new f(ydgVar, z, asdVar, dm6Var) : js7.getNoInspectorInfo(), new d(ydgVar, z, asdVar, dm6Var));
    }

    /* JADX INFO: renamed from: triStateToggleable-XHw0xAI$default, reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.e m457triStateToggleableXHw0xAI$default(androidx.compose.ui.e eVar, ydg ydgVar, boolean z, asd asdVar, dm6 dm6Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        if ((i & 4) != 0) {
            asdVar = null;
        }
        return m456triStateToggleableXHw0xAI(eVar, ydgVar, z, asdVar, dm6Var);
    }
}
