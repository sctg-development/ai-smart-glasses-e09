package defpackage;

import android.view.RenderNode;

/* JADX INFO: loaded from: classes.dex */
@smd(28)
public final class hjd {

    @dza
    public static final hjd a = new hjd();

    private hjd() {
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
