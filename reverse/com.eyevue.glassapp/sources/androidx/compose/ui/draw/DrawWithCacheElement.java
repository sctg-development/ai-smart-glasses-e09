package androidx.compose.ui.draw;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.mk1;
import defpackage.ms7;
import defpackage.nk1;
import defpackage.t08;
import defpackage.vh4;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithCacheElement extends gha<mk1> {

    @dza
    public final gm6<nk1, vh4> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DrawWithCacheElement(@dza gm6<? super nk1, vh4> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrawWithCacheElement copy$default(DrawWithCacheElement drawWithCacheElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = drawWithCacheElement.c;
        }
        return drawWithCacheElement.copy(gm6Var);
    }

    @dza
    public final gm6<nk1, vh4> component1() {
        return this.c;
    }

    @dza
    public final DrawWithCacheElement copy(@dza gm6<? super nk1, vh4> gm6Var) {
        return new DrawWithCacheElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithCacheElement) && t08.areEqual(this.c, ((DrawWithCacheElement) obj).c);
    }

    @dza
    public final gm6<nk1, vh4> getOnBuildDrawCache() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("drawWithCache");
        ms7Var.getProperties().set("onBuildDrawCache", this.c);
    }

    @dza
    public String toString() {
        return "DrawWithCacheElement(onBuildDrawCache=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public mk1 create() {
        return new mk1(new nk1(), this.c);
    }

    @Override // defpackage.gha
    public void update(@dza mk1 mk1Var) {
        mk1Var.setBlock(this.c);
    }
}
