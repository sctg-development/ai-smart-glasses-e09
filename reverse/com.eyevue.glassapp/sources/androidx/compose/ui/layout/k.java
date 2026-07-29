package androidx.compose.ui.layout;

import defpackage.dza;
import defpackage.kib;
import defpackage.ri8;

/* JADX INFO: loaded from: classes.dex */
public interface k {
    /* JADX INFO: renamed from: localLookaheadPositionOf-au-aQtc$default, reason: not valid java name */
    static /* synthetic */ long m655localLookaheadPositionOfauaQtc$default(k kVar, ri8 ri8Var, ri8 ri8Var2, long j, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: localLookaheadPositionOf-au-aQtc");
        }
        if ((i & 2) != 0) {
            j = kib.b.m2915getZeroF1C5BW0();
        }
        long j2 = j;
        if ((i & 4) != 0) {
            z = true;
        }
        return kVar.mo240localLookaheadPositionOfauaQtc(ri8Var, ri8Var2, j2, z);
    }

    @dza
    ri8 getLookaheadScopeCoordinates(@dza t.a aVar);

    /* JADX INFO: renamed from: localLookaheadPositionOf-au-aQtc */
    default long mo240localLookaheadPositionOfauaQtc(@dza ri8 ri8Var, @dza ri8 ri8Var2, long j, boolean z) {
        return m.m656localLookaheadPositionOfFgt4K4Q(this, ri8Var, ri8Var2, j, z);
    }

    @dza
    ri8 toLookaheadCoordinates(@dza ri8 ri8Var);
}
