package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,159:1\n26#2:160\n26#2:161\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainter\n*L\n98#1:160\n99#1:161\n*E\n"})
public final class w11 extends vvb {

    @dza
    public final uf7 g;
    public final long h;
    public final long i;
    public int j;
    public final long k;
    public float l;

    @k1b
    public j92 m;

    public /* synthetic */ w11(uf7 uf7Var, long j, long j2, oo3 oo3Var) {
        this(uf7Var, j, j2);
    }

    /* JADX INFO: renamed from: validateSize-N5eqBDc, reason: not valid java name */
    private final long m4990validateSizeN5eqBDc(long j, long j2) {
        if (gu7.m2079getXimpl(j) < 0 || gu7.m2080getYimpl(j) < 0 || xu7.m5248getWidthimpl(j2) < 0 || xu7.m5247getHeightimpl(j2) < 0 || xu7.m5248getWidthimpl(j2) > this.g.getWidth() || xu7.m5247getHeightimpl(j2) > this.g.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return j2;
    }

    @Override // defpackage.vvb
    public boolean a(float f) {
        this.l = f;
        return true;
    }

    @Override // defpackage.vvb
    public boolean b(@k1b j92 j92Var) {
        this.m = j92Var;
        return true;
    }

    @Override // defpackage.vvb
    public void d(@dza wh4 wh4Var) {
        wh4.m5059drawImageAZ2fEMs$default(wh4Var, this.g, this.h, this.i, 0L, yu7.IntSize(Math.round(v3f.m4818getWidthimpl(wh4Var.mo4389getSizeNHjbRc())), Math.round(v3f.m4815getHeightimpl(wh4Var.mo4389getSizeNHjbRc()))), this.l, null, this.m, 0, this.j, 328, null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w11)) {
            return false;
        }
        w11 w11Var = (w11) obj;
        return t08.areEqual(this.g, w11Var.g) && gu7.m2078equalsimpl0(this.h, w11Var.h) && xu7.m5246equalsimpl0(this.i, w11Var.i) && yj5.m5452equalsimpl0(this.j, w11Var.j);
    }

    /* JADX INFO: renamed from: getFilterQuality-f-v9h1I$ui_graphics_release, reason: not valid java name */
    public final int m4991getFilterQualityfv9h1I$ui_graphics_release() {
        return this.j;
    }

    @Override // defpackage.vvb
    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo3843getIntrinsicSizeNHjbRc() {
        return yu7.m5556toSizeozmzZPI(this.k);
    }

    public int hashCode() {
        return (((((this.g.hashCode() * 31) + gu7.m2081hashCodeimpl(this.h)) * 31) + xu7.m5249hashCodeimpl(this.i)) * 31) + yj5.m5453hashCodeimpl(this.j);
    }

    /* JADX INFO: renamed from: setFilterQuality-vDHp3xo$ui_graphics_release, reason: not valid java name */
    public final void m4992setFilterQualityvDHp3xo$ui_graphics_release(int i) {
        this.j = i;
    }

    @dza
    public String toString() {
        return "BitmapPainter(image=" + this.g + ", srcOffset=" + ((Object) gu7.m2086toStringimpl(this.h)) + ", srcSize=" + ((Object) xu7.m5251toStringimpl(this.i)) + ", filterQuality=" + ((Object) yj5.m5454toStringimpl(this.j)) + ')';
    }

    public /* synthetic */ w11(uf7 uf7Var, long j, long j2, int i, oo3 oo3Var) {
        this(uf7Var, (i & 2) != 0 ? gu7.b.m2089getZeronOccac() : j, (i & 4) != 0 ? yu7.IntSize(uf7Var.getWidth(), uf7Var.getHeight()) : j2, null);
    }

    private w11(uf7 uf7Var, long j, long j2) {
        this.g = uf7Var;
        this.h = j;
        this.i = j2;
        this.j = yj5.b.m5457getLowfv9h1I();
        this.k = m4990validateSizeN5eqBDc(j, j2);
        this.l = 1.0f;
    }
}
