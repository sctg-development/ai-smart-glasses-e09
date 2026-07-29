package androidx.compose.animation;

import defpackage.dl5;
import defpackage.dza;
import defpackage.k1b;
import defpackage.k22;
import defpackage.lkh;
import defpackage.ny;
import defpackage.om;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.xu7;
import defpackage.yu7;

/* JADX INFO: loaded from: classes.dex */
public final class e {
    public static final long a = yu7.IntSize(Integer.MIN_VALUE, Integer.MIN_VALUE);

    @dza
    public static final androidx.compose.ui.e animateContentSize(@dza androidx.compose.ui.e eVar, @dza dl5<xu7> dl5Var, @k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        return k22.clipToBounds(eVar).then(new SizeAnimationModifierElement(dl5Var, om.a.getTopStart(), wm6Var));
    }

    public static /* synthetic */ androidx.compose.ui.e animateContentSize$default(androidx.compose.ui.e eVar, dl5 dl5Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i & 2) != 0) {
            wm6Var = null;
        }
        return animateContentSize(eVar, dl5Var, wm6Var);
    }

    public static final long getInvalidSize() {
        return a;
    }

    /* JADX INFO: renamed from: isValid-ozmzZPI, reason: not valid java name */
    public static final boolean m216isValidozmzZPI(long j) {
        return !xu7.m5246equalsimpl0(j, a);
    }

    @dza
    public static final androidx.compose.ui.e animateContentSize(@dza androidx.compose.ui.e eVar, @dza dl5<xu7> dl5Var, @dza om omVar, @k1b wm6<? super xu7, ? super xu7, u1h> wm6Var) {
        return k22.clipToBounds(eVar).then(new SizeAnimationModifierElement(dl5Var, omVar, wm6Var));
    }

    public static /* synthetic */ androidx.compose.ui.e animateContentSize$default(androidx.compose.ui.e eVar, dl5 dl5Var, om omVar, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, xu7.m5240boximpl(lkh.getVisibilityThreshold(xu7.b)), 1, null);
        }
        if ((i & 2) != 0) {
            omVar = om.a.getTopStart();
        }
        if ((i & 4) != 0) {
            wm6Var = null;
        }
        return animateContentSize(eVar, dl5Var, omVar, wm6Var);
    }
}
