package androidx.compose.foundation;

import defpackage.ah8;
import defpackage.an6;
import defpackage.dm6;
import defpackage.do7;
import defpackage.dza;
import defpackage.eo7;
import defpackage.fo7;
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
import defpackage.uo3;
import defpackage.uzc;
import defpackage.vn2;
import defpackage.ww7;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,362:1\n135#2:363\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n189#1:363\n*E\n"})
public final class g {

    @dza
    public static final uzc<do7> a = vn2.staticCompositionLocalOf(a.a);

    @dza
    public static final String b = "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com";

    @dza
    public static final String c = "IndicationInstance has been deprecated along with the rememberUpdatedInstance that returns it. Indication implementations should instead use Modifier.Node APIs, and should be returned from IndicationNodeFactory#create. For a migration guide and background information, please visit developer.android.com";

    public static final class a extends ah8 implements dm6<do7> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final do7 invoke() {
            return uo3.a;
        }
    }

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n1#1,178:1\n190#2,4:179\n*E\n"})
    public static final class b extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ ww7 a;
        public final /* synthetic */ do7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ww7 ww7Var, do7 do7Var) {
            super(1);
            this.a = ww7Var;
            this.b = do7Var;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("indication");
            ms7Var.getProperties().set("interactionSource", this.a);
            ms7Var.getProperties().set("indication", this.b);
        }
    }

    @p9f({"SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,362:1\n1223#2,6:363\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt$indication$2\n*L\n185#1:363,6\n*E\n"})
    public static final class c extends ah8 implements an6<androidx.compose.ui.e, jm2, Integer, androidx.compose.ui.e> {
        public final /* synthetic */ do7 a;
        public final /* synthetic */ ww7 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(do7 do7Var, ww7 ww7Var) {
            super(3);
            this.a = do7Var;
            this.b = ww7Var;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ androidx.compose.ui.e invoke(androidx.compose.ui.e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final androidx.compose.ui.e invoke(@dza androidx.compose.ui.e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(-353972293);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-353972293, i, -1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:182)");
            }
            eo7 eo7VarRememberUpdatedInstance = this.a.rememberUpdatedInstance(this.b, jm2Var, 0);
            boolean zChanged = jm2Var.changed(eo7VarRememberUpdatedInstance);
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new fo7(eo7VarRememberUpdatedInstance);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            fo7 fo7Var = (fo7) objRememberedValue;
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return fo7Var;
        }
    }

    @dza
    public static final uzc<do7> getLocalIndication() {
        return a;
    }

    @dza
    public static final androidx.compose.ui.e indication(@dza androidx.compose.ui.e eVar, @dza ww7 ww7Var, @k1b do7 do7Var) {
        if (do7Var == null) {
            return eVar;
        }
        if (do7Var instanceof ho7) {
            return eVar.then(new IndicationModifierElement(ww7Var, (ho7) do7Var));
        }
        return androidx.compose.ui.c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new b(ww7Var, do7Var) : js7.getNoInspectorInfo(), new c(do7Var, ww7Var));
    }
}
