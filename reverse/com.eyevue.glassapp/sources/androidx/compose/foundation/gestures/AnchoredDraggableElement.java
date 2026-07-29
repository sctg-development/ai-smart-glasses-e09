package androidx.compose.foundation.gestures;

import defpackage.dtb;
import defpackage.dza;
import defpackage.eo;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;
import defpackage.voa;
import defpackage.xqb;

/* JADX INFO: loaded from: classes.dex */
final class AnchoredDraggableElement<T> extends gha<b<T>> {
    public final boolean C;

    @k1b
    public final dtb F;

    @dza
    public final eo<T> c;

    @dza
    public final xqb d;
    public final boolean e;

    @k1b
    public final Boolean f;

    @k1b
    public final voa m;

    public AnchoredDraggableElement(@dza eo<T> eoVar, @dza xqb xqbVar, boolean z, @k1b Boolean bool, @k1b voa voaVar, boolean z2, @k1b dtb dtbVar) {
        this.c = eoVar;
        this.d = xqbVar;
        this.e = z;
        this.f = bool;
        this.m = voaVar;
        this.C = z2;
        this.F = dtbVar;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchoredDraggableElement)) {
            return false;
        }
        AnchoredDraggableElement anchoredDraggableElement = (AnchoredDraggableElement) obj;
        return t08.areEqual(this.c, anchoredDraggableElement.c) && this.d == anchoredDraggableElement.d && this.e == anchoredDraggableElement.e && t08.areEqual(this.f, anchoredDraggableElement.f) && t08.areEqual(this.m, anchoredDraggableElement.m) && this.C == anchoredDraggableElement.C && t08.areEqual(this.F, anchoredDraggableElement.F);
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + Boolean.hashCode(this.e)) * 31;
        Boolean bool = this.f;
        int iHashCode2 = (iHashCode + (bool != null ? bool.hashCode() : 0)) * 31;
        voa voaVar = this.m;
        int iHashCode3 = (((iHashCode2 + (voaVar != null ? voaVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.C)) * 31;
        dtb dtbVar = this.F;
        return iHashCode3 + (dtbVar != null ? dtbVar.hashCode() : 0);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("anchoredDraggable");
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
        ms7Var.getProperties().set("orientation", this.d);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.e));
        ms7Var.getProperties().set("reverseDirection", this.f);
        ms7Var.getProperties().set("interactionSource", this.m);
        ms7Var.getProperties().set("startDragImmediately", Boolean.valueOf(this.C));
        ms7Var.getProperties().set("overscrollEffect", this.F);
    }

    @Override // defpackage.gha
    @dza
    public b<T> create() {
        return new b<>(this.c, this.d, this.e, this.f, this.m, this.F, this.C);
    }

    @Override // defpackage.gha
    public void update(@dza b<T> bVar) {
        bVar.update(this.c, this.d, this.e, this.f, this.m, this.F, this.C);
    }
}
