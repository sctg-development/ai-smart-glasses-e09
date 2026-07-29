package defpackage;

import androidx.compose.foundation.layout.p;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class pw5 implements qw5, ow5 {
    public static final int c = 0;

    @dza
    public final p a;
    public final /* synthetic */ rw5 b = rw5.b;

    public pw5(@dza p pVar) {
        this.a = pVar;
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e align(@dza e eVar, @dza om.c cVar) {
        return this.b.align(eVar, cVar);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.b.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignByBaseline(@dza e eVar) {
        return this.b.alignByBaseline(eVar);
    }

    @Override // defpackage.qw5
    @b65
    @dza
    public e fillMaxRowHeight(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f) {
        return this.b.fillMaxRowHeight(eVar, f);
    }

    @Override // defpackage.ow5
    public int getShownItemCount() {
        return this.a.getNoOfItemsShown$foundation_layout_release();
    }

    @Override // defpackage.ow5
    public int getTotalItemCount() {
        return this.a.getItemCount$foundation_layout_release();
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z) {
        return this.b.weight(eVar, f, z);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza u87 u87Var) {
        return this.b.alignBy(eVar, u87Var);
    }
}
