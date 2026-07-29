package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@yp8
@edf
public interface lp8 {
    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ e animateItem$default(lp8 lp8Var, e eVar, dl5 dl5Var, dl5 dl5Var2, dl5 dl5Var3, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        if ((i & 2) != 0) {
            dl5Var2 = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        if ((i & 4) != 0) {
            dl5Var3 = ny.spring$default(0.0f, 400.0f, null, 5, null);
        }
        return lp8Var.animateItem(eVar, dl5Var, dl5Var2, dl5Var3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ e animateItemPlacement$default(lp8 lp8Var, e eVar, dl5 dl5Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItemPlacement");
        }
        if ((i & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        return lp8Var.animateItemPlacement(eVar, dl5Var);
    }

    @dza
    e animateItem(@dza e eVar, @k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3);

    @qz3(message = "Use Modifier.animateItem() instead", replaceWith = @bkd(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
    @dza
    @u55
    default e animateItemPlacement(@dza e eVar, @dza dl5<gu7> dl5Var) {
        return animateItem(eVar, null, dl5Var, null);
    }
}
