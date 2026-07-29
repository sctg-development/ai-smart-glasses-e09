package defpackage;

import androidx.compose.foundation.layout.FillCrossAxisSizeElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowRowScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1544:1\n1#2:1545\n*E\n"})
public final class rw5 implements xtd, qw5 {

    @dza
    public static final rw5 b = new rw5();
    public static final int c = 0;
    public final /* synthetic */ ytd a = ytd.a;

    private rw5() {
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e align(@dza e eVar, @dza om.c cVar) {
        return this.a.align(eVar, cVar);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.a.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignByBaseline(@dza e eVar) {
        return this.a.alignByBaseline(eVar);
    }

    @Override // defpackage.qw5
    @dza
    public e fillMaxRowHeight(@dza e eVar, float f) {
        double d = f;
        if (d < 0.0d) {
            throw new IllegalArgumentException(("invalid fraction " + f + "; must be greater than or equal to zero").toString());
        }
        if (d <= 1.0d) {
            return eVar.then(new FillCrossAxisSizeElement(f));
        }
        throw new IllegalArgumentException(("invalid fraction " + f + "; must not be greater than 1.0").toString());
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z) {
        return this.a.weight(eVar, f, z);
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza u87 u87Var) {
        return this.a.alignBy(eVar, u87Var);
    }
}
