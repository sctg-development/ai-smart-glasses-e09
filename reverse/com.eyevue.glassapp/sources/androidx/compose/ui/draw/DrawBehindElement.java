package androidx.compose.ui.draw;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.k1b;
import defpackage.mh4;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u1h;
import defpackage.wh4;

/* JADX INFO: loaded from: classes.dex */
final class DrawBehindElement extends gha<mh4> {

    @dza
    public final gm6<wh4, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DrawBehindElement(@dza gm6<? super wh4, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrawBehindElement copy$default(DrawBehindElement drawBehindElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = drawBehindElement.c;
        }
        return drawBehindElement.copy(gm6Var);
    }

    @dza
    public final gm6<wh4, u1h> component1() {
        return this.c;
    }

    @dza
    public final DrawBehindElement copy(@dza gm6<? super wh4, u1h> gm6Var) {
        return new DrawBehindElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawBehindElement) && t08.areEqual(this.c, ((DrawBehindElement) obj).c);
    }

    @dza
    public final gm6<wh4, u1h> getOnDraw() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("drawBehind");
        ms7Var.getProperties().set("onDraw", this.c);
    }

    @dza
    public String toString() {
        return "DrawBehindElement(onDraw=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public mh4 create() {
        return new mh4(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza mh4 mh4Var) {
        mh4Var.setOnDraw(this.c);
    }
}
