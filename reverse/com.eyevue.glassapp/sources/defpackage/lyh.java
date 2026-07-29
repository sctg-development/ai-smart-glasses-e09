package defpackage;

import android.view.ViewParent;
import androidx.compose.ui.platform.AndroidComposeView;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(26)
public final class lyh {

    @dza
    public static final lyh a = new lyh();
    public static final int b = 0;

    private lyh() {
    }

    @la4
    public final void onDescendantInvalidated(@dza AndroidComposeView androidComposeView) {
        ViewParent parent = androidComposeView.getParent();
        if (parent != null) {
            parent.onDescendantInvalidated(androidComposeView, androidComposeView);
        }
    }
}
