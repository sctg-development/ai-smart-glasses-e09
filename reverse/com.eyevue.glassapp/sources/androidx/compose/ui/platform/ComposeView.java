package androidx.compose.ui.platform;

import android.content.Context;
import android.util.AttributeSet;
import defpackage.ah8;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gb8;
import defpackage.i8e;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.o7f;
import defpackage.oad;
import defpackage.oo3;
import defpackage.qm2;
import defpackage.rk2;
import defpackage.sk2;
import defpackage.u1h;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ComposeView extends AbstractComposeView {
    public static final int M = 8;

    @dza
    public final jqa<wm6<jm2, Integer, u1h>> H;
    public boolean L;

    public static final class a extends ah8 implements wm6<jm2, Integer, u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i) {
            super(2);
            this.b = i;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ u1h invoke(jm2 jm2Var, Integer num) {
            invoke(jm2Var, num.intValue());
            return u1h.a;
        }

        public final void invoke(@k1b jm2 jm2Var, int i) {
            ComposeView.this.Content(jm2Var, oad.updateChangedFlags(this.b | 1));
        }
    }

    @gb8
    public ComposeView(@dza Context context) {
        this(context, null, 0, 6, null);
    }

    public static /* synthetic */ void getShouldCreateCompositionOnAttachedToWindow$annotations() {
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    @rk2
    public void Content(@k1b jm2 jm2Var, int i) {
        int i2;
        jm2 jm2VarStartRestartGroup = jm2Var.startRestartGroup(420213850);
        if ((i & 6) == 0) {
            i2 = (jm2VarStartRestartGroup.changedInstance(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && jm2VarStartRestartGroup.getSkipping()) {
            jm2VarStartRestartGroup.skipToGroupEnd();
        } else {
            if (qm2.isTraceInProgress()) {
                qm2.traceEventStart(420213850, i2, -1, "androidx.compose.ui.platform.ComposeView.Content (ComposeView.android.kt:439)");
            }
            wm6<jm2, Integer, u1h> value = this.H.getValue();
            if (value == null) {
                jm2VarStartRestartGroup.startReplaceGroup(358373017);
            } else {
                jm2VarStartRestartGroup.startReplaceGroup(150107752);
                value.invoke(jm2VarStartRestartGroup, 0);
            }
            jm2VarStartRestartGroup.endReplaceGroup();
            if (qm2.isTraceInProgress()) {
                qm2.traceEventEnd();
            }
        }
        i8e i8eVarEndRestartGroup = jm2VarStartRestartGroup.endRestartGroup();
        if (i8eVarEndRestartGroup != null) {
            i8eVarEndRestartGroup.updateScope(new a(i));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @dza
    public CharSequence getAccessibilityClassName() {
        return ComposeView.class.getName();
    }

    @Override // androidx.compose.ui.platform.AbstractComposeView
    public boolean getShouldCreateCompositionOnAttachedToWindow() {
        return this.L;
    }

    @sk2(scheme = "[0[0]]")
    public final void setContent(@dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        this.L = true;
        this.H.setValue(wm6Var);
        if (isAttachedToWindow()) {
            createComposition();
        }
    }

    @gb8
    public ComposeView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    public /* synthetic */ ComposeView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    @gb8
    public ComposeView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.H = o7f.mutableStateOf$default(null, null, 2, null);
    }
}
