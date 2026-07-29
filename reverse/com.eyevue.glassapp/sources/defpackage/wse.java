package defpackage;

import android.graphics.Insets;

/* JADX INFO: loaded from: classes.dex */
@smd(30)
public interface wse {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final b b = new b();

        @dza
        public static final d c = new d();

        @dza
        public static final c d = new c();

        @dza
        public static final C0764a e = new C0764a();

        /* JADX INFO: renamed from: wse$a$a, reason: collision with other inner class name */
        public static final class C0764a implements wse {
            @Override // defpackage.wse
            @dza
            public Insets adjustInsets(@dza Insets insets, int i) {
                return Insets.of(insets.left, insets.top, insets.right, i);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo5140consumedOffsetsMKHz9U(long j) {
                return oib.Offset(0.0f, kib.m2900getYimpl(j));
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo5141consumedVelocityQWom1Mo(long j, float f) {
                return lch.Velocity(0.0f, kch.m2581getYimpl(j) + f);
            }

            @Override // defpackage.wse
            public float motionOf(float f, float f2) {
                return -f2;
            }

            @Override // defpackage.wse
            public int valueOf(@dza Insets insets) {
                return insets.bottom;
            }
        }

        public static final class b implements wse {
            @Override // defpackage.wse
            @dza
            public Insets adjustInsets(@dza Insets insets, int i) {
                return Insets.of(i, insets.top, insets.right, insets.bottom);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo5140consumedOffsetsMKHz9U(long j) {
                return oib.Offset(kib.m2899getXimpl(j), 0.0f);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo5141consumedVelocityQWom1Mo(long j, float f) {
                return lch.Velocity(kch.m2580getXimpl(j) - f, 0.0f);
            }

            @Override // defpackage.wse
            public float motionOf(float f, float f2) {
                return f;
            }

            @Override // defpackage.wse
            public int valueOf(@dza Insets insets) {
                return insets.left;
            }
        }

        public static final class c implements wse {
            @Override // defpackage.wse
            @dza
            public Insets adjustInsets(@dza Insets insets, int i) {
                return Insets.of(insets.left, insets.top, i, insets.bottom);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo5140consumedOffsetsMKHz9U(long j) {
                return oib.Offset(kib.m2899getXimpl(j), 0.0f);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo5141consumedVelocityQWom1Mo(long j, float f) {
                return lch.Velocity(kch.m2580getXimpl(j) + f, 0.0f);
            }

            @Override // defpackage.wse
            public float motionOf(float f, float f2) {
                return -f;
            }

            @Override // defpackage.wse
            public int valueOf(@dza Insets insets) {
                return insets.right;
            }
        }

        public static final class d implements wse {
            @Override // defpackage.wse
            @dza
            public Insets adjustInsets(@dza Insets insets, int i) {
                return Insets.of(insets.left, i, insets.right, insets.bottom);
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U */
            public long mo5140consumedOffsetsMKHz9U(long j) {
                return oib.Offset(0.0f, kib.m2900getYimpl(j));
            }

            @Override // defpackage.wse
            /* JADX INFO: renamed from: consumedVelocity-QWom1Mo */
            public long mo5141consumedVelocityQWom1Mo(long j, float f) {
                return lch.Velocity(0.0f, kch.m2581getYimpl(j) - f);
            }

            @Override // defpackage.wse
            public float motionOf(float f, float f2) {
                return f2;
            }

            @Override // defpackage.wse
            public int valueOf(@dza Insets insets) {
                return insets.top;
            }
        }

        private a() {
        }

        @dza
        /* JADX INFO: renamed from: chooseCalculator-ni1skBw, reason: not valid java name */
        public final wse m5142chooseCalculatorni1skBw(int i, @dza ti8 ti8Var) {
            xvh.a aVar = xvh.b;
            if (xvh.m5257equalsimpl0(i, aVar.m5271getLeftJoeWqyM())) {
                return b;
            }
            if (xvh.m5257equalsimpl0(i, aVar.m5274getTopJoeWqyM())) {
                return c;
            }
            if (xvh.m5257equalsimpl0(i, aVar.m5272getRightJoeWqyM())) {
                return d;
            }
            if (xvh.m5257equalsimpl0(i, aVar.m5268getBottomJoeWqyM())) {
                return e;
            }
            if (xvh.m5257equalsimpl0(i, aVar.m5273getStartJoeWqyM())) {
                return ti8Var == ti8.Ltr ? b : d;
            }
            if (xvh.m5257equalsimpl0(i, aVar.m5269getEndJoeWqyM())) {
                return ti8Var == ti8.Ltr ? d : b;
            }
            throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed");
        }
    }

    @dza
    Insets adjustInsets(@dza Insets insets, int i);

    /* JADX INFO: renamed from: consumedOffsets-MK-Hz9U, reason: not valid java name */
    long mo5140consumedOffsetsMKHz9U(long j);

    /* JADX INFO: renamed from: consumedVelocity-QWom1Mo, reason: not valid java name */
    long mo5141consumedVelocityQWom1Mo(long j, float f);

    default float hideMotion(float f, float f2) {
        return y6d.coerceAtMost(motionOf(f, f2), 0.0f);
    }

    float motionOf(float f, float f2);

    default float showMotion(float f, float f2) {
        return y6d.coerceAtLeast(motionOf(f, f2), 0.0f);
    }

    int valueOf(@dza Insets insets);
}
