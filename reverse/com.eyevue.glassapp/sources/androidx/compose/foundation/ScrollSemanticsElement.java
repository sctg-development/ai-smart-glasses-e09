package androidx.compose.foundation;

import defpackage.cs5;
import defpackage.d9e;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends gha<d9e> {

    @dza
    public final l c;
    public final boolean d;

    @k1b
    public final cs5 e;
    public final boolean f;
    public final boolean m;

    public ScrollSemanticsElement(@dza l lVar, boolean z, @k1b cs5 cs5Var, boolean z2, boolean z3) {
        this.c = lVar;
        this.d = z;
        this.e = cs5Var;
        this.f = z2;
        this.m = z3;
    }

    public static /* synthetic */ ScrollSemanticsElement copy$default(ScrollSemanticsElement scrollSemanticsElement, l lVar, boolean z, cs5 cs5Var, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            lVar = scrollSemanticsElement.c;
        }
        if ((i & 2) != 0) {
            z = scrollSemanticsElement.d;
        }
        boolean z4 = z;
        if ((i & 4) != 0) {
            cs5Var = scrollSemanticsElement.e;
        }
        cs5 cs5Var2 = cs5Var;
        if ((i & 8) != 0) {
            z2 = scrollSemanticsElement.f;
        }
        boolean z5 = z2;
        if ((i & 16) != 0) {
            z3 = scrollSemanticsElement.m;
        }
        return scrollSemanticsElement.copy(lVar, z4, cs5Var2, z5, z3);
    }

    @dza
    public final l component1() {
        return this.c;
    }

    public final boolean component2() {
        return this.d;
    }

    @k1b
    public final cs5 component3() {
        return this.e;
    }

    public final boolean component4() {
        return this.f;
    }

    public final boolean component5() {
        return this.m;
    }

    @dza
    public final ScrollSemanticsElement copy(@dza l lVar, boolean z, @k1b cs5 cs5Var, boolean z2, boolean z3) {
        return new ScrollSemanticsElement(lVar, z, cs5Var, z2, z3);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return t08.areEqual(this.c, scrollSemanticsElement.c) && this.d == scrollSemanticsElement.d && t08.areEqual(this.e, scrollSemanticsElement.e) && this.f == scrollSemanticsElement.f && this.m == scrollSemanticsElement.m;
    }

    @k1b
    public final cs5 getFlingBehavior() {
        return this.e;
    }

    public final boolean getReverseScrolling() {
        return this.d;
    }

    @dza
    public final l getState() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        int iHashCode = ((this.c.hashCode() * 31) + Boolean.hashCode(this.d)) * 31;
        cs5 cs5Var = this.e;
        return ((((iHashCode + (cs5Var == null ? 0 : cs5Var.hashCode())) * 31) + Boolean.hashCode(this.f)) * 31) + Boolean.hashCode(this.m);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
    }

    public final boolean isScrollable() {
        return this.f;
    }

    public final boolean isVertical() {
        return this.m;
    }

    @dza
    public String toString() {
        return "ScrollSemanticsElement(state=" + this.c + ", reverseScrolling=" + this.d + ", flingBehavior=" + this.e + ", isScrollable=" + this.f + ", isVertical=" + this.m + ')';
    }

    @Override // defpackage.gha
    @dza
    public d9e create() {
        return new d9e(this.c, this.d, this.e, this.f, this.m);
    }

    @Override // defpackage.gha
    public void update(@dza d9e d9eVar) {
        d9eVar.setState(this.c);
        d9eVar.setReverseScrolling(this.d);
        d9eVar.setFlingBehavior(this.e);
        d9eVar.setScrollable(this.f);
        d9eVar.setVertical(this.m);
    }
}
