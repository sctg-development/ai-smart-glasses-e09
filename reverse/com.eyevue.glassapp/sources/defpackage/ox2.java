package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ox2 implements enc {
    public static final int b = 0;
    public final long a;

    public /* synthetic */ ox2(long j, oo3 oo3Var) {
        this(j);
    }

    @Override // defpackage.enc
    /* JADX INFO: renamed from: calculatePosition-llwVHH4 */
    public long mo1716calculatePositionllwVHH4(@dza ru7 ru7Var, long j, @dza ti8 ti8Var, long j2) {
        return hu7.IntOffset(px2.alignPopupAxis(ru7Var.getLeft() + gu7.m2079getXimpl(this.a), xu7.m5248getWidthimpl(j2), xu7.m5248getWidthimpl(j), ti8Var == ti8.Ltr), px2.alignPopupAxis$default(ru7Var.getTop() + gu7.m2080getYimpl(this.a), xu7.m5247getHeightimpl(j2), xu7.m5247getHeightimpl(j), false, 8, null));
    }

    private ox2(long j) {
        this.a = j;
    }
}
