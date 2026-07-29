package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@xo8
@edf
public interface km8 {

    public static final class a {
        @dza
        @Deprecated
        public static e animateItem(@dza km8 km8Var, @dza e eVar, @k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
            return km8.super.animateItem(eVar, dl5Var, dl5Var2, dl5Var3);
        }

        @qz3(message = "Use Modifier.animateItem() instead", replaceWith = @bkd(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
        @dza
        @Deprecated
        @u55
        public static e animateItemPlacement(@dza km8 km8Var, @dza e eVar, @dza dl5<gu7> dl5Var) {
            return km8.super.animateItemPlacement(eVar, dl5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ e animateItem$default(km8 km8Var, e eVar, dl5 dl5Var, dl5 dl5Var2, dl5 dl5Var3, int i, Object obj) {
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
        return km8Var.animateItem(eVar, dl5Var, dl5Var2, dl5Var3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ e animateItemPlacement$default(km8 km8Var, e eVar, dl5 dl5Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItemPlacement");
        }
        if ((i & 1) != 0) {
            dl5Var = ny.spring$default(0.0f, 400.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 1, null);
        }
        return km8Var.animateItemPlacement(eVar, dl5Var);
    }

    static /* synthetic */ e fillParentMaxHeight$default(km8 km8Var, e eVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return km8Var.fillParentMaxHeight(eVar, f);
    }

    static /* synthetic */ e fillParentMaxSize$default(km8 km8Var, e eVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return km8Var.fillParentMaxSize(eVar, f);
    }

    static /* synthetic */ e fillParentMaxWidth$default(km8 km8Var, e eVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return km8Var.fillParentMaxWidth(eVar, f);
    }

    @dza
    default e animateItem(@dza e eVar, @k1b dl5<Float> dl5Var, @k1b dl5<gu7> dl5Var2, @k1b dl5<Float> dl5Var3) {
        return eVar;
    }

    @qz3(message = "Use Modifier.animateItem() instead", replaceWith = @bkd(expression = "Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null, placementSpec = animationSpec)", imports = {}))
    @dza
    @u55
    default e animateItemPlacement(@dza e eVar, @dza dl5<gu7> dl5Var) {
        return animateItem(eVar, null, dl5Var, null);
    }

    @dza
    e fillParentMaxHeight(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f);

    @dza
    e fillParentMaxSize(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f);

    @dza
    e fillParentMaxWidth(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f);
}
