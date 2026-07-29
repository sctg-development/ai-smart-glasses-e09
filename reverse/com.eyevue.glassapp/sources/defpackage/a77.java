package defpackage;

import androidx.compose.foundation.layout.c0;
import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n*L\n1#1,135:1\n135#2:136\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n53#1:136\n*E\n"})
public final class a77 {
    public static final int a = 1;

    @p9f({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt\n*L\n1#1,178:1\n54#2,5:179\n*E\n"})
    public static final class a extends ah8 implements gm6<ms7, u1h> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ s6g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, s6g s6gVar) {
            super(1);
            this.a = i;
            this.b = i2;
            this.c = s6gVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(ms7 ms7Var) {
            invoke2(ms7Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza ms7 ms7Var) {
            ms7Var.setName("heightInLines");
            ms7Var.getProperties().set("minLines", Integer.valueOf(this.a));
            ms7Var.getProperties().set("maxLines", Integer.valueOf(this.b));
            ms7Var.getProperties().set("textStyle", this.c);
        }
    }

    @p9f({"SMAP\nHeightInLinesModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,135:1\n77#2:136\n77#2:137\n77#2:138\n1223#3,6:139\n1223#3,6:145\n1223#3,6:151\n1223#3,6:157\n81#4:163\n*S KotlinDebug\n*F\n+ 1 HeightInLinesModifier.kt\nandroidx/compose/foundation/text/HeightInLinesModifierKt$heightInLines$2\n*L\n63#1:136\n64#1:137\n65#1:138\n69#1:139,6\n72#1:145,6\n81#1:151,6\n97#1:157,6\n72#1:163\n*E\n"})
    public static final class b extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;
        public final /* synthetic */ s6g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i, int i2, s6g s6gVar) {
            super(3);
            this.a = i;
            this.b = i2;
            this.c = s6gVar;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(408240218);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(408240218, i, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:59)");
            }
            a77.validateMinMaxLines(this.a, this.b);
            if (this.a == 1 && this.b == Integer.MAX_VALUE) {
                e.a aVar = e.m0;
                if (qm2.isTraceInProgress()) {
                    qm2.traceEventEnd();
                }
                jm2Var.endReplaceGroup();
                return aVar;
            }
            cz3 cz3Var = (cz3) jm2Var.consume(yn2.getLocalDensity());
            lc6.b bVar = (lc6.b) jm2Var.consume(yn2.getLocalFontFamilyResolver());
            ti8 ti8Var = (ti8) jm2Var.consume(yn2.getLocalLayoutDirection());
            boolean zChanged = jm2Var.changed(this.c) | jm2Var.changed(ti8Var);
            s6g s6gVar = this.c;
            Object objRememberedValue = jm2Var.rememberedValue();
            if (zChanged || objRememberedValue == jm2.a.getEmpty()) {
                objRememberedValue = t6g.resolveDefaults(s6gVar, ti8Var);
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            s6g s6gVar2 = (s6g) objRememberedValue;
            boolean zChanged2 = jm2Var.changed(bVar) | jm2Var.changed(s6gVar2);
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (zChanged2 || objRememberedValue2 == jm2.a.getEmpty()) {
                lc6 fontFamily = s6gVar2.getFontFamily();
                rd6 fontWeight = s6gVar2.getFontWeight();
                if (fontWeight == null) {
                    fontWeight = rd6.b.getNormal();
                }
                nd6 nd6VarM4293getFontStyle4Lr2A7w = s6gVar2.m4293getFontStyle4Lr2A7w();
                int iM3393unboximpl = nd6VarM4293getFontStyle4Lr2A7w != null ? nd6VarM4293getFontStyle4Lr2A7w.m3393unboximpl() : nd6.b.m3397getNormal_LCdwA();
                od6 od6VarM4294getFontSynthesisZQGJjVo = s6gVar2.m4294getFontSynthesisZQGJjVo();
                objRememberedValue2 = bVar.mo3055resolveDPcqOEQ(fontFamily, fontWeight, iM3393unboximpl, od6VarM4294getFontSynthesisZQGJjVo != null ? od6VarM4294getFontSynthesisZQGJjVo.m3578unboximpl() : od6.b.m3579getAllGVVA2EU());
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            bff bffVar = (bff) objRememberedValue2;
            boolean zChanged3 = jm2Var.changed(bffVar.getValue()) | jm2Var.changed(cz3Var) | jm2Var.changed(bVar) | jm2Var.changed(this.c) | jm2Var.changed(ti8Var);
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (zChanged3 || objRememberedValue3 == jm2.a.getEmpty()) {
                objRememberedValue3 = Integer.valueOf(xu7.m5247getHeightimpl(o2g.computeSizeForDefaultText(s6gVar2, cz3Var, bVar, o2g.getEmptyTextReplacement(), 1)));
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            int iIntValue = ((Number) objRememberedValue3).intValue();
            boolean zChanged4 = jm2Var.changed(ti8Var) | jm2Var.changed(cz3Var) | jm2Var.changed(bVar) | jm2Var.changed(this.c) | jm2Var.changed(bffVar.getValue());
            Object objRememberedValue4 = jm2Var.rememberedValue();
            if (zChanged4 || objRememberedValue4 == jm2.a.getEmpty()) {
                objRememberedValue4 = Integer.valueOf(xu7.m5247getHeightimpl(o2g.computeSizeForDefaultText(s6gVar2, cz3Var, bVar, o2g.getEmptyTextReplacement() + '\n' + o2g.getEmptyTextReplacement(), 2)));
                jm2Var.updateRememberedValue(objRememberedValue4);
            }
            int iIntValue2 = ((Number) objRememberedValue4).intValue() - iIntValue;
            int i2 = this.a;
            Integer numValueOf = i2 == 1 ? null : Integer.valueOf(((i2 - 1) * iIntValue2) + iIntValue);
            int i3 = this.b;
            Integer numValueOf2 = i3 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i3 - 1))) : null;
            e eVarM370heightInVpY3zN4 = c0.m370heightInVpY3zN4(e.m0, numValueOf != null ? cz3Var.mo645toDpu2uoSUM(numValueOf.intValue()) : yf4.b.m5446getUnspecifiedD9Ej5fM(), numValueOf2 != null ? cz3Var.mo645toDpu2uoSUM(numValueOf2.intValue()) : yf4.b.m5446getUnspecifiedD9Ej5fM());
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarM370heightInVpY3zN4;
        }
    }

    @dza
    public static final e heightInLines(@dza e eVar, @dza s6g s6gVar, int i, int i2) {
        return c.composed(eVar, js7.isDebugInspectorInfoEnabled() ? new a(i, i2, s6gVar) : js7.getNoInspectorInfo(), new b(i, i2, s6gVar));
    }

    public static /* synthetic */ e heightInLines$default(e eVar, s6g s6gVar, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 1;
        }
        if ((i3 & 4) != 0) {
            i2 = Integer.MAX_VALUE;
        }
        return heightInLines(eVar, s6gVar, i, i2);
    }

    public static final void validateMinMaxLines(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            throw new IllegalArgumentException(("both minLines " + i + " and maxLines " + i2 + " must be greater than zero").toString());
        }
        if (i <= i2) {
            return;
        }
        throw new IllegalArgumentException(("minLines " + i + " must be less than or equal to maxLines " + i2).toString());
    }
}
