package defpackage;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class zs {
    @dza
    public static final ex6 GraphicsContext(@dza ViewGroup viewGroup) {
        return new xs(viewGroup);
    }

    public static final boolean isLayerManagerInitialized(@dza ex6 ex6Var) {
        t08.checkNotNull(ex6Var, "null cannot be cast to non-null type androidx.compose.ui.graphics.AndroidGraphicsContext");
        return ((xs) ex6Var).isLayerManagerInitialized();
    }

    public static final boolean isLayerPersistenceEnabled() {
        return false;
    }
}
