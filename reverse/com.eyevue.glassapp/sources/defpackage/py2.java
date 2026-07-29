package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class py2 implements qw5, oy2 {
    public static final int f = 0;
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final /* synthetic */ rw5 e;

    public /* synthetic */ py2(int i, int i2, float f2, float f3, oo3 oo3Var) {
        this(i, i2, f2, f3);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e align(@dza e eVar, @dza om.c cVar) {
        return this.e.align(eVar, cVar);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.e.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignByBaseline(@dza e eVar) {
        return this.e.alignByBaseline(eVar);
    }

    @Override // defpackage.qw5
    @b65
    @dza
    public e fillMaxRowHeight(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f2) {
        return this.e.fillMaxRowHeight(eVar, f2);
    }

    @Override // defpackage.oy2
    public int getIndexInLine() {
        return this.b;
    }

    @Override // defpackage.oy2
    public int getLineIndex() {
        return this.a;
    }

    @Override // defpackage.oy2
    /* JADX INFO: renamed from: getMaxHeight-D9Ej5fM */
    public float mo3819getMaxHeightD9Ej5fM() {
        return this.d;
    }

    @Override // defpackage.oy2
    /* JADX INFO: renamed from: getMaxWidthInLine-D9Ej5fM */
    public float mo3820getMaxWidthInLineD9Ej5fM() {
        return this.c;
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f2, boolean z) {
        return this.e.weight(eVar, f2, z);
    }

    private py2(int i, int i2, float f2, float f3) {
        this.a = i;
        this.b = i2;
        this.c = f2;
        this.d = f3;
        this.e = rw5.b;
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza u87 u87Var) {
        return this.e.alignBy(eVar, u87Var);
    }
}
