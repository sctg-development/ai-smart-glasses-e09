package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface d6f {

    @ddf(parameters = 1)
    public static final class a implements d6f {

        @dza
        public static final a a = new a();
        public static final int b = 0;

        private a() {
        }

        @Override // defpackage.d6f
        public int position(int i, int i2, int i3, int i4, int i5, int i6) {
            return (((i - i3) - i4) / 2) - (i2 / 2);
        }

        @dza
        public String toString() {
            return "Center";
        }
    }

    @ddf(parameters = 1)
    public static final class b implements d6f {

        @dza
        public static final b a = new b();
        public static final int b = 0;

        private b() {
        }

        @Override // defpackage.d6f
        public int position(int i, int i2, int i3, int i4, int i5, int i6) {
            return ((i - i3) - i4) - i2;
        }

        @dza
        public String toString() {
            return "End";
        }
    }

    @ddf(parameters = 1)
    public static final class c implements d6f {

        @dza
        public static final c a = new c();
        public static final int b = 0;

        private c() {
        }

        @Override // defpackage.d6f
        public int position(int i, int i2, int i3, int i4, int i5, int i6) {
            return 0;
        }

        @dza
        public String toString() {
            return "Start";
        }
    }

    int position(int i, int i2, int i3, int i4, int i5, int i6);
}
