package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class g82 {
    public static final int e = 0;
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public g82(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final int getColumnIndex() {
        return this.c;
    }

    public final int getColumnSpan() {
        return this.d;
    }

    public final int getRowIndex() {
        return this.a;
    }

    public final int getRowSpan() {
        return this.b;
    }
}
