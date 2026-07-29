package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class tbe {
    public static final int g = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public tbe(int i, int i2, int i3, int i4, int i5, int i6) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
    }

    public static /* synthetic */ tbe copy$default(tbe tbeVar, int i, int i2, int i3, int i4, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = tbeVar.a;
        }
        if ((i7 & 2) != 0) {
            i2 = tbeVar.b;
        }
        int i8 = i2;
        if ((i7 & 4) != 0) {
            i3 = tbeVar.c;
        }
        int i9 = i3;
        if ((i7 & 8) != 0) {
            i4 = tbeVar.d;
        }
        int i10 = i4;
        if ((i7 & 16) != 0) {
            i5 = tbeVar.e;
        }
        int i11 = i5;
        if ((i7 & 32) != 0) {
            i6 = tbeVar.f;
        }
        return tbeVar.copy(i, i8, i9, i10, i11, i6);
    }

    public final int component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    public final int component3() {
        return this.c;
    }

    public final int component4() {
        return this.d;
    }

    public final int component5() {
        return this.e;
    }

    public final int component6() {
        return this.f;
    }

    @dza
    public final tbe copy(int i, int i2, int i3, int i4, int i5, int i6) {
        return new tbe(i, i2, i3, i4, i5, i6);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tbe)) {
            return false;
        }
        tbe tbeVar = (tbe) obj;
        return this.a == tbeVar.a && this.b == tbeVar.b && this.c == tbeVar.c && this.d == tbeVar.d && this.e == tbeVar.e && this.f == tbeVar.f;
    }

    public final int getBottom() {
        return this.f;
    }

    public final int getEndOffset() {
        return this.b;
    }

    public final int getLeft() {
        return this.c;
    }

    public final int getRight() {
        return this.e;
    }

    public final int getStartOffset() {
        return this.a;
    }

    public final int getTop() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Integer.hashCode(this.c)) * 31) + Integer.hashCode(this.d)) * 31) + Integer.hashCode(this.e)) * 31) + Integer.hashCode(this.f);
    }

    @dza
    public String toString() {
        return "Segment(startOffset=" + this.a + ", endOffset=" + this.b + ", left=" + this.c + ", top=" + this.d + ", right=" + this.e + ", bottom=" + this.f + ')';
    }
}
