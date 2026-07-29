package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface i6 {

    public static final class a {
    }

    static /* synthetic */ long calculateRecommendedTimeoutMillis$default(i6 i6Var, long j, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if (obj == null) {
            return i6Var.calculateRecommendedTimeoutMillis(j, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2, (i & 8) != 0 ? false : z3);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: calculateRecommendedTimeoutMillis");
    }

    long calculateRecommendedTimeoutMillis(long j, boolean z, boolean z2, boolean z3);
}
