package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.c;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
public final class x2g {

    public static final class a extends ah8 implements gm6<v3g, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v3g v3gVar) {
            invoke2(v3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v3g v3gVar) {
        }
    }

    @p9f({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,263:1\n1223#2,6:264\n1223#2,6:270\n1223#2,6:276\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInputKt$textFieldKeyInput$2\n*L\n246#1:264,6\n247#1:270,6\n261#1:276,6\n*E\n"})
    public static final class b extends ah8 implements an6<e, jm2, Integer, e> {
        public final /* synthetic */ gm6<v3g, u1h> C;
        public final /* synthetic */ int F;
        public final /* synthetic */ dr8 a;
        public final /* synthetic */ k3g b;
        public final /* synthetic */ v3g c;
        public final /* synthetic */ boolean d;
        public final /* synthetic */ boolean e;
        public final /* synthetic */ pib f;
        public final /* synthetic */ b1h m;

        public /* synthetic */ class a extends eo6 implements gm6<sd8, Boolean> {
            public a(Object obj) {
                super(1, obj, w2g.class, "process", "process-ZmokQxo(Landroid/view/KeyEvent;)Z", 0);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ Boolean invoke(sd8 sd8Var) {
                return m5163invokeZmokQxo(sd8Var.m4330unboximpl());
            }

            @dza
            /* JADX INFO: renamed from: invoke-ZmokQxo, reason: not valid java name */
            public final Boolean m5163invokeZmokQxo(@dza KeyEvent keyEvent) {
                return Boolean.valueOf(((w2g) this.receiver).m4999processZmokQxo(keyEvent));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(dr8 dr8Var, k3g k3gVar, v3g v3gVar, boolean z, boolean z2, pib pibVar, b1h b1hVar, gm6<? super v3g, u1h> gm6Var, int i) {
            super(3);
            this.a = dr8Var;
            this.b = k3gVar;
            this.c = v3gVar;
            this.d = z;
            this.e = z2;
            this.f = pibVar;
            this.m = b1hVar;
            this.C = gm6Var;
            this.F = i;
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ e invoke(e eVar, jm2 jm2Var, Integer num) {
            return invoke(eVar, jm2Var, num.intValue());
        }

        @dza
        @rk2
        public final e invoke(@dza e eVar, @k1b jm2 jm2Var, int i) {
            jm2Var.startReplaceGroup(851809892);
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(851809892, i, -1, "androidx.compose.foundation.text.textFieldKeyInput.<anonymous> (TextFieldKeyInput.kt:245)");
            }
            Object objRememberedValue = jm2Var.rememberedValue();
            jm2.a aVar = jm2.a;
            if (objRememberedValue == aVar.getEmpty()) {
                objRememberedValue = new d6g();
                jm2Var.updateRememberedValue(objRememberedValue);
            }
            d6g d6gVar = (d6g) objRememberedValue;
            Object objRememberedValue2 = jm2Var.rememberedValue();
            if (objRememberedValue2 == aVar.getEmpty()) {
                objRememberedValue2 = new hi3();
                jm2Var.updateRememberedValue(objRememberedValue2);
            }
            w2g w2gVar = new w2g(this.a, this.b, this.c, this.d, this.e, d6gVar, this.f, this.m, (hi3) objRememberedValue2, null, this.C, this.F, 512, null);
            e.a aVar2 = e.m0;
            boolean zChangedInstance = jm2Var.changedInstance(w2gVar);
            Object objRememberedValue3 = jm2Var.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == aVar.getEmpty()) {
                objRememberedValue3 = new a(w2gVar);
                jm2Var.updateRememberedValue(objRememberedValue3);
            }
            e eVarOnKeyEvent = androidx.compose.ui.input.key.a.onKeyEvent(aVar2, (gm6) ((bc8) objRememberedValue3));
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
            jm2Var.endReplaceGroup();
            return eVarOnKeyEvent;
        }
    }

    @dza
    /* JADX INFO: renamed from: textFieldKeyInput-2WJ9YEU, reason: not valid java name */
    public static final e m5161textFieldKeyInput2WJ9YEU(@dza e eVar, @dza dr8 dr8Var, @dza k3g k3gVar, @dza v3g v3gVar, @dza gm6<? super v3g, u1h> gm6Var, boolean z, boolean z2, @dza pib pibVar, @dza b1h b1hVar, int i) {
        return c.composed$default(eVar, null, new b(dr8Var, k3gVar, v3gVar, z, z2, pibVar, b1hVar, gm6Var, i), 1, null);
    }
}
