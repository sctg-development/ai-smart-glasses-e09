package androidx.compose.ui.layout;

import defpackage.an6;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gha;
import defpackage.ij8;
import defpackage.itg;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class LayoutElement extends gha<ij8> {

    @dza
    public final an6<n, fy9, ku2, jy9> c;

    /* JADX WARN: Multi-variable type inference failed */
    public LayoutElement(@dza an6<? super n, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        this.c = an6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LayoutElement copy$default(LayoutElement layoutElement, an6 an6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            an6Var = layoutElement.c;
        }
        return layoutElement.copy(an6Var);
    }

    @dza
    public final an6<n, fy9, ku2, jy9> component1() {
        return this.c;
    }

    @dza
    public final LayoutElement copy(@dza an6<? super n, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        return new LayoutElement(an6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutElement) && t08.areEqual(this.c, ((LayoutElement) obj).c);
    }

    @dza
    public final an6<n, fy9, ku2, jy9> getMeasure() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName(itg.w);
        ms7Var.getProperties().set("measure", this.c);
    }

    @dza
    public String toString() {
        return "LayoutElement(measure=" + this.c + ')';
    }

    @Override // defpackage.gha
    @dza
    public ij8 create() {
        return new ij8(this.c);
    }

    @Override // defpackage.gha
    public void update(@dza ij8 ij8Var) {
        ij8Var.setMeasureBlock(this.c);
    }
}
