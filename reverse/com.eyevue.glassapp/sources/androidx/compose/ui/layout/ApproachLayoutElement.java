package androidx.compose.ui.layout;

import defpackage.an6;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gha;
import defpackage.gm6;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.ms7;
import defpackage.oo3;
import defpackage.p40;
import defpackage.ri8;
import defpackage.t08;
import defpackage.wm6;
import defpackage.xu7;

/* JADX INFO: loaded from: classes.dex */
final class ApproachLayoutElement extends gha<c> {

    @dza
    public final an6<p40, fy9, ku2, jy9> c;

    @dza
    public final gm6<xu7, Boolean> d;

    @dza
    public final wm6<t.a, ri8, Boolean> e;

    public /* synthetic */ ApproachLayoutElement(an6 an6Var, gm6 gm6Var, wm6 wm6Var, int i, oo3 oo3Var) {
        this(an6Var, gm6Var, (i & 4) != 0 ? m.a : wm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ApproachLayoutElement copy$default(ApproachLayoutElement approachLayoutElement, an6 an6Var, gm6 gm6Var, wm6 wm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            an6Var = approachLayoutElement.c;
        }
        if ((i & 2) != 0) {
            gm6Var = approachLayoutElement.d;
        }
        if ((i & 4) != 0) {
            wm6Var = approachLayoutElement.e;
        }
        return approachLayoutElement.copy(an6Var, gm6Var, wm6Var);
    }

    @dza
    public final an6<p40, fy9, ku2, jy9> component1() {
        return this.c;
    }

    @dza
    public final gm6<xu7, Boolean> component2() {
        return this.d;
    }

    @dza
    public final wm6<t.a, ri8, Boolean> component3() {
        return this.e;
    }

    @dza
    public final ApproachLayoutElement copy(@dza an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> an6Var, @dza gm6<? super xu7, Boolean> gm6Var, @dza wm6<? super t.a, ? super ri8, Boolean> wm6Var) {
        return new ApproachLayoutElement(an6Var, gm6Var, wm6Var);
    }

    @Override // defpackage.gha
    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApproachLayoutElement)) {
            return false;
        }
        ApproachLayoutElement approachLayoutElement = (ApproachLayoutElement) obj;
        return t08.areEqual(this.c, approachLayoutElement.c) && t08.areEqual(this.d, approachLayoutElement.d) && t08.areEqual(this.e, approachLayoutElement.e);
    }

    @dza
    public final an6<p40, fy9, ku2, jy9> getApproachMeasure() {
        return this.c;
    }

    @Override // defpackage.gha
    public int hashCode() {
        return (((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @Override // defpackage.gha
    public void inspectableProperties(@dza ms7 ms7Var) {
        ms7Var.setName("approachLayout");
        ms7Var.getProperties().set("approachMeasure", this.c);
        ms7Var.getProperties().set("isMeasurementApproachInProgress", this.d);
        ms7Var.getProperties().set("isPlacementApproachInProgress", this.e);
    }

    @dza
    public final gm6<xu7, Boolean> isMeasurementApproachInProgress() {
        return this.d;
    }

    @dza
    public final wm6<t.a, ri8, Boolean> isPlacementApproachInProgress() {
        return this.e;
    }

    @dza
    public String toString() {
        return "ApproachLayoutElement(approachMeasure=" + this.c + ", isMeasurementApproachInProgress=" + this.d + ", isPlacementApproachInProgress=" + this.e + ')';
    }

    @Override // defpackage.gha
    @dza
    public c create() {
        return new c(this.c, this.d, this.e);
    }

    @Override // defpackage.gha
    public void update(@dza c cVar) {
        cVar.setMeasureBlock(this.c);
        cVar.setMeasurementApproachInProgress(this.d);
        cVar.setPlacementApproachInProgress(this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApproachLayoutElement(@dza an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> an6Var, @dza gm6<? super xu7, Boolean> gm6Var, @dza wm6<? super t.a, ? super ri8, Boolean> wm6Var) {
        this.c = an6Var;
        this.d = gm6Var;
        this.e = wm6Var;
    }
}
