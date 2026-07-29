package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface ota {

    public static final class a {
        @Deprecated
        @k1b
        /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
        public static Object m3809onPostFlingRZ2iAVY(@dza ota otaVar, long j, long j2, @dza uy2<? super kch> uy2Var) {
            return ota.super.mo1923onPostFlingRZ2iAVY(j, j2, uy2Var);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
        public static long m3810onPostScrollDzOQY0M(@dza ota otaVar, long j, long j2, int i) {
            return ota.super.mo1924onPostScrollDzOQY0M(j, j2, i);
        }

        @Deprecated
        @k1b
        /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
        public static Object m3811onPreFlingQWom1Mo(@dza ota otaVar, long j, @dza uy2<? super kch> uy2Var) {
            return ota.super.mo3807onPreFlingQWom1Mo(j, uy2Var);
        }

        @Deprecated
        /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
        public static long m3812onPreScrollOzD1aCk(@dza ota otaVar, long j, int i) {
            return ota.super.mo3808onPreScrollOzD1aCk(j, i);
        }
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m3805onPostFlingRZ2iAVY$suspendImpl(ota otaVar, long j, long j2, uy2<? super kch> uy2Var) {
        return kch.m2571boximpl(kch.b.m2591getZero9UxMQ8M());
    }

    /* JADX INFO: renamed from: onPreFling-QWom1Mo$suspendImpl, reason: not valid java name */
    static /* synthetic */ Object m3806onPreFlingQWom1Mo$suspendImpl(ota otaVar, long j, uy2<? super kch> uy2Var) {
        return kch.m2571boximpl(kch.b.m2591getZero9UxMQ8M());
    }

    @k1b
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY */
    default Object mo1923onPostFlingRZ2iAVY(long j, long j2, @dza uy2<? super kch> uy2Var) {
        return m3805onPostFlingRZ2iAVY$suspendImpl(this, j, j2, uy2Var);
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M */
    default long mo1924onPostScrollDzOQY0M(long j, long j2, int i) {
        return kib.b.m2915getZeroF1C5BW0();
    }

    @k1b
    /* JADX INFO: renamed from: onPreFling-QWom1Mo, reason: not valid java name */
    default Object mo3807onPreFlingQWom1Mo(long j, @dza uy2<? super kch> uy2Var) {
        return m3806onPreFlingQWom1Mo$suspendImpl(this, j, uy2Var);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    default long mo3808onPreScrollOzD1aCk(long j, int i) {
        return kib.b.m2915getZeroF1C5BW0();
    }
}
