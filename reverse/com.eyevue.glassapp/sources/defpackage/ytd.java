package defpackage;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.VerticalAlignElement;
import androidx.compose.foundation.layout.WithAlignmentLineBlockElement;
import androidx.compose.foundation.layout.WithAlignmentLineElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,428:1\n1#2:429\n*E\n"})
public final class ytd implements xtd {

    @dza
    public static final ytd a = new ytd();
    public static final int b = 0;

    private ytd() {
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e align(@dza e eVar, @dza om.c cVar) {
        return eVar.then(new VerticalAlignElement(cVar));
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza u87 u87Var) {
        return eVar.then(new WithAlignmentLineElement(u87Var));
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e alignByBaseline(@dza e eVar) {
        return alignBy(eVar, qm.getFirstBaseline());
    }

    @Override // defpackage.xtd
    @dza
    @edf
    public e weight(@dza e eVar, float f, boolean z) {
        if (f > 0.0d) {
            return eVar.then(new LayoutWeightElement(y6d.coerceAtMost(f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException(("invalid weight " + f + "; must be greater than zero").toString());
    }

    @Override // defpackage.xtd
    @dza
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return eVar.then(new WithAlignmentLineBlockElement(gm6Var));
    }
}
