package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@bk7
@ak8
public interface xtd {

    public static final class a {
    }

    static /* synthetic */ e weight$default(xtd xtdVar, e eVar, float f, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: weight");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        return xtdVar.weight(eVar, f, z);
    }

    @dza
    @edf
    e align(@dza e eVar, @dza om.c cVar);

    @dza
    @edf
    e alignBy(@dza e eVar, @dza gm6<? super oy9, Integer> gm6Var);

    @dza
    @edf
    e alignBy(@dza e eVar, @dza u87 u87Var);

    @dza
    @edf
    e alignByBaseline(@dza e eVar);

    @dza
    @edf
    e weight(@dza e eVar, @it5(from = 0.0d, fromInclusive = false) float f, boolean z);
}
