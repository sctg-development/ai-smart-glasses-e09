package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ky2 implements gv5, jy2 {
    public static final int f = 0;
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final /* synthetic */ hv5 e;

    public /* synthetic */ ky2(int i, int i2, float f2, float f3, oo3 oo3Var) {
        this(i, i2, f2, f3);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e align(@dza e eVar, @dza om.b bVar) {
        return this.e.align(eVar, bVar);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.e.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.gv5
    @b65
    @dza
    public e fillMaxColumnWidth(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f2) {
        return this.e.fillMaxColumnWidth(eVar, f2);
    }

    @Override // defpackage.jy2
    public int getIndexInLine() {
        return this.b;
    }

    @Override // defpackage.jy2
    public int getLineIndex() {
        return this.a;
    }

    @Override // defpackage.jy2
    /* JADX INFO: renamed from: getMaxHeightInLine-D9Ej5fM */
    public float mo2506getMaxHeightInLineD9Ej5fM() {
        return this.d;
    }

    @Override // defpackage.jy2
    /* JADX INFO: renamed from: getMaxWidth-D9Ej5fM */
    public float mo2507getMaxWidthD9Ej5fM() {
        return this.c;
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f2, boolean z) {
        return this.e.weight(eVar, f2, z);
    }

    private ky2(int i, int i2, float f2, float f3) {
        this.a = i;
        this.b = i2;
        this.c = f2;
        this.d = f3;
        this.e = hv5.b;
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza hdh hdhVar) {
        return this.e.alignBy(eVar, hdhVar);
    }
}
