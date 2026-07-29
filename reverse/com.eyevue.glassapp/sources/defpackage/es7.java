package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class es7 {
    public static final int e = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public es7(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof es7)) {
            return false;
        }
        es7 es7Var = (es7) obj;
        return this.a == es7Var.a && this.b == es7Var.b && this.c == es7Var.c && this.d == es7Var.d;
    }

    public final int getBottom() {
        return this.d;
    }

    public final int getLeft() {
        return this.a;
    }

    public final int getRight() {
        return this.c;
    }

    public final int getTop() {
        return this.b;
    }

    public int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    @dza
    public String toString() {
        return "InsetsValues(left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + ')';
    }
}
