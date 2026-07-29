package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x11 {
    @dza
    /* JADX INFO: renamed from: BitmapPainter-QZhYCtY, reason: not valid java name */
    public static final w11 m5159BitmapPainterQZhYCtY(@dza uf7 uf7Var, long j, long j2, int i) {
        w11 w11Var = new w11(uf7Var, j, j2, null);
        w11Var.m4992setFilterQualityvDHp3xo$ui_graphics_release(i);
        return w11Var;
    }

    /* JADX INFO: renamed from: BitmapPainter-QZhYCtY$default, reason: not valid java name */
    public static /* synthetic */ w11 m5160BitmapPainterQZhYCtY$default(uf7 uf7Var, long j, long j2, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = gu7.b.m2089getZeronOccac();
        }
        long j3 = j;
        if ((i2 & 4) != 0) {
            j2 = yu7.IntSize(uf7Var.getWidth(), uf7Var.getHeight());
        }
        long j4 = j2;
        if ((i2 & 8) != 0) {
            i = yj5.b.m5457getLowfv9h1I();
        }
        return m5159BitmapPainterQZhYCtY(uf7Var, j3, j4, i);
    }
}
