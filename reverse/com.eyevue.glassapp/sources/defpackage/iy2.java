package defpackage;

import androidx.compose.foundation.layout.p;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@b65
public final class iy2 implements ev5, hy2 {
    public static final int c = 0;

    @dza
    public final p a;
    public final /* synthetic */ fv5 b;

    public iy2(@dza p pVar) {
        this.a = pVar;
        this.b = new fv5(pVar);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e align(@dza e eVar, @dza om.b bVar) {
        return this.b.align(eVar, bVar);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.b.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.gv5
    @b65
    @dza
    public e fillMaxColumnWidth(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f) {
        return this.b.fillMaxColumnWidth(eVar, f);
    }

    @Override // defpackage.ev5
    public int getShownItemCount() {
        return this.b.getShownItemCount();
    }

    @Override // defpackage.ev5
    public int getTotalItemCount() {
        return this.b.getTotalItemCount();
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z) {
        return this.b.weight(eVar, f, z);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza hdh hdhVar) {
        return this.b.alignBy(eVar, hdhVar);
    }
}
