package defpackage;

import androidx.compose.foundation.layout.HorizontalAlignElement;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.WithAlignmentLineBlockElement;
import androidx.compose.foundation.layout.WithAlignmentLineElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n1#2:398\n*E\n"})
public final class hb2 implements gb2 {

    @dza
    public static final hb2 a = new hb2();
    public static final int b = 0;

    private hb2() {
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e align(@dza e eVar, @dza om.b bVar) {
        return eVar.then(new HorizontalAlignElement(bVar));
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza hdh hdhVar) {
        return eVar.then(new WithAlignmentLineElement(hdhVar));
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e weight(@dza e eVar, float f, boolean z) {
        if (f > 0.0d) {
            return eVar.then(new LayoutWeightElement(y6d.coerceAtMost(f, Float.MAX_VALUE), z));
        }
        throw new IllegalArgumentException(("invalid weight " + f + "; must be greater than zero").toString());
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return eVar.then(new WithAlignmentLineBlockElement(gm6Var));
    }
}
