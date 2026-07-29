package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class wq5 implements ysh {
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public wq5(int i, int i2, int i3, int i4) {
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wq5)) {
            return false;
        }
        wq5 wq5Var = (wq5) obj;
        return this.b == wq5Var.b && this.c == wq5Var.c && this.d == wq5Var.d && this.e == wq5Var.e;
    }

    @Override // defpackage.ysh
    public int getBottom(@dza cz3 cz3Var) {
        return this.e;
    }

    @Override // defpackage.ysh
    public int getLeft(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return this.b;
    }

    @Override // defpackage.ysh
    public int getRight(@dza cz3 cz3Var, @dza ti8 ti8Var) {
        return this.d;
    }

    @Override // defpackage.ysh
    public int getTop(@dza cz3 cz3Var) {
        return this.c;
    }

    public int hashCode() {
        return (((((this.b * 31) + this.c) * 31) + this.d) * 31) + this.e;
    }

    @dza
    public String toString() {
        return "Insets(left=" + this.b + ", top=" + this.c + ", right=" + this.d + ", bottom=" + this.e + ')';
    }
}
