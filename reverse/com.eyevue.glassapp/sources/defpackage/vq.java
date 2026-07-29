package defpackage;

import android.view.View;
import android.view.ViewStructure;

/* JADX INFO: loaded from: classes.dex */
@smd(23)
public final class vq {

    @dza
    public static final vq a = new vq();

    private vq() {
    }

    @la4
    @smd(23)
    public final void setClassName(@dza ViewStructure viewStructure, @dza View view) {
        viewStructure.setClassName(view.getAccessibilityClassName().toString());
    }
}
