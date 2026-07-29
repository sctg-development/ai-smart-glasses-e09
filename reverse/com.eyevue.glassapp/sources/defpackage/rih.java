package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AbstractComposeView;

/* JADX INFO: loaded from: classes.dex */
public interface rih {

    public static final class a {
        @Deprecated
        @k1b
        public static AbstractComposeView getSubCompositionView(@dza rih rihVar) {
            return rih.super.getSubCompositionView();
        }

        @Deprecated
        @k1b
        public static View getViewRoot(@dza rih rihVar) {
            return rih.super.getViewRoot();
        }
    }

    @k1b
    default AbstractComposeView getSubCompositionView() {
        return null;
    }

    @k1b
    default View getViewRoot() {
        return null;
    }
}
