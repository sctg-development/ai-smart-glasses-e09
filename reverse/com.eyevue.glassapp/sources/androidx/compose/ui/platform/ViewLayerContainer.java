package androidx.compose.ui.platform;

import android.content.Context;
import android.graphics.Canvas;
import defpackage.ddf;
import defpackage.dza;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ViewLayerContainer extends DrawChildContainer {
    public static final int c = 0;

    public ViewLayerContainer(@dza Context context) {
        super(context);
    }

    @Override // androidx.compose.ui.platform.DrawChildContainer, android.view.ViewGroup, android.view.View
    public void dispatchDraw(@dza Canvas canvas) {
    }

    public final void dispatchGetDisplayList() {
    }
}
