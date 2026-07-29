package defpackage;

/* JADX INFO: loaded from: classes.dex */
public enum bee {
    Vertical { // from class: bee.b
        @Override // defpackage.bee
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo883compare3MmeM6k$foundation_release(long j, @dza ocd ocdVar) {
            if (zde.m5610containsInclusiveUv8p0NA(ocdVar, j)) {
                return 0;
            }
            if (kib.m2900getYimpl(j) < ocdVar.getTop()) {
                return -1;
            }
            return (kib.m2899getXimpl(j) >= ocdVar.getLeft() || kib.m2900getYimpl(j) >= ocdVar.getBottom()) ? 1 : -1;
        }
    },
    Horizontal { // from class: bee.a
        @Override // defpackage.bee
        /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release */
        public int mo883compare3MmeM6k$foundation_release(long j, @dza ocd ocdVar) {
            if (zde.m5610containsInclusiveUv8p0NA(ocdVar, j)) {
                return 0;
            }
            if (kib.m2899getXimpl(j) < ocdVar.getLeft()) {
                return -1;
            }
            return (kib.m2900getYimpl(j) >= ocdVar.getTop() || kib.m2899getXimpl(j) >= ocdVar.getRight()) ? 1 : -1;
        }
    };

    /* synthetic */ bee(oo3 oo3Var) {
        this();
    }

    /* JADX INFO: renamed from: containsInclusive-Uv8p0NA, reason: not valid java name */
    private final boolean m882containsInclusiveUv8p0NA(ocd ocdVar, long j) {
        float left = ocdVar.getLeft();
        float right = ocdVar.getRight();
        float fM2899getXimpl = kib.m2899getXimpl(j);
        if (left <= fM2899getXimpl && fM2899getXimpl <= right) {
            float top = ocdVar.getTop();
            float bottom = ocdVar.getBottom();
            float fM2900getYimpl = kib.m2900getYimpl(j);
            if (top <= fM2900getYimpl && fM2900getYimpl <= bottom) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: compare-3MmeM6k$foundation_release, reason: not valid java name */
    public abstract int mo883compare3MmeM6k$foundation_release(long j, @dza ocd ocdVar);

    /* JADX INFO: renamed from: isSelected-2x9bVx0$foundation_release, reason: not valid java name */
    public final boolean m884isSelected2x9bVx0$foundation_release(@dza ocd ocdVar, long j, long j2) {
        if (m882containsInclusiveUv8p0NA(ocdVar, j) || m882containsInclusiveUv8p0NA(ocdVar, j2)) {
            return true;
        }
        return (mo883compare3MmeM6k$foundation_release(j, ocdVar) > 0) ^ (mo883compare3MmeM6k$foundation_release(j2, ocdVar) > 0);
    }
}
