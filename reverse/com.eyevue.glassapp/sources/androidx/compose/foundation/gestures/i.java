package androidx.compose.foundation.gestures;

import defpackage.ddf;
import defpackage.dza;
import defpackage.oo3;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    @ddf(parameters = 1)
    public static final class a extends i {
        public static final int d = 0;
        public final float a;
        public final long b;
        public final float c;

        public /* synthetic */ a(float f, long j, float f2, oo3 oo3Var) {
            this(f, j, f2);
        }

        /* JADX INFO: renamed from: getPanChange-F1C5BW0, reason: not valid java name */
        public final long m305getPanChangeF1C5BW0() {
            return this.b;
        }

        public final float getRotationChange() {
            return this.c;
        }

        public final float getZoomChange() {
            return this.a;
        }

        private a(float f, long j, float f2) {
            super(null);
            this.a = f;
            this.b = j;
            this.c = f2;
        }
    }

    @ddf(parameters = 1)
    public static final class b extends i {

        @dza
        public static final b a = new b();
        public static final int b = 0;

        private b() {
            super(null);
        }
    }

    @ddf(parameters = 1)
    public static final class c extends i {

        @dza
        public static final c a = new c();
        public static final int b = 0;

        private c() {
            super(null);
        }
    }

    public /* synthetic */ i(oo3 oo3Var) {
        this();
    }

    private i() {
    }
}
