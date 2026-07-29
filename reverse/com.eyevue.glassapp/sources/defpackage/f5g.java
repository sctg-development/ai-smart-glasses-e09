package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class f5g {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: coerceIn-3MmeM6k, reason: not valid java name */
    public static final long m1767coerceIn3MmeM6k(long j, ocd ocdVar) {
        float right;
        float bottom;
        if (kib.m2899getXimpl(j) < ocdVar.getLeft()) {
            right = ocdVar.getLeft();
        } else {
            right = kib.m2899getXimpl(j) > ocdVar.getRight() ? ocdVar.getRight() : kib.m2899getXimpl(j);
        }
        if (kib.m2900getYimpl(j) < ocdVar.getTop()) {
            bottom = ocdVar.getTop();
        } else {
            bottom = kib.m2900getYimpl(j) > ocdVar.getBottom() ? ocdVar.getBottom() : kib.m2900getYimpl(j);
        }
        return oib.Offset(right, bottom);
    }
}
