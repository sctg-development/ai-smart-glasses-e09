package defpackage;

import androidx.compose.ui.e;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nCanvas.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Canvas.kt\nandroidx/compose/foundation/CanvasKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,65:1\n1223#2,6:66\n*S KotlinDebug\n*F\n+ 1 Canvas.kt\nandroidx/compose/foundation/CanvasKt\n*L\n64#1:66,6\n*E\n"})
public final class xp1 {

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ e a;
        public final /* synthetic */ gm6<wh4, u1h> b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(e eVar, gm6<? super wh4, u1h> gm6Var, int i) {
            super(2);
            this.a = eVar;
            this.b = gm6Var;
            this.c = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            xp1.Canvas(this.a, this.b, jm2Var, oad.updateChangedFlags(this.c | 1));
        }
    }

    public static final class b extends ah8 implements gm6<dfe, u1h> {
        public final /* synthetic */ String a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(1);
            this.a = str;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(dfe dfeVar) {
            invoke2(dfeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza dfe dfeVar) {
            afe.setContentDescription(dfeVar, this.a);
        }
    }

    public static final class c extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ e a;
        public final /* synthetic */ String b;
        public final /* synthetic */ gm6<wh4, u1h> c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(e eVar, String str, gm6<? super wh4, u1h> gm6Var, int i) {
            super(2);
            this.a = eVar;
            this.b = str;
            this.c = gm6Var;
            this.d = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            xp1.Canvas(this.a, this.b, this.c, jm2Var, oad.updateChangedFlags(this.d | 1));
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Canvas(@dza e eVar, @dza gm6<? super wh4, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-932836462);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-932836462, i2, -1, "androidx.compose.foundation.Canvas (Canvas.kt:42)");
            }
            aaf.Spacer(androidx.compose.ui.draw.a.drawBehind(eVar, gm6Var), jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(eVar, gm6Var, i));
        }
    }

    @ll2(applier = "androidx.compose.ui.UiComposable")
    @rk2
    public static final void Canvas(@dza e eVar, @dza String str, @dza gm6<? super wh4, u1h> gm6Var, @k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(-1162737955);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changed(eVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= jm2VarStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= jm2VarStartRestartGroup.changedInstance(gm6Var) ? 256 : 128;
        }
        if ((i2 & BuiltinOperator.BUCKETIZE) == 146 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(-1162737955, i2, -1, "androidx.compose.foundation.Canvas (Canvas.kt:63)");
            }
            e eVarDrawBehind = androidx.compose.ui.draw.a.drawBehind(eVar, gm6Var);
            boolean z = (i2 & 112) == 32;
            Object objRememberedValue = jm2VarStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = new b(str);
                jm2VarStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            aaf.Spacer(pee.semantics$default(eVarDrawBehind, false, (gm6) objRememberedValue, 1, null), jm2VarStartRestartGroup, 0);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new c(eVar, str, gm6Var, i));
        }
    }
}
