package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public final class xs8 implements ysh {

    @dza
    public final ysh b;
    public final int c;

    public /* synthetic */ xs8(ysh yshVar, int i, oo3 oo3Var) {
        this(yshVar, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xs8)) {
            return false;
        }
        xs8 xs8Var = (xs8) obj;
        return t08.areEqual(this.b, xs8Var.b) && xvh.m5257equalsimpl0(this.c, xs8Var.c);
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        if (xvh.m5258hasAnybkgdKaI$foundation_layout_release(this.c, xvh.b.m5268getBottomJoeWqyM())) {
            return this.b.getBottom(cz3Var);
        }
        return 0;
    }

    @dza
    public final ysh getInsets() {
        return this.b;
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        if (xvh.m5258hasAnybkgdKaI$foundation_layout_release(this.c, ti8Var == ti8.Ltr ? xvh.b.m5264getAllowLeftInLtrJoeWqyM$foundation_layout_release() : xvh.b.m5265getAllowLeftInRtlJoeWqyM$foundation_layout_release())) {
            return this.b.getLeft(cz3Var, ti8Var);
        }
        return 0;
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        if (xvh.m5258hasAnybkgdKaI$foundation_layout_release(this.c, ti8Var == ti8.Ltr ? xvh.b.m5266getAllowRightInLtrJoeWqyM$foundation_layout_release() : xvh.b.m5267getAllowRightInRtlJoeWqyM$foundation_layout_release())) {
            return this.b.getRight(cz3Var, ti8Var);
        }
        return 0;
    }

    /* JADX INFO: renamed from: getSides-JoeWqyM, reason: not valid java name */
    public final int m5236getSidesJoeWqyM() {
        return this.c;
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        if (xvh.m5258hasAnybkgdKaI$foundation_layout_release(this.c, xvh.b.m5274getTopJoeWqyM())) {
            return this.b.getTop(cz3Var);
        }
        return 0;
    }

    public int hashCode() {
        return (this.b.hashCode() * 31) + xvh.m5259hashCodeimpl(this.c);
    }

    @dza
    public String toString() {
        return '(' + this.b + " only " + ((Object) xvh.m5261toStringimpl(this.c)) + ')';
    }

    private xs8(ysh yshVar, int i) {
        this.b = yshVar;
        this.c = i;
    }
}
