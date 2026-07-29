package defpackage;

import androidx.compose.foundation.layout.p;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class fv5 implements gv5, ev5 {
    public static final int c = 0;

    @dza
    public final p a;
    public final /* synthetic */ hv5 b = hv5.b;

    public fv5(@dza p pVar) {
        this.a = pVar;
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
        return this.a.getNoOfItemsShown$foundation_layout_release();
    }

    @Override // defpackage.ev5
    public int getTotalItemCount() {
        return this.a.getItemCount$foundation_layout_release();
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
