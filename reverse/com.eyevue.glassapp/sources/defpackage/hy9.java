package defpackage;

import androidx.compose.ui.layout.n;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@qz3(message = "MeasureBlocks was deprecated. Please use MeasurePolicy instead.")
public interface hy9 {
    int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i);

    int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i);

    @dza
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    jy9 m2241measure3p2s80s(@dza n nVar, @dza List<? extends fy9> list, long j);

    int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i);

    int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i);
}
