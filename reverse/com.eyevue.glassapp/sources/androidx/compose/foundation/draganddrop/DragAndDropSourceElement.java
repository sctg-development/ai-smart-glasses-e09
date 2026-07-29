package androidx.compose.foundation.draganddrop;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.og4;
import defpackage.pg4;
import defpackage.t08;
import defpackage.u1h;
import defpackage.u55;
import defpackage.uy2;
import defpackage.wh4;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@u55
final class DragAndDropSourceElement extends gha<og4> {

    @dza
    public final gm6<wh4, u1h> c;

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> d;

    /* JADX WARN: Multi-variable type inference failed */
    public DragAndDropSourceElement(@dza gm6<? super wh4, u1h> gm6Var, @dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        this.c = gm6Var;
        this.d = wm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DragAndDropSourceElement copy$default(DragAndDropSourceElement dragAndDropSourceElement, gm6 gm6Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = dragAndDropSourceElement.c;
        }
        if ((i & 2) != 0) {
            wm6Var = dragAndDropSourceElement.d;
        }
        return dragAndDropSourceElement.copy(gm6Var, wm6Var);
    }

    @dza
    public final gm6<wh4, u1h> component1() {
        return this.c;
    }

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> component2() {
        return this.d;
    }

    @dza
    public final DragAndDropSourceElement copy(@dza gm6<? super wh4, u1h> gm6Var, @dza wm6<? super pg4, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new DragAndDropSourceElement(gm6Var, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DragAndDropSourceElement)) {
            return false;
        }
        DragAndDropSourceElement dragAndDropSourceElement = (DragAndDropSourceElement) obj;
        return t08.areEqual(this.c, dragAndDropSourceElement.c) && t08.areEqual(this.d, dragAndDropSourceElement.d);
    }

    @dza
    public final wm6<pg4, uy2<? super u1h>, Object> getDragAndDropSourceHandler() {
        return this.d;
    }

    @dza
    public final gm6<wh4, u1h> getDrawDragDecoration() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (this.c.hashCode() * 31) + this.d.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("dragSource");
        ms7Var.getProperties().set("drawDragDecoration", this.c);
        ms7Var.getProperties().set("dragAndDropSourceHandler", this.d);
    }

    @dza
    public String toString() {
        return "DragAndDropSourceElement(drawDragDecoration=" + this.c + ", dragAndDropSourceHandler=" + this.d + ')';
    }

    @Override // defpackage.gha
    @dza
    public og4 create() {
        return new og4(this.c, this.d);
    }

    @Override // defpackage.gha
    public void update(@dza og4 og4Var) {
        og4Var.setDrawDragDecoration(this.c);
        og4Var.setDragAndDropSourceHandler(this.d);
    }
}
