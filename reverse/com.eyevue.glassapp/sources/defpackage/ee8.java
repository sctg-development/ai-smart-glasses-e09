package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ee8 {
    public static final int f = 8;
    public final int a;

    @k1b
    public final Object b;
    public final int c;
    public final int d;
    public final int e;

    public ee8(int i, @k1b Object obj, int i2, int i3, int i4) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    public final int getIndex() {
        return this.e;
    }

    public final int getKey() {
        return this.a;
    }

    public final int getLocation() {
        return this.c;
    }

    public final int getNodes() {
        return this.d;
    }

    @k1b
    public final Object getObjectKey() {
        return this.b;
    }
}
