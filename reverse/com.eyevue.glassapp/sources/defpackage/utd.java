package defpackage;

import androidx.compose.ui.layout.n;
import androidx.compose.ui.layout.t;

/* JADX INFO: loaded from: classes.dex */
public interface utd {
    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q$default, reason: not valid java name */
    static /* synthetic */ long m4708createConstraintsxF2OJ5Q$default(utd utdVar, int i, int i2, int i3, int i4, boolean z, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createConstraints-xF2OJ5Q");
        }
        if ((i5 & 16) != 0) {
            z = false;
        }
        return utdVar.mo349createConstraintsxF2OJ5Q(i, i2, i3, i4, z);
    }

    /* JADX INFO: renamed from: createConstraints-xF2OJ5Q */
    long mo349createConstraintsxF2OJ5Q(int i, int i2, int i3, int i4, boolean z);

    int crossAxisSize(@dza t tVar);

    int mainAxisSize(@dza t tVar);

    @dza
    jy9 placeHelper(@dza t[] tVarArr, @dza n nVar, int i, @dza int[] iArr, int i2, int i3, @k1b int[] iArr2, int i4, int i5, int i6);

    void populateMainAxisPositions(int i, @dza int[] iArr, @dza int[] iArr2, @dza n nVar);
}
