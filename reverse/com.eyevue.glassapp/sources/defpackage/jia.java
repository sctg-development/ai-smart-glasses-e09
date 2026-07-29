package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.3")
public final class jia implements nbg.c {

    @dza
    public static final jia b = new jia();
    public static final long c = System.nanoTime();

    private jia() {
    }

    private final long read() {
        return System.nanoTime() - c;
    }

    /* JADX INFO: renamed from: adjustReading-6QKq23U, reason: not valid java name */
    public final long m2470adjustReading6QKq23U(long j, long j2) {
        return nbg.b.a.m3370constructorimpl(m89.m3224saturatingAddNuflL3o(j, nl4.NANOSECONDS, j2));
    }

    /* JADX INFO: renamed from: differenceBetween-fRLX17w, reason: not valid java name */
    public final long m2471differenceBetweenfRLX17w(long j, long j2) {
        return m89.saturatingOriginsDiff(j, j2, nl4.NANOSECONDS);
    }

    /* JADX INFO: renamed from: elapsedFrom-6eNON_k, reason: not valid java name */
    public final long m2472elapsedFrom6eNON_k(long j) {
        return m89.saturatingDiff(read(), j, nl4.NANOSECONDS);
    }

    @Override // nbg.c, defpackage.nbg
    public /* bridge */ /* synthetic */ cd2 markNow() {
        return nbg.b.a.m3367boximpl(m2473markNowz9LOYto());
    }

    /* JADX INFO: renamed from: markNow-z9LOYto, reason: not valid java name */
    public long m2473markNowz9LOYto() {
        return nbg.b.a.m3370constructorimpl(read());
    }

    @dza
    public String toString() {
        return "TimeSource(System.nanoTime())";
    }

    @Override // defpackage.nbg
    public /* bridge */ /* synthetic */ xag markNow() {
        return nbg.b.a.m3367boximpl(m2473markNowz9LOYto());
    }
}
