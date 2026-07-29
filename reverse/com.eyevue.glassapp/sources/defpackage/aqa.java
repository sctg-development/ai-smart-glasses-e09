package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMutableRect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n1#1,102:1\n40#1,5:103\n*S KotlinDebug\n*F\n+ 1 MutableRect.kt\nandroidx/compose/ui/geometry/MutableRect\n*L\n51#1:103,5\n*E\n"})
public final class aqa {
    public static final int e = 8;
    public float a;
    public float b;
    public float c;
    public float d;

    public aqa(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    /* JADX INFO: renamed from: contains-k-4lQ0M, reason: not valid java name */
    public final boolean m762containsk4lQ0M(long j) {
        return kib.m2899getXimpl(j) >= this.a && kib.m2899getXimpl(j) < this.c && kib.m2900getYimpl(j) >= this.b && kib.m2900getYimpl(j) < this.d;
    }

    public final float getBottom() {
        return this.d;
    }

    public final float getHeight() {
        return getBottom() - getTop();
    }

    public final float getLeft() {
        return this.a;
    }

    public final float getRight() {
        return this.c;
    }

    /* JADX INFO: renamed from: getSize-NH-jbRc, reason: not valid java name */
    public final long m763getSizeNHjbRc() {
        return c4f.Size(getRight() - getLeft(), getBottom() - getTop());
    }

    public final float getTop() {
        return this.b;
    }

    public final float getWidth() {
        return getRight() - getLeft();
    }

    @edf
    public final void intersect(float f, float f2, float f3, float f4) {
        this.a = Math.max(f, this.a);
        this.b = Math.max(f2, this.b);
        this.c = Math.min(f3, this.c);
        this.d = Math.min(f4, this.d);
    }

    public final boolean isEmpty() {
        return this.a >= this.c || this.b >= this.d;
    }

    public final void set(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final void setBottom(float f) {
        this.d = f;
    }

    public final void setLeft(float f) {
        this.a = f;
    }

    public final void setRight(float f) {
        this.c = f;
    }

    public final void setTop(float f) {
        this.b = f;
    }

    @dza
    public String toString() {
        return "MutableRect(" + xq6.toStringAsFixed(this.a, 1) + ", " + xq6.toStringAsFixed(this.b, 1) + ", " + xq6.toStringAsFixed(this.c, 1) + ", " + xq6.toStringAsFixed(this.d, 1) + ')';
    }
}
