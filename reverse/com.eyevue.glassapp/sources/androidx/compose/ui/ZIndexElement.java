package androidx.compose.ui;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ZIndexElement extends gha<f> {
    public static final int d = 0;
    public final float c;

    public ZIndexElement(float f) {
        this.c = f;
    }

    public static /* synthetic */ ZIndexElement copy$default(ZIndexElement zIndexElement, float f, int i, Object obj) {
        if ((i & 1) != 0) {
            f = zIndexElement.c;
        }
        return zIndexElement.copy(f);
    }

    public final float component1() {
        return this.c;
    }

    @dza
    public final ZIndexElement copy(float f) {
        return new ZIndexElement(f);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZIndexElement) && Float.compare(this.c, ((ZIndexElement) obj).c) == 0;
    }

    public final float getZIndex() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return Float.hashCode(this.c);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("zIndex");
        ms7Var.getProperties().set("zIndex", Float.valueOf(this.c));
    }

    @dza
    public String toString() {
        return "ZIndexElement(zIndex=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public f create() {
        return new f(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza f fVar) {
        fVar.setZIndex(this.c);
    }
}
