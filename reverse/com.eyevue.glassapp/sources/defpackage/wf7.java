package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wf7 {
    @dza
    /* JADX INFO: renamed from: ImageBitmap-x__-hDU, reason: not valid java name */
    public static final uf7 m5032ImageBitmapx__hDU(int i, int i2, int i3, boolean z, @dza na2 na2Var) {
        return bt.m935ActualImageBitmapx__hDU(i, i2, i3, z, na2Var);
    }

    /* JADX INFO: renamed from: ImageBitmap-x__-hDU$default, reason: not valid java name */
    public static /* synthetic */ uf7 m5033ImageBitmapx__hDU$default(int i, int i2, int i3, boolean z, na2 na2Var, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i3 = vf7.b.m4855getArgb8888_sVssgQ();
        }
        if ((i4 & 8) != 0) {
            z = true;
        }
        if ((i4 & 16) != 0) {
            na2Var = wa2.a.getSrgb();
        }
        return m5032ImageBitmapx__hDU(i, i2, i3, z, na2Var);
    }

    @dza
    public static final afc toPixelMap(@dza uf7 uf7Var, int i, int i2, int i3, int i4, @dza int[] iArr, int i5, int i6) {
        uf7Var.readPixels(iArr, i, i2, i3, i4, i5, i6);
        return new afc(iArr, i3, i4, i5, i6);
    }

    public static /* synthetic */ afc toPixelMap$default(uf7 uf7Var, int i, int i2, int i3, int i4, int[] iArr, int i5, int i6, int i7, Object obj) {
        if ((i7 & 1) != 0) {
            i = 0;
        }
        if ((i7 & 2) != 0) {
            i2 = 0;
        }
        if ((i7 & 4) != 0) {
            i3 = uf7Var.getWidth();
        }
        if ((i7 & 8) != 0) {
            i4 = uf7Var.getHeight();
        }
        if ((i7 & 16) != 0) {
            iArr = new int[i3 * i4];
        }
        if ((i7 & 32) != 0) {
            i5 = 0;
        }
        if ((i7 & 64) != 0) {
            i6 = i3;
        }
        return toPixelMap(uf7Var, i, i2, i3, i4, iArr, i5, i6);
    }
}
