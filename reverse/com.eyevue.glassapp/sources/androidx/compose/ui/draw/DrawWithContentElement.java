package androidx.compose.ui.draw;

import defpackage.dza;
import defpackage.gha;
import defpackage.gm6;
import defpackage.ji4;
import defpackage.k1b;
import defpackage.lv2;
import defpackage.ms7;
import defpackage.t08;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
final class DrawWithContentElement extends gha<ji4> {

    @dza
    public final gm6<lv2, u1h> c;

    /* JADX WARN: Multi-variable type inference failed */
    public DrawWithContentElement(@dza gm6<? super lv2, u1h> gm6Var) {
        this.c = gm6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DrawWithContentElement copy$default(DrawWithContentElement drawWithContentElement, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            gm6Var = drawWithContentElement.c;
        }
        return drawWithContentElement.copy(gm6Var);
    }

    @dza
    public final gm6<lv2, u1h> component1() {
        return this.c;
    }

    @dza
    public final DrawWithContentElement copy(@dza gm6<? super lv2, u1h> gm6Var) {
        return new DrawWithContentElement(gm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DrawWithContentElement) && t08.areEqual(this.c, ((DrawWithContentElement) obj).c);
    }

    @dza
    public final gm6<lv2, u1h> getOnDraw() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("drawWithContent");
        ms7Var.getProperties().set("onDraw", this.c);
    }

    @dza
    public String toString() {
        return "DrawWithContentElement(onDraw=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public ji4 create() {
        return new ji4(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza ji4 ji4Var) {
        ji4Var.setOnDraw(this.c);
    }
}
