package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes.dex */
public final class at implements uf7 {

    @dza
    public final Bitmap b;

    public at(@dza Bitmap bitmap) {
        this.b = bitmap;
    }

    @dza
    public final Bitmap getBitmap$ui_graphics_release() {
        return this.b;
    }

    @Override // defpackage.uf7
    @dza
    public na2 getColorSpace() {
        i00 i00Var = i00.a;
        return i00.composeColorSpace$ui_graphics_release(this.b);
    }

    @Override // defpackage.uf7
    /* JADX INFO: renamed from: getConfig-_sVssgQ, reason: not valid java name */
    public int mo778getConfig_sVssgQ() {
        return bt.toImageConfig(this.b.getConfig());
    }

    @Override // defpackage.uf7
    public boolean getHasAlpha() {
        return this.b.hasAlpha();
    }

    @Override // defpackage.uf7
    public int getHeight() {
        return this.b.getHeight();
    }

    @Override // defpackage.uf7
    public int getWidth() {
        return this.b.getWidth();
    }

    @Override // defpackage.uf7
    public void prepareToDraw() {
        this.b.prepareToDraw();
    }

    @Override // defpackage.uf7
    public void readPixels(@dza int[] iArr, int i, int i2, int i3, int i4, int i5, int i6) {
        Bitmap bitmapAsAndroidBitmap = bt.asAndroidBitmap(this);
        boolean z = false;
        if (bitmapAsAndroidBitmap.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapAsAndroidBitmap = bitmapAsAndroidBitmap.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        bitmapAsAndroidBitmap.getPixels(iArr, i5, i6, i, i2, i3, i4);
        if (z) {
            bitmapAsAndroidBitmap.recycle();
        }
    }
}
