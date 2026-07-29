package androidx.compose.foundation.gestures;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.jng;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class TransformableElement extends gha<k> {

    @dza
    public final jng c;

    @dza
    public final gm6<kib, Boolean> d;
    public final boolean e;
    public final boolean f;

    /* JADX WARN: Multi-variable type inference failed */
    public TransformableElement(@dza jng jngVar, @dza gm6<? super kib, Boolean> gm6Var, boolean z, boolean z2) {
        this.c = jngVar;
        this.d = gm6Var;
        this.e = z;
        this.f = z2;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TransformableElement.class != obj.getClass()) {
            return false;
        }
        TransformableElement transformableElement = (TransformableElement) obj;
        return t08.areEqual(this.c, transformableElement.c) && this.d == transformableElement.d && this.e == transformableElement.e && this.f == transformableElement.f;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + Boolean.hashCode(this.e)) * 31) + Boolean.hashCode(this.f);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("transformable");
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
        ms7Var.getProperties().set("canPan", this.d);
        ms7Var.getProperties().set(androidx.mediarouter.media.c.i, Boolean.valueOf(this.f));
        ms7Var.getProperties().set("lockRotationOnZoomPan", Boolean.valueOf(this.e));
    }

    @Override // defpackage.gha
    @dza
    public k create() {
        return new k(this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.gha
    public void update(@dza k kVar) {
        kVar.update(this.c, this.d, this.e, this.f);
    }
}
