package androidx.compose.foundation.layout;

import defpackage.b65;
import defpackage.ddf;
import defpackage.dza;
import defpackage.gm6;
import defpackage.jm2;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.u1h;
import defpackage.wm6;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nFlowLayoutOverflow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayoutOverflow.kt\nandroidx/compose/foundation/layout/FlowLayoutOverflow\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,906:1\n1#2:907\n*E\n"})
@b65
@ddf(parameters = 1)
public abstract class o {
    public static final int f = 0;

    @dza
    public final a a;
    public final int b;
    public final int c;

    @k1b
    public final gm6<p, wm6<jm2, Integer, u1h>> d;

    @k1b
    public final gm6<p, wm6<jm2, Integer, u1h>> e;

    public enum a {
        Visible,
        Clip,
        ExpandIndicator,
        ExpandOrCollapseIndicator
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.ExpandIndicator.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.ExpandOrCollapseIndicator.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public /* synthetic */ o(a aVar, int i, int i2, gm6 gm6Var, gm6 gm6Var2, oo3 oo3Var) {
        this(aVar, i, i2, gm6Var, gm6Var2);
    }

    public final void addOverflowComposables$foundation_layout_release(@dza p pVar, @dza List<wm6<jm2, Integer, u1h>> list) {
        gm6<p, wm6<jm2, Integer, u1h>> gm6Var = this.d;
        wm6<jm2, Integer, u1h> wm6VarInvoke = gm6Var != null ? gm6Var.invoke(pVar) : null;
        gm6<p, wm6<jm2, Integer, u1h>> gm6Var2 = this.e;
        wm6<jm2, Integer, u1h> wm6VarInvoke2 = gm6Var2 != null ? gm6Var2.invoke(pVar) : null;
        int i = b.a[this.a.ordinal()];
        if (i == 1) {
            if (wm6VarInvoke != null) {
                list.add(wm6VarInvoke);
            }
        } else {
            if (i != 2) {
                return;
            }
            if (wm6VarInvoke != null) {
                list.add(wm6VarInvoke);
            }
            if (wm6VarInvoke2 != null) {
                list.add(wm6VarInvoke2);
            }
        }
    }

    @dza
    public final p createOverflowState$foundation_layout_release() {
        return new p(this.a, this.b, this.c);
    }

    @dza
    public final a getType$foundation_layout_release() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private o(a aVar, int i, int i2, gm6<? super p, ? extends wm6<? super jm2, ? super Integer, u1h>> gm6Var, gm6<? super p, ? extends wm6<? super jm2, ? super Integer, u1h>> gm6Var2) {
        this.a = aVar;
        this.b = i;
        this.c = i2;
        this.d = gm6Var;
        this.e = gm6Var2;
    }

    public /* synthetic */ o(a aVar, int i, int i2, gm6 gm6Var, gm6 gm6Var2, int i3, oo3 oo3Var) {
        this(aVar, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? null : gm6Var, (i3 & 16) != 0 ? null : gm6Var2, null);
    }
}
