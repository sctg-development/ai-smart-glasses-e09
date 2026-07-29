package androidx.compose.foundation.text.modifiers;

import androidx.compose.ui.layout.n;
import defpackage.cv6;
import defpackage.d5g;
import defpackage.ddf;
import defpackage.dza;
import defpackage.efc;
import defpackage.ex3;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.iz;
import defpackage.jj8;
import defpackage.jy9;
import defpackage.k1b;
import defpackage.l08;
import defpackage.lc6;
import defpackage.lv2;
import defpackage.mj8;
import defpackage.n08;
import defpackage.ocd;
import defpackage.ode;
import defpackage.oo3;
import defpackage.ri8;
import defpackage.s6g;
import defpackage.th4;
import defpackage.u1h;
import defpackage.w5g;
import defpackage.z92;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class a extends ex3 implements jj8, th4, cv6 {
    public static final int j1 = 8;

    @k1b
    public ode g1;

    @k1b
    public gm6<? super b.a, u1h> h1;

    @dza
    public final b i1;

    public /* synthetic */ a(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, odeVar, z92Var, gm6Var3);
    }

    @Override // defpackage.th4
    public void draw(@dza lv2 lv2Var) {
        this.i1.drawNonExtension(lv2Var);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.i1.maxIntrinsicHeightNonExtension(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.i1.maxIntrinsicWidthNonExtension(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    public jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        return this.i1.m462measureNonExtension3p2s80s(nVar, fy9Var, j);
    }

    @Override // defpackage.jj8
    public int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.i1.minIntrinsicHeightNonExtension(n08Var, l08Var, i);
    }

    @Override // defpackage.jj8
    public int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return this.i1.minIntrinsicWidthNonExtension(n08Var, l08Var, i);
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        ode odeVar = this.g1;
        if (odeVar != null) {
            odeVar.updateGlobalPosition(ri8Var);
        }
    }

    /* JADX INFO: renamed from: update-L09Iy8E, reason: not valid java name */
    public final void m461updateL09Iy8E(@dza iz izVar, @dza s6g s6gVar, @k1b List<iz.c<efc>> list, int i, int i2, boolean z, @dza lc6.b bVar, int i3, @k1b gm6<? super d5g, u1h> gm6Var, @k1b gm6<? super List<ocd>, u1h> gm6Var2, @k1b ode odeVar, @k1b z92 z92Var) {
        b bVar2 = this.i1;
        bVar2.doInvalidations(bVar2.updateDraw(z92Var, s6gVar), this.i1.updateText$foundation_release(izVar), this.i1.m463updateLayoutRelatedArgsMPT68mk(s6gVar, list, i, i2, z, bVar, i3), this.i1.updateCallbacks(gm6Var, gm6Var2, odeVar, this.h1));
        this.g1 = odeVar;
        mj8.invalidateMeasurement(this);
    }

    public /* synthetic */ a(iz izVar, s6g s6gVar, lc6.b bVar, gm6 gm6Var, int i, boolean z, int i2, int i3, List list, gm6 gm6Var2, ode odeVar, z92 z92Var, gm6 gm6Var3, int i4, oo3 oo3Var) {
        this(izVar, s6gVar, bVar, (i4 & 8) != 0 ? null : gm6Var, (i4 & 16) != 0 ? w5g.b.m5010getClipgIe3tQ8() : i, (i4 & 32) != 0 ? true : z, (i4 & 64) != 0 ? Integer.MAX_VALUE : i2, (i4 & 128) != 0 ? 1 : i3, (i4 & 256) != 0 ? null : list, (i4 & 512) != 0 ? null : gm6Var2, (i4 & 1024) != 0 ? null : odeVar, (i4 & 2048) != 0 ? null : z92Var, (i4 & 4096) != 0 ? null : gm6Var3, null);
    }

    private a(iz izVar, s6g s6gVar, lc6.b bVar, gm6<? super d5g, u1h> gm6Var, int i, boolean z, int i2, int i3, List<iz.c<efc>> list, gm6<? super List<ocd>, u1h> gm6Var2, ode odeVar, z92 z92Var, gm6<? super b.a, u1h> gm6Var3) {
        this.g1 = odeVar;
        this.h1 = gm6Var3;
        this.i1 = (b) a(new b(izVar, s6gVar, bVar, gm6Var, i, z, i2, i3, list, gm6Var2, this.g1, z92Var, this.h1, null));
        if (this.g1 == null) {
            throw new IllegalArgumentException("Do not use SelectionCapableStaticTextModifier unless selectionController != null");
        }
    }
}
