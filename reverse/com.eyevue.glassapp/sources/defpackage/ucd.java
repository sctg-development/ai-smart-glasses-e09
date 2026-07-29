package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ucd {
    @dza
    @edf
    /* JADX INFO: renamed from: Rect-0a9Yr6o, reason: not valid java name */
    public static final ocd m4649Rect0a9Yr6o(long j, long j2) {
        return new ocd(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j2), kib.m2900getYimpl(j2));
    }

    @dza
    @edf
    /* JADX INFO: renamed from: Rect-3MmeM6k, reason: not valid java name */
    public static final ocd m4650Rect3MmeM6k(long j, float f) {
        return new ocd(kib.m2899getXimpl(j) - f, kib.m2900getYimpl(j) - f, kib.m2899getXimpl(j) + f, kib.m2900getYimpl(j) + f);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: Rect-tz77jQw, reason: not valid java name */
    public static final ocd m4651Recttz77jQw(long j, long j2) {
        return new ocd(kib.m2899getXimpl(j), kib.m2900getYimpl(j), kib.m2899getXimpl(j) + v3f.m4818getWidthimpl(j2), kib.m2900getYimpl(j) + v3f.m4815getHeightimpl(j2));
    }

    @dza
    @edf
    public static final ocd lerp(@dza ocd ocdVar, @dza ocd ocdVar2, float f) {
        return new ocd(cq9.lerp(ocdVar.getLeft(), ocdVar2.getLeft(), f), cq9.lerp(ocdVar.getTop(), ocdVar2.getTop(), f), cq9.lerp(ocdVar.getRight(), ocdVar2.getRight(), f), cq9.lerp(ocdVar.getBottom(), ocdVar2.getBottom(), f));
    }
}
