package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface rw2 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final rw2 b = new C0632a();

        @dza
        public static final rw2 c = new e();

        @dza
        public static final rw2 d = new c();

        @dza
        public static final rw2 e = new d();

        @dza
        public static final rw2 f = new f();

        @dza
        public static final cr5 g = new cr5(1.0f);

        @dza
        public static final rw2 h = new b();

        /* JADX INFO: renamed from: rw2$a$a, reason: collision with other inner class name */
        public static final class C0632a implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                float fM4438computeFillMaxDimensioniLBOSCw = sw2.m4438computeFillMaxDimensioniLBOSCw(j, j2);
                return b4e.ScaleFactor(fM4438computeFillMaxDimensioniLBOSCw, fM4438computeFillMaxDimensioniLBOSCw);
            }
        }

        public static final class b implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                return b4e.ScaleFactor(sw2.m4440computeFillWidthiLBOSCw(j, j2), sw2.m4437computeFillHeightiLBOSCw(j, j2));
            }
        }

        public static final class c implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                float fM4437computeFillHeightiLBOSCw = sw2.m4437computeFillHeightiLBOSCw(j, j2);
                return b4e.ScaleFactor(fM4437computeFillHeightiLBOSCw, fM4437computeFillHeightiLBOSCw);
            }
        }

        public static final class d implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                float fM4440computeFillWidthiLBOSCw = sw2.m4440computeFillWidthiLBOSCw(j, j2);
                return b4e.ScaleFactor(fM4440computeFillWidthiLBOSCw, fM4440computeFillWidthiLBOSCw);
            }
        }

        public static final class e implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                float fM4439computeFillMinDimensioniLBOSCw = sw2.m4439computeFillMinDimensioniLBOSCw(j, j2);
                return b4e.ScaleFactor(fM4439computeFillMinDimensioniLBOSCw, fM4439computeFillMinDimensioniLBOSCw);
            }
        }

        public static final class f implements rw2 {
            @Override // defpackage.rw2
            /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
            public long mo1085computeScaleFactorH7hwNQA(long j, long j2) {
                if (v3f.m4818getWidthimpl(j) <= v3f.m4818getWidthimpl(j2) && v3f.m4815getHeightimpl(j) <= v3f.m4815getHeightimpl(j2)) {
                    return b4e.ScaleFactor(1.0f, 1.0f);
                }
                float fM4439computeFillMinDimensioniLBOSCw = sw2.m4439computeFillMinDimensioniLBOSCw(j, j2);
                return b4e.ScaleFactor(fM4439computeFillMinDimensioniLBOSCw, fM4439computeFillMinDimensioniLBOSCw);
            }
        }

        private a() {
        }

        @edf
        public static /* synthetic */ void getCrop$annotations() {
        }

        @edf
        public static /* synthetic */ void getFillBounds$annotations() {
        }

        @edf
        public static /* synthetic */ void getFillHeight$annotations() {
        }

        @edf
        public static /* synthetic */ void getFillWidth$annotations() {
        }

        @edf
        public static /* synthetic */ void getFit$annotations() {
        }

        @edf
        public static /* synthetic */ void getInside$annotations() {
        }

        @edf
        public static /* synthetic */ void getNone$annotations() {
        }

        @dza
        public final rw2 getCrop() {
            return b;
        }

        @dza
        public final rw2 getFillBounds() {
            return h;
        }

        @dza
        public final rw2 getFillHeight() {
            return d;
        }

        @dza
        public final rw2 getFillWidth() {
            return e;
        }

        @dza
        public final rw2 getFit() {
            return c;
        }

        @dza
        public final rw2 getInside() {
            return f;
        }

        @dza
        public final cr5 getNone() {
            return g;
        }
    }

    /* JADX INFO: renamed from: computeScaleFactor-H7hwNQA */
    long mo1085computeScaleFactorH7hwNQA(long j, long j2);
}
