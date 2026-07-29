package defpackage;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class ihh {

    @dza
    public static final ihh a = new ihh();

    private ihh() {
    }

    @la4
    public final void setRenderEffect(@dza View view, @k1b mhd mhdVar) {
        view.setRenderEffect(mhdVar != null ? mhdVar.asAndroidRenderEffect() : null);
    }
}
