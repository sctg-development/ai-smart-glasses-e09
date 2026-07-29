package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class afc {

    @dza
    public final int[] a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public afc(@dza int[] iArr, int i, int i2, int i3, int i4) {
        this.a = iArr;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
    }

    /* JADX INFO: renamed from: get-WaAFU9c, reason: not valid java name */
    public final long m121getWaAFU9c(@nu7(from = 0) int i, @nu7(from = 0) int i2) {
        return p92.Color(this.a[this.d + (i2 * this.e) + i]);
    }

    @dza
    public final int[] getBuffer() {
        return this.a;
    }

    public final int getBufferOffset() {
        return this.d;
    }

    public final int getHeight() {
        return this.c;
    }

    public final int getStride() {
        return this.e;
    }

    public final int getWidth() {
        return this.b;
    }
}
