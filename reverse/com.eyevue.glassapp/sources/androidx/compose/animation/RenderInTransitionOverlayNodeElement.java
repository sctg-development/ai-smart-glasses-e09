package androidx.compose.animation;

import defpackage.cz3;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.thd;
import defpackage.ti8;
import defpackage.w1c;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class RenderInTransitionOverlayNodeElement extends gha<thd> {
    public static final int m = 0;

    @dza
    public n c;

    @dza
    public dm6<Boolean> d;
    public final float e;

    @dza
    public final wm6<ti8, cz3, w1c> f;

    /* JADX WARN: Multi-variable type inference failed */
    public RenderInTransitionOverlayNodeElement(@dza n nVar, @dza dm6<Boolean> dm6Var, float f, @dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var) {
        this.c = nVar;
        this.d = dm6Var;
        this.e = f;
        this.f = wm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RenderInTransitionOverlayNodeElement copy$default(RenderInTransitionOverlayNodeElement renderInTransitionOverlayNodeElement, n nVar, dm6 dm6Var, float f, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            nVar = renderInTransitionOverlayNodeElement.c;
        }
        if ((i & 2) != 0) {
            dm6Var = renderInTransitionOverlayNodeElement.d;
        }
        if ((i & 4) != 0) {
            f = renderInTransitionOverlayNodeElement.e;
        }
        if ((i & 8) != 0) {
            wm6Var = renderInTransitionOverlayNodeElement.f;
        }
        return renderInTransitionOverlayNodeElement.copy(nVar, dm6Var, f, wm6Var);
    }

    @dza
    public final n component1() {
        return this.c;
    }

    @dza
    public final dm6<Boolean> component2() {
        return this.d;
    }

    public final float component3() {
        return this.e;
    }

    @dza
    public final wm6<ti8, cz3, w1c> component4() {
        return this.f;
    }

    @dza
    public final RenderInTransitionOverlayNodeElement copy(@dza n nVar, @dza dm6<Boolean> dm6Var, float f, @dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var) {
        return new RenderInTransitionOverlayNodeElement(nVar, dm6Var, f, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof RenderInTransitionOverlayNodeElement)) {
            return false;
        }
        RenderInTransitionOverlayNodeElement renderInTransitionOverlayNodeElement = (RenderInTransitionOverlayNodeElement) obj;
        return t08.areEqual(this.c, renderInTransitionOverlayNodeElement.c) && this.d == renderInTransitionOverlayNodeElement.d && this.e == renderInTransitionOverlayNodeElement.e && this.f == renderInTransitionOverlayNodeElement.f;
    }

    @dza
    public final wm6<ti8, cz3, w1c> getClipInOverlay() {
        return this.f;
    }

    @dza
    public final dm6<Boolean> getRenderInOverlay() {
        return this.d;
    }

    @dza
    public final n getSharedTransitionScope() {
        return this.c;
    }

    public final float getZIndexInOverlay() {
        return this.e;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + Float.hashCode(this.e)) * 31) + this.f.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("renderInSharedTransitionOverlay");
        ms7Var.getProperties().set("sharedTransitionScope", this.c);
        ms7Var.getProperties().set("renderInOverlay", this.d);
        ms7Var.getProperties().set("zIndexInOverlay", Float.valueOf(this.e));
        ms7Var.getProperties().set("clipInOverlayDuringTransition", this.f);
    }

    public final void setRenderInOverlay(@dza dm6<Boolean> dm6Var) {
        this.d = dm6Var;
    }

    public final void setSharedTransitionScope(@dza n nVar) {
        this.c = nVar;
    }

    @dza
    public String toString() {
        return "RenderInTransitionOverlayNodeElement(sharedTransitionScope=" + this.c + ", renderInOverlay=" + this.d + ", zIndexInOverlay=" + this.e + ", clipInOverlay=" + this.f + ')';
    }

    @Override // defpackage.gha
    @dza
    public thd create() {
        return new thd(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.gha
    public void update(@dza thd thdVar) {
        thdVar.setSharedScope(this.c);
        thdVar.setRenderInOverlay(this.d);
        thdVar.setZIndexInOverlay(this.e);
        thdVar.setClipInOverlay(this.f);
    }
}
