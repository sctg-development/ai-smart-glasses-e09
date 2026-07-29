package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class hi8 implements gi8 {

    @dza
    public static final hi8 a = new hi8();

    private hi8() {
    }

    @Override // defpackage.gi8
    @k1b
    public Object toBitmap(@dza gx6 gx6Var, @dza uy2<? super Bitmap> uy2Var) {
        long jM2098getSizeYbymL2g = gx6Var.m2098getSizeYbymL2g();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(xu7.m5248getWidthimpl(jM2098getSizeYbymL2g), xu7.m5247getHeightimpl(jM2098getSizeYbymL2g), Bitmap.Config.ARGB_8888);
        gx6Var.draw$ui_graphics_release(bq.Canvas(new Canvas(bitmapCreateBitmap)), null);
        return bitmapCreateBitmap;
    }
}
