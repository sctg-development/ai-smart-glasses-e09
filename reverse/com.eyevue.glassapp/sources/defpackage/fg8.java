package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@nxe(version = "1.1")
public final class fg8 implements Comparable<fg8> {
    public static final int f = 255;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    @dza
    public static final a e = new a(null);

    @dza
    @cb8
    public static final fg8 m = gg8.get();

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public fg8(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = versionOf(i, i2, i3);
    }

    private final int versionOf(int i, int i2, int i3) {
        if (i >= 0 && i < 256 && i2 >= 0 && i2 < 256 && i3 >= 0 && i3 < 256) {
            return (i << 16) + (i2 << 8) + i3;
        }
        throw new IllegalArgumentException(("Version components are out of range: " + i + jo7.c + i2 + jo7.c + i3).toString());
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        fg8 fg8Var = obj instanceof fg8 ? (fg8) obj : null;
        return fg8Var != null && this.d == fg8Var.d;
    }

    public final int getMajor() {
        return this.a;
    }

    public final int getMinor() {
        return this.b;
    }

    public final int getPatch() {
        return this.c;
    }

    public int hashCode() {
        return this.d;
    }

    public final boolean isAtLeast(int i, int i2) {
        int i3 = this.a;
        return i3 > i || (i3 == i && this.b >= i2);
    }

    @dza
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append(jo7.c);
        sb.append(this.b);
        sb.append(jo7.c);
        sb.append(this.c);
        return sb.toString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@dza fg8 fg8Var) {
        t08.checkNotNullParameter(fg8Var, "other");
        return this.d - fg8Var.d;
    }

    public fg8(int i, int i2) {
        this(i, i2, 0);
    }

    public final boolean isAtLeast(int i, int i2, int i3) {
        int i4;
        int i5 = this.a;
        return i5 > i || (i5 == i && ((i4 = this.b) > i2 || (i4 == i2 && this.c >= i3)));
    }
}
