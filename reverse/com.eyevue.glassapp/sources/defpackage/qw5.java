package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@bk7
@ak8
@b65
public interface qw5 extends xtd {
    static /* synthetic */ e fillMaxRowHeight$default(qw5 qw5Var, e eVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillMaxRowHeight");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return qw5Var.fillMaxRowHeight(eVar, f);
    }

    @b65
    @dza
    e fillMaxRowHeight(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f);
}
