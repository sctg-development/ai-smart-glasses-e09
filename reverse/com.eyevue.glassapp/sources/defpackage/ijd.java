package defpackage;

import android.graphics.RenderNode;

/* JADX INFO: loaded from: classes.dex */
@smd(31)
public final class ijd {

    @dza
    public static final ijd a = new ijd();

    private ijd() {
    }

    @la4
    public final void setRenderEffect(@dza RenderNode renderNode, @k1b mhd mhdVar) {
        renderNode.setRenderEffect(mhdVar != null ? mhdVar.asAndroidRenderEffect() : null);
    }
}
