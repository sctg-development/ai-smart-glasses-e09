package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.R;
import androidx.compose.ui.platform.AbstractComposeView;
import androidx.compose.ui.platform.AndroidComposeView;
import androidx.compose.ui.platform.f;
import java.util.Collections;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class oyh {

    @dza
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    @be9
    @dza
    public static final yqd createSubcomposition(@dza qj8 qj8Var, @dza jn2 jn2Var) {
        return on2.ReusableComposition(new qzg(qj8Var), jn2Var);
    }

    @sk2(scheme = "[0[0]]")
    private static final in2 doSetContent(AndroidComposeView androidComposeView, jn2 jn2Var, wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        if (js7.isDebugInspectorInfoEnabled() && androidComposeView.getTag(R.id.inspection_slot_table_set) == null) {
            androidComposeView.setTag(R.id.inspection_slot_table_set, Collections.newSetFromMap(new WeakHashMap()));
        }
        in2 in2VarComposition = on2.Composition(new qzg(androidComposeView.getRoot()), jn2Var);
        Object tag = androidComposeView.getView().getTag(R.id.wrapped_composition_tag);
        f fVar = tag instanceof f ? (f) tag : null;
        if (fVar == null) {
            fVar = new f(androidComposeView, in2VarComposition);
            androidComposeView.getView().setTag(R.id.wrapped_composition_tag, fVar);
        }
        fVar.setContent(wm6Var);
        if (!t08.areEqual(androidComposeView.getCoroutineContext(), jn2Var.getEffectCoroutineContext())) {
            androidComposeView.setCoroutineContext(jn2Var.getEffectCoroutineContext());
        }
        return fVar;
    }

    @sk2(scheme = "[0[0]]")
    @dza
    public static final in2 setContent(@dza AbstractComposeView abstractComposeView, @dza jn2 jn2Var, @dza wm6<? super jm2, ? super Integer, u1h> wm6Var) {
        gv6.a.ensureStarted();
        AndroidComposeView androidComposeView = null;
        if (abstractComposeView.getChildCount() > 0) {
            View childAt = abstractComposeView.getChildAt(0);
            if (childAt instanceof AndroidComposeView) {
                androidComposeView = (AndroidComposeView) childAt;
            }
        } else {
            abstractComposeView.removeAllViews();
        }
        if (androidComposeView == null) {
            androidComposeView = new AndroidComposeView(abstractComposeView.getContext(), jn2Var.getEffectCoroutineContext());
            abstractComposeView.addView(androidComposeView.getView(), a);
        }
        return doSetContent(androidComposeView, jn2Var, wm6Var);
    }
}
