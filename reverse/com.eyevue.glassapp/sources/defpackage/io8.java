package defpackage;

import androidx.compose.foundation.lazy.layout.b;
import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class io8 implements hn8<go8> {
    public static final int d = 0;

    @dza
    public final zn8 a;

    @dza
    public final en8 b;
    public final long c;

    @u55
    public /* synthetic */ io8(long j, boolean z, zn8 zn8Var, en8 en8Var, oo3 oo3Var) {
        this(j, z, zn8Var, en8Var);
    }

    /* JADX INFO: renamed from: getAndMeasure-0kLqBqw$default, reason: not valid java name */
    public static /* synthetic */ go8 m2299getAndMeasure0kLqBqw$default(io8 io8Var, int i, long j, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAndMeasure-0kLqBqw");
        }
        if ((i2 & 2) != 0) {
            j = io8Var.c;
        }
        return io8Var.m2300getAndMeasure0kLqBqw(i, j);
    }

    @dza
    /* JADX INFO: renamed from: createItem-X9ElhV4 */
    public abstract go8 mo1046createItemX9ElhV4(int i, @dza Object obj, @k1b Object obj2, @dza List<? extends t> list, long j);

    @dza
    /* JADX INFO: renamed from: getAndMeasure-0kLqBqw, reason: not valid java name */
    public final go8 m2300getAndMeasure0kLqBqw(int i, long j) {
        return mo1046createItemX9ElhV4(i, this.a.getKey(i), this.a.getContentType(i), this.b.mo1715measure0kLqBqw(i, j), j);
    }

    /* JADX INFO: renamed from: getChildConstraints-msEJaDk, reason: not valid java name */
    public final long m2301getChildConstraintsmsEJaDk() {
        return this.c;
    }

    @dza
    public final b getKeyIndexMap() {
        return this.a.getKeyIndexMap();
    }

    private io8(long j, boolean z, zn8 zn8Var, en8 en8Var) {
        this.a = zn8Var;
        this.b = en8Var;
        this.c = nu2.Constraints$default(0, z ? ku2.m2962getMaxWidthimpl(j) : Integer.MAX_VALUE, 0, z ? Integer.MAX_VALUE : ku2.m2961getMaxHeightimpl(j), 5, null);
    }

    @Override // defpackage.hn8
    @dza
    /* JADX INFO: renamed from: getAndMeasure--hBUhpc */
    public go8 mo2217getAndMeasurehBUhpc(int i, int i2, int i3, long j) {
        return m2300getAndMeasure0kLqBqw(i, j);
    }
}
