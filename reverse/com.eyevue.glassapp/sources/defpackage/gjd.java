package defpackage;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
@smd(28)
public final class gjd {

    @dza
    public static final gjd a = new gjd();

    private gjd() {
    }

    @la4
    public final int getAmbientShadowColor(@dza RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    @la4
    public final int getSpotShadowColor(@dza RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    @la4
    public final void setAmbientShadowColor(@dza RenderNode renderNode, int i) {
        renderNode.setAmbientShadowColor(i);
    }

    @la4
    public final void setSpotShadowColor(@dza RenderNode renderNode, int i) {
        renderNode.setSpotShadowColor(i);
    }
}
