package androidx.compose.ui.layout;

import defpackage.an6;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jy9;
import defpackage.ku2;
import defpackage.p40;
import defpackage.ri8;
import defpackage.wm6;
import defpackage.xu7;

/* JADX INFO: loaded from: classes.dex */
public final class c extends androidx.compose.ui.e.d implements b {

    @dza
    public an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> X;

    @dza
    public gm6<? super xu7, Boolean> Y;

    @dza
    public wm6<? super t.a, ? super ri8, Boolean> Z;

    public c(@dza an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> an6Var, @dza gm6<? super xu7, Boolean> gm6Var, @dza wm6<? super t.a, ? super ri8, Boolean> wm6Var) {
        this.X = an6Var;
        this.Y = gm6Var;
        this.Z = wm6Var;
    }

    @Override // androidx.compose.ui.layout.b
    @dza
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    public jy9 mo234approachMeasure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
        return this.X.invoke(p40Var, fy9Var, ku2.m2950boximpl(j));
    }

    @dza
    public final an6<p40, fy9, ku2, jy9> getMeasureBlock() {
        return this.X;
    }

    @dza
    public final gm6<xu7, Boolean> isMeasurementApproachInProgress() {
        return this.Y;
    }

    @Override // androidx.compose.ui.layout.b
    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    public boolean mo235isMeasurementApproachInProgressozmzZPI(long j) {
        return this.Y.invoke(xu7.m5240boximpl(j)).booleanValue();
    }

    @dza
    public final wm6<t.a, ri8, Boolean> isPlacementApproachInProgress() {
        return this.Z;
    }

    public final void setMeasureBlock(@dza an6<? super p40, ? super fy9, ? super ku2, ? extends jy9> an6Var) {
        this.X = an6Var;
    }

    public final void setMeasurementApproachInProgress(@dza gm6<? super xu7, Boolean> gm6Var) {
        this.Y = gm6Var;
    }

    public final void setPlacementApproachInProgress(@dza wm6<? super t.a, ? super ri8, Boolean> wm6Var) {
        this.Z = wm6Var;
    }

    @Override // androidx.compose.ui.layout.b
    public boolean isPlacementApproachInProgress(@dza t.a aVar, @dza ri8 ri8Var) {
        return this.Z.invoke(aVar, ri8Var).booleanValue();
    }
}
