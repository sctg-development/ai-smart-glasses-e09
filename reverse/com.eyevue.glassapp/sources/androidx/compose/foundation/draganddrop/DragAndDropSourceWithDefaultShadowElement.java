package androidx.compose.foundation.draganddrop;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.pg4;
import defpackage.t08;
import defpackage.u1h;
import defpackage.u55;
import defpackage.uy2;
import defpackage.wm6;
import defpackage.zg4;

/* JADX INFO: loaded from: classes.dex */
@u55
final class DragAndDropSourceWithDefaultShadowElement extends gha<zg4> {

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropSourceWithDefaultShadowElement(@dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.c = wm6Var;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DragAndDropSourceWithDefaultShadowElement) {
            return t08.areEqual(this.c, ((DragAndDropSourceWithDefaultShadowElement) obj).c);
        }
        return false;
    }

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> getDragAndDropSourceHandler() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("dragSourceWithDefaultPainter");
        ms7Var.getProperties().set("dragAndDropSourceHandler", this.c);
    }

    @Override // defpackage.gha
    @dza
    public zg4 create() {
        return new zg4(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza zg4 zg4Var) {
        zg4Var.setDragAndDropSourceHandler(this.c);
    }
}
