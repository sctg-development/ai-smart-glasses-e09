package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sw2 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillHeight-iLBOSCw, reason: not valid java name */
    public static final float m4437computeFillHeightiLBOSCw(long j, long j2) {
        return v3f.m4815getHeightimpl(j2) / v3f.m4815getHeightimpl(j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillMaxDimension-iLBOSCw, reason: not valid java name */
    public static final float m4438computeFillMaxDimensioniLBOSCw(long j, long j2) {
        return Math.max(m4440computeFillWidthiLBOSCw(j, j2), m4437computeFillHeightiLBOSCw(j, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillMinDimension-iLBOSCw, reason: not valid java name */
    public static final float m4439computeFillMinDimensioniLBOSCw(long j, long j2) {
        return Math.min(m4440computeFillWidthiLBOSCw(j, j2), m4437computeFillHeightiLBOSCw(j, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: computeFillWidth-iLBOSCw, reason: not valid java name */
    public static final float m4440computeFillWidthiLBOSCw(long j, long j2) {
        return v3f.m4818getWidthimpl(j2) / v3f.m4818getWidthimpl(j);
    }
}
