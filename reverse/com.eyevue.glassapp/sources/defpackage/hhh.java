package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class hhh {

    @dza
    public static final hhh a = new hhh();

    private hhh() {
    }

    @la4
    public final void setRenderEffect(@dza View view, @k1b mhd mhdVar) {
        view.setRenderEffect(mhdVar != null ? mhdVar.asAndroidRenderEffect() : null);
    }
}
