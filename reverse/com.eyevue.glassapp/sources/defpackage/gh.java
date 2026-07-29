package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class gh {

    @dza
    public static final d b = new d(null);

    @dza
    public static final gh c = new a(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f});

    @dza
    public static final gh d = new c(new float[]{0.40024f, -0.2263f, 0.0f, 0.7076f, 1.16532f, 0.0f, -0.08081f, 0.0457f, 0.91822f});

    @dza
    public static final gh e = new b(new float[]{0.7328f, -0.7036f, 0.003f, 0.4296f, 1.6975f, 0.0136f, -0.1624f, 0.0061f, 0.9834f});

    @dza
    public final float[] a;

    public static final class a extends gh {
        public a(float[] fArr) {
            super(fArr, null);
        }

        @dza
        public String toString() {
            return "Bradford";
        }
    }

    public static final class b extends gh {
        public b(float[] fArr) {
            super(fArr, null);
        }

        @dza
        public String toString() {
            return "Ciecat02";
        }
    }

    public static final class c extends gh {
        public c(float[] fArr) {
            super(fArr, null);
        }

        @dza
        public String toString() {
            return "VonKries";
        }
    }

    public static final class d {
        public /* synthetic */ d(oo3 oo3Var) {
            this();
        }

        @dza
        public final gh getBradford() {
            return gh.c;
        }

        @dza
        public final gh getCiecat02() {
            return gh.e;
        }

        @dza
        public final gh getVonKries() {
            return gh.d;
        }

        private d() {
        }
    }

    public /* synthetic */ gh(float[] fArr, oo3 oo3Var) {
        this(fArr);
    }

    @dza
    public final float[] getTransform$ui_graphics_release() {
        return this.a;
    }

    private gh(float[] fArr) {
        this.a = fArr;
    }
}
