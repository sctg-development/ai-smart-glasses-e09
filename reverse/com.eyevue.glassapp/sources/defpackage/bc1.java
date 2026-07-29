package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
@u55
public interface bc1 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final my<Float> b = ny.spring$default(0.0f, 0.0f, null, 7, null);

        @dza
        public static final bc1 c = new C0200a();

        /* JADX INFO: renamed from: bc1$a$a, reason: collision with other inner class name */
        public static final class C0200a implements bc1 {
        }

        private a() {
        }

        public final float defaultCalculateScrollDistance$foundation_release(float f, float f2, float f3) {
            float f4 = f2 + f;
            if ((f >= 0.0f && f4 <= f3) || (f < 0.0f && f4 > f3)) {
                return 0.0f;
            }
            float f5 = f4 - f3;
            return Math.abs(f) < Math.abs(f5) ? f : f5;
        }

        @dza
        public final bc1 getDefaultBringIntoViewSpec$foundation_release() {
            return c;
        }

        @dza
        public final my<Float> getDefaultScrollAnimationSpec() {
            return b;
        }
    }

    default float calculateScrollDistance(float f, float f2, float f3) {
        return a.defaultCalculateScrollDistance$foundation_release(f, f2, f3);
    }

    @dza
    default my<Float> getScrollAnimationSpec() {
        return a.getDefaultScrollAnimationSpec();
    }
}
