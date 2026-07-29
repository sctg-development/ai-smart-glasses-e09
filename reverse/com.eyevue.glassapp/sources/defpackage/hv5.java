package defpackage;

import androidx.compose.foundation.layout.FillCrossAxisSizeElement;
import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nFlowLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlowLayout.kt\nandroidx/compose/foundation/layout/FlowColumnScopeInstance\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1544:1\n1#2:1545\n*E\n"})
public final class hv5 implements gb2, gv5 {

    @dza
    public static final hv5 b = new hv5();
    public static final int c = 0;
    public final /* synthetic */ hb2 a = hb2.a;

    private hv5() {
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e align(@dza e eVar, @dza om.b bVar) {
        return this.a.align(eVar, bVar);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var) {
        return this.a.alignBy(eVar, gm6Var);
    }

    @Override // defpackage.gv5
    @dza
    public e fillMaxColumnWidth(@dza e eVar, float f) {
        double d = f;
        if (d < 0.0d) {
            throw new IllegalArgumentException(("invalid fraction " + f + "; must be greater than or equal to zero").toString());
        }
        if (d <= 1.0d) {
            return eVar.then(new FillCrossAxisSizeElement(f));
        }
        throw new IllegalArgumentException(("invalid fraction " + f + "; must not be greater than 1.0").toString());
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z) {
        return this.a.weight(eVar, f, z);
    }

    @Override // defpackage.gb2
    @dza
    @edf
    public e alignBy(@dza e eVar, @dza hdh hdhVar) {
        return this.a.alignBy(eVar, hdhVar);
    }
}
