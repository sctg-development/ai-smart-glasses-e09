package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.e;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.focus.c;

/* JADX INFO: loaded from: classes.dex */
public interface hb6 extends cb6 {

    public static final class a extends ah8 implements dm6<Boolean> {
        public static final a a = new a();

        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w$default, reason: not valid java name */
    static /* synthetic */ boolean m2156dispatchKeyEventYhN2O0w$default(hb6 hb6Var, KeyEvent keyEvent, dm6 dm6Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dispatchKeyEvent-YhN2O0w");
        }
        if ((i & 2) != 0) {
            dm6Var = a.a;
        }
        return hb6Var.mo478dispatchKeyEventYhN2O0w(keyEvent, dm6Var);
    }

    /* JADX INFO: renamed from: clearFocus-I7lrPNg */
    boolean mo476clearFocusI7lrPNg(boolean z, boolean z2, boolean z3, int i);

    /* JADX INFO: renamed from: dispatchInterceptedSoftKeyboardEvent-ZmokQxo */
    boolean mo477dispatchInterceptedSoftKeyboardEventZmokQxo(@dza KeyEvent keyEvent);

    /* JADX INFO: renamed from: dispatchKeyEvent-YhN2O0w */
    boolean mo478dispatchKeyEventYhN2O0w(@dza KeyEvent keyEvent, @dza dm6<Boolean> dm6Var);

    boolean dispatchRotaryEvent(@dza ysd ysdVar);

    @k1b
    /* JADX INFO: renamed from: focusSearch-ULY8qGw */
    Boolean mo479focusSearchULY8qGw(int i, @k1b ocd ocdVar, @dza gm6<? super FocusTargetNode, Boolean> gm6Var);

    @k1b
    ocd getFocusRect();

    @dza
    xb6 getFocusTransactionManager();

    @dza
    e getModifier();

    @dza
    qb6 getRootState();

    void releaseFocus();

    /* JADX INFO: renamed from: requestFocusForOwner-7o62pno */
    boolean mo481requestFocusForOwner7o62pno(@k1b c cVar, @k1b ocd ocdVar);

    void scheduleInvalidation(@dza FocusTargetNode focusTargetNode);

    void scheduleInvalidation(@dza ib6 ib6Var);

    void scheduleInvalidation(@dza va6 va6Var);

    /* JADX INFO: renamed from: takeFocus-aToIllA */
    boolean mo482takeFocusaToIllA(int i, @k1b ocd ocdVar);
}
