package defpackage;

import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class zid {

    @dza
    public static final zid a = new zid();

    private zid() {
    }

    @la4
    public final void setRenderEffect(@dza RenderNode renderNode, @k1b mhd mhdVar) {
        renderNode.setRenderEffect(mhdVar != null ? mhdVar.asAndroidRenderEffect() : null);
    }
}
