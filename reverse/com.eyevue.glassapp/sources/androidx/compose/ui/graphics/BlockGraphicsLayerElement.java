package androidx.compose.ui.graphics;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.j41;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class BlockGraphicsLayerElement extends gha<j41> {

    @dza
    public final gm6<c, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public BlockGraphicsLayerElement(@dza gm6<? super c, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlockGraphicsLayerElement copy$default(BlockGraphicsLayerElement blockGraphicsLayerElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = blockGraphicsLayerElement.c;
        }
        return blockGraphicsLayerElement.copy(gm6Var);
    }

    @dza
    public final gm6<c, u1h> component1() {
        return this.c;
    }

    @dza
    public final BlockGraphicsLayerElement copy(@dza gm6<? super c, u1h> gm6Var) {
        return new BlockGraphicsLayerElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlockGraphicsLayerElement) && t08.areEqual(this.c, ((BlockGraphicsLayerElement) obj).c);
    }

    @dza
    public final gm6<c, u1h> getBlock() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("graphicsLayer");
        ms7Var.getProperties().set("block", this.c);
    }

    @dza
    public String toString() {
        return "BlockGraphicsLayerElement(block=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public j41 create() {
        return new j41(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza j41 j41Var) {
        j41Var.setLayerBlock(this.c);
        j41Var.invalidateLayerBlock();
    }
}
