package androidx.compose.animation;

import defpackage.ah8;
import defpackage.bk7;
import defpackage.db8;
import defpackage.dl5;
import defpackage.dza;
import defpackage.g4f;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.hog;
import defpackage.k1b;
import defpackage.lkh;
import defpackage.ny;
import defpackage.om;
import defpackage.oo3;
import defpackage.uw2;

/* JADX INFO: loaded from: classes.dex */
public interface c<S> extends hog.b<S> {

    @db8
    @bk7
    public static final class a {

        @dza
        public static final C0029a b = new C0029a(null);
        public static final int c = m194constructorimpl(0);
        public static final int d = m194constructorimpl(1);
        public static final int e = m194constructorimpl(2);
        public static final int f = m194constructorimpl(3);
        public static final int g = m194constructorimpl(4);
        public static final int h = m194constructorimpl(5);
        public final int a;

        /* JADX INFO: renamed from: androidx.compose.animation.c$a$a, reason: collision with other inner class name */
        public static final class C0029a {
            public /* synthetic */ C0029a(oo3 oo3Var) {
                this();
            }

            /* JADX INFO: renamed from: getDown-DKzdypw, reason: not valid java name */
            public final int m200getDownDKzdypw() {
                return a.f;
            }

            /* JADX INFO: renamed from: getEnd-DKzdypw, reason: not valid java name */
            public final int m201getEndDKzdypw() {
                return a.h;
            }

            /* JADX INFO: renamed from: getLeft-DKzdypw, reason: not valid java name */
            public final int m202getLeftDKzdypw() {
                return a.c;
            }

            /* JADX INFO: renamed from: getRight-DKzdypw, reason: not valid java name */
            public final int m203getRightDKzdypw() {
                return a.d;
            }

            /* JADX INFO: renamed from: getStart-DKzdypw, reason: not valid java name */
            public final int m204getStartDKzdypw() {
                return a.g;
            }

            /* JADX INFO: renamed from: getUp-DKzdypw, reason: not valid java name */
            public final int m205getUpDKzdypw() {
                return a.e;
            }

            private C0029a() {
            }
        }

        private /* synthetic */ a(int i) {
            this.a = i;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ a m193boximpl(int i) {
            return new a(i);
        }

        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static int m194constructorimpl(int i) {
            return i;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m195equalsimpl(int i, Object obj) {
            return (obj instanceof a) && i == ((a) obj).m199unboximpl();
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m196equalsimpl0(int i, int i2) {
            return i == i2;
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m197hashCodeimpl(int i) {
            return Integer.hashCode(i);
        }

        @dza
        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m198toStringimpl(int i) {
            if (m196equalsimpl0(i, c)) {
                return "Left";
            }
            if (m196equalsimpl0(i, d)) {
                return "Right";
            }
            if (m196equalsimpl0(i, e)) {
                return "Up";
            }
            if (m196equalsimpl0(i, f)) {
                return "Down";
            }
            if (m196equalsimpl0(i, g)) {
                return "Start";
            }
            return m196equalsimpl0(i, h) ? "End" : "Invalid";
        }

        public boolean equals(Object obj) {
            return m195equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m197hashCodeimpl(this.a);
        }

        @dza
        public String toString() {
            return m198toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ int m199unboximpl() {
            return this.a;
        }
    }

    public static final class b extends ah8 implements gm6<Integer, Integer> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.c$c, reason: collision with other inner class name */
    public static final class C0030c extends ah8 implements gm6<Integer, Integer> {
        public static final C0030c a = new C0030c();

        public C0030c() {
            super(1);
        }

        @dza
        public final Integer invoke(int i) {
            return Integer.valueOf(i);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: slideIntoContainer-mOhB8PU$default, reason: not valid java name */
    static /* synthetic */ g m189slideIntoContainermOhB8PU$default(c cVar, int i, dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideIntoContainer-mOhB8PU");
        }
        if ((i2 & 2) != 0) {
            dl5Var = ny.spring$default(0.0f, 0.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 3, null);
        }
        if ((i2 & 4) != 0) {
            gm6Var = b.a;
        }
        return cVar.mo191slideIntoContainermOhB8PU(i, dl5Var, gm6Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: slideOutOfContainer-mOhB8PU$default, reason: not valid java name */
    static /* synthetic */ h m190slideOutOfContainermOhB8PU$default(c cVar, int i, dl5 dl5Var, gm6 gm6Var, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: slideOutOfContainer-mOhB8PU");
        }
        if ((i2 & 2) != 0) {
            dl5Var = ny.spring$default(0.0f, 0.0f, gu7.m2070boximpl(lkh.getVisibilityThreshold(gu7.b)), 3, null);
        }
        if ((i2 & 4) != 0) {
            gm6Var = C0030c.a;
        }
        return cVar.mo192slideOutOfContainermOhB8PU(i, dl5Var, gm6Var);
    }

    @dza
    om getContentAlignment();

    @dza
    default h getKeepUntilTransitionsFinished(@dza h.a aVar) {
        return aVar.getKeepUntilTransitionsFinished$animation_release();
    }

    @dza
    /* JADX INFO: renamed from: slideIntoContainer-mOhB8PU, reason: not valid java name */
    g mo191slideIntoContainermOhB8PU(int i, @dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var);

    @dza
    /* JADX INFO: renamed from: slideOutOfContainer-mOhB8PU, reason: not valid java name */
    h mo192slideOutOfContainermOhB8PU(int i, @dza dl5<gu7> dl5Var, @dza gm6<? super Integer, Integer> gm6Var);

    @dza
    uw2 using(@dza uw2 uw2Var, @k1b g4f g4fVar);
}
