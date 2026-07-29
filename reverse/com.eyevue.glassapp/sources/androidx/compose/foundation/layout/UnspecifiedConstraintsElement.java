package androidx.compose.foundation.layout;

import defpackage.dza;
import defpackage.e4h;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends gha<e4h> {
    public final float c;
    public final float d;

    public /* synthetic */ UnspecifiedConstraintsElement(float f, float f2, oo3 oo3Var) {
        this(f, f2);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return yf4.m5431equalsimpl0(this.c, unspecifiedConstraintsElement.c) && yf4.m5431equalsimpl0(this.d, unspecifiedConstraintsElement.d);
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m334getMinHeightD9Ej5fM() {
        return this.d;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m335getMinWidthD9Ej5fM() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (yf4.m5432hashCodeimpl(this.c) * 31) + yf4.m5432hashCodeimpl(this.d);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("defaultMinSize");
        ms7Var.getProperties().set("minWidth", yf4.m5424boximpl(this.c));
        ms7Var.getProperties().set("minHeight", yf4.m5424boximpl(this.d));
    }

    public /* synthetic */ UnspecifiedConstraintsElement(float f, float f2, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f, (i & 2) != 0 ? yf4.b.m5446getUnspecifiedD9Ej5fM() : f2, null);
    }

    @Override // defpackage.gha
    @dza
    public e4h create() {
        return new e4h(this.c, this.d, null);
    }

    @Override // defpackage.gha
    public void update(@dza e4h e4hVar) {
        e4hVar.m1534setMinWidth0680j_4(this.c);
        e4hVar.m1533setMinHeight0680j_4(this.d);
    }

    private UnspecifiedConstraintsElement(float f, float f2) {
        this.c = f;
        this.d = f2;
    }
}
