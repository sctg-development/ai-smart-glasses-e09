package androidx.compose.foundation;

import defpackage.dza;
import defpackage.gha;
import defpackage.k1b;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.t08;
import defpackage.vh9;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
final class MarqueeModifierElement extends gha<i> {
    public final float C;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    @dza
    public final vh9 m;

    public /* synthetic */ MarqueeModifierElement(int i, int i2, int i3, int i4, vh9 vh9Var, float f, oo3 oo3Var) {
        this(i, i2, i3, i4, vh9Var, f);
    }

    private final int component1() {
        return this.c;
    }

    /* JADX INFO: renamed from: component2-ZbEOnfQ, reason: not valid java name */
    private final int m246component2ZbEOnfQ() {
        return this.d;
    }

    private final int component3() {
        return this.e;
    }

    private final int component4() {
        return this.f;
    }

    private final vh9 component5() {
        return this.m;
    }

    /* JADX INFO: renamed from: component6-D9Ej5fM, reason: not valid java name */
    private final float m247component6D9Ej5fM() {
        return this.C;
    }

    /* JADX INFO: renamed from: copy-lWfNwf4$default, reason: not valid java name */
    public static /* synthetic */ MarqueeModifierElement m248copylWfNwf4$default(MarqueeModifierElement marqueeModifierElement, int i, int i2, int i3, int i4, vh9 vh9Var, float f, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = marqueeModifierElement.c;
        }
        if ((i5 & 2) != 0) {
            i2 = marqueeModifierElement.d;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            i3 = marqueeModifierElement.e;
        }
        int i7 = i3;
        if ((i5 & 8) != 0) {
            i4 = marqueeModifierElement.f;
        }
        int i8 = i4;
        if ((i5 & 16) != 0) {
            vh9Var = marqueeModifierElement.m;
        }
        vh9 vh9Var2 = vh9Var;
        if ((i5 & 32) != 0) {
            f = marqueeModifierElement.C;
        }
        return marqueeModifierElement.m249copylWfNwf4(i, i6, i7, i8, vh9Var2, f);
    }

    @dza
    /* JADX INFO: renamed from: copy-lWfNwf4, reason: not valid java name */
    public final MarqueeModifierElement m249copylWfNwf4(int i, int i2, int i3, int i4, @dza vh9 vh9Var, float f) {
        return new MarqueeModifierElement(i, i2, i3, i4, vh9Var, f, null);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MarqueeModifierElement)) {
            return false;
        }
        MarqueeModifierElement marqueeModifierElement = (MarqueeModifierElement) obj;
        return this.c == marqueeModifierElement.c && h.m311equalsimpl0(this.d, marqueeModifierElement.d) && this.e == marqueeModifierElement.e && this.f == marqueeModifierElement.f && t08.areEqual(this.m, marqueeModifierElement.m) && yf4.m5431equalsimpl0(this.C, marqueeModifierElement.C);
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((((((((Integer.hashCode(this.c) * 31) + h.m312hashCodeimpl(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Integer.hashCode(this.f)) * 31) + this.m.hashCode()) * 31) + yf4.m5432hashCodeimpl(this.C);
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("basicMarquee");
        ms7Var.getProperties().set("iterations", Integer.valueOf(this.c));
        ms7Var.getProperties().set("animationMode", h.m308boximpl(this.d));
        ms7Var.getProperties().set("delayMillis", Integer.valueOf(this.e));
        ms7Var.getProperties().set("initialDelayMillis", Integer.valueOf(this.f));
        ms7Var.getProperties().set("spacing", this.m);
        ms7Var.getProperties().set("velocity", yf4.m5424boximpl(this.C));
    }

    @dza
    public String toString() {
        return "MarqueeModifierElement(iterations=" + this.c + ", animationMode=" + ((Object) h.m313toStringimpl(this.d)) + ", delayMillis=" + this.e + ", initialDelayMillis=" + this.f + ", spacing=" + this.m + ", velocity=" + ((Object) yf4.m5437toStringimpl(this.C)) + ')';
    }

    private MarqueeModifierElement(int i, int i2, int i3, int i4, vh9 vh9Var, float f) {
        this.c = i;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.m = vh9Var;
        this.C = f;
    }

    @Override // defpackage.gha
    @dza
    public i create() {
        return new i(this.c, this.d, this.e, this.f, this.m, this.C, null);
    }

    @Override // defpackage.gha
    public void update(@dza i iVar) {
        iVar.m319updatelWfNwf4(this.c, this.d, this.e, this.f, this.m, this.C);
    }
}
