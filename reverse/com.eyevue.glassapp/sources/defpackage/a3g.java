package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public interface a3g {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final a3g b;

        static {
            int i = 0;
            b = new b(i, i, 3, null);
        }

        private a() {
        }

        @dza
        public final a3g getDefault() {
            return b;
        }
    }

    @bk7
    public static final class b implements a3g {
        public static final int d = 0;
        public final int b;
        public final int c;

        /* JADX WARN: Illegal instructions before constructor call */
        public b() {
            int i = 0;
            this(i, i, 3, null);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || b.class != obj.getClass()) {
                return false;
            }
            b bVar = (b) obj;
            return this.b == bVar.b && this.c == bVar.c;
        }

        public final int getMaxHeightInLines() {
            return this.c;
        }

        public final int getMinHeightInLines() {
            return this.b;
        }

        public int hashCode() {
            return (this.b * 31) + this.c;
        }

        @dza
        public String toString() {
            return "MultiLine(minHeightInLines=" + this.b + ", maxHeightInLines=" + this.c + ')';
        }

        public b(int i, int i2) {
            this.b = i;
            this.c = i2;
            if (1 > i || i > i2) {
                throw new IllegalArgumentException(("Expected 1 ≤ minHeightInLines ≤ maxHeightInLines, were " + i + ", " + i2).toString());
            }
        }

        public /* synthetic */ b(int i, int i2, int i3, oo3 oo3Var) {
            this((i3 & 1) != 0 ? 1 : i, (i3 & 2) != 0 ? Integer.MAX_VALUE : i2);
        }
    }

    @ddf(parameters = 1)
    public static final class c implements a3g {

        @dza
        public static final c b = new c();
        public static final int c = 0;

        private c() {
        }

        @dza
        public String toString() {
            return "TextFieldLineLimits.SingleLine";
        }
    }
}
