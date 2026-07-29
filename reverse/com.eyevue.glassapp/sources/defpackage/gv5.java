package defpackage;

import androidx.compose.ui.e;

/* JADX INFO: loaded from: classes.dex */
@bk7
@ak8
@b65
public interface gv5 extends gb2 {
    static /* synthetic */ e fillMaxColumnWidth$default(gv5 gv5Var, e eVar, float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillMaxColumnWidth");
        }
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        return gv5Var.fillMaxColumnWidth(eVar, f);
    }

    @b65
    @dza
    e fillMaxColumnWidth(@dza e eVar, @it5(from = 0.0d, to = 1.0d) float f);
}
