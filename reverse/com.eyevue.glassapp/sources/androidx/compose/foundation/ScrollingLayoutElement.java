package androidx.compose.foundation;

import defpackage.ddf;
import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.l9e;
import defpackage.ms7;
import defpackage.t08;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ScrollingLayoutElement extends gha<l9e> {
    public static final int f = 0;

    @dza
    public final l c;
    public final boolean d;
    public final boolean e;

    public ScrollingLayoutElement(@dza l lVar, boolean z, boolean z2) {
        this.c = lVar;
        this.d = z;
        this.e = z2;
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return t08.areEqual(this.c, scrollingLayoutElement.c) && this.d == scrollingLayoutElement.d && this.e == scrollingLayoutElement.e;
    }

    @dza
    public final l getScrollState() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + Boolean.hashCode(this.d)) * 31) + Boolean.hashCode(this.e);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("layoutInScroll");
        ms7Var.getProperties().set(androidx.media3.exoplayer.offline.a.n, this.c);
        ms7Var.getProperties().set("isReversed", Boolean.valueOf(this.d));
        ms7Var.getProperties().set("isVertical", Boolean.valueOf(this.e));
    }

    public final boolean isReversed() {
        return this.d;
    }

    public final boolean isVertical() {
        return this.e;
    }

    @Override // defpackage.gha
    @dza
    public l9e create() {
        return new l9e(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza l9e l9eVar) {
        l9eVar.setScrollerState(this.c);
        l9eVar.setReversed(this.d);
        l9eVar.setVertical(this.e);
    }
}
