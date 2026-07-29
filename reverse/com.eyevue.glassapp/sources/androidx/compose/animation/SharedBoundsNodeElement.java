package androidx.compose.animation;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class SharedBoundsNodeElement extends gha<k> {
    public static final int d = 0;

    @dza
    public final l c;

    public SharedBoundsNodeElement(@dza l lVar) {
        this.c = lVar;
    }

    public static /* synthetic */ SharedBoundsNodeElement copy$default(SharedBoundsNodeElement sharedBoundsNodeElement, l lVar, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = sharedBoundsNodeElement.c;
        }
        return sharedBoundsNodeElement.copy(lVar);
    }

    @dza
    public final l component1() {
        return this.c;
    }

    @dza
    public final SharedBoundsNodeElement copy(@dza l lVar) {
        return new SharedBoundsNodeElement(lVar);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SharedBoundsNodeElement) && t08.areEqual(this.c, ((SharedBoundsNodeElement) obj).c);
    }

    @dza
    public final l getSharedElementState() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("sharedBounds");
        ms7Var.getProperties().set("sharedElementState", this.c);
    }

    @dza
    public String toString() {
        return "SharedBoundsNodeElement(sharedElementState=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public k create() {
        return new k(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza k kVar) {
        kVar.setState$animation_release(this.c);
    }
}
