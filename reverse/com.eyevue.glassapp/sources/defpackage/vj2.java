package defpackage;

import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.ui.platform.ComposeView;
import androidx.savedstate.a;

/* JADX INFO: loaded from: classes.dex */
public final class vj2 {

    @dza
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    public static final void setContent(@dza ComponentActivity componentActivity, @k1b jn2 jn2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(R.id.content)).getChildAt(0);
        ComposeView composeView = childAt instanceof ComposeView ? (ComposeView) childAt : null;
        if (composeView != null) {
            composeView.setParentCompositionContext(jn2Var);
            composeView.setContent(wm6Var);
            return;
        }
        ComposeView composeView2 = new ComposeView(componentActivity, null, 0, 6, null);
        composeView2.setParentCompositionContext(jn2Var);
        composeView2.setContent(wm6Var);
        setOwners(componentActivity);
        componentActivity.setContentView(composeView2, a);
    }

    public static /* synthetic */ void setContent$default(ComponentActivity componentActivity, jn2 jn2Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            jn2Var = null;
        }
        setContent(componentActivity, jn2Var, wm6Var);
    }

    private static final void setOwners(ComponentActivity componentActivity) {
        View decorView = componentActivity.getWindow().getDecorView();
        if (gjh.get(decorView) == null) {
            gjh.set(decorView, componentActivity);
        }
        if (ijh.get(decorView) == null) {
            ijh.set(decorView, componentActivity);
        }
        if (a.get(decorView) == null) {
            a.set(decorView, componentActivity);
        }
    }
}
