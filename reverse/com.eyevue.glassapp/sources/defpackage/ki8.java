package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Picture;

/* JADX INFO: loaded from: classes.dex */
@smd(28)
public final class ki8 implements gi8 {

    @dza
    public static final ki8 a = new ki8();

    public static final class a extends Picture {

        @dza
        public final gx6 a;

        public a(@dza gx6 gx6Var) {
            this.a = gx6Var;
        }

        @Override // android.graphics.Picture
        @dza
        public Canvas beginRecording(int i, int i2) {
            return new Canvas();
        }

        @Override // android.graphics.Picture
        public void draw(@dza Canvas canvas) {
            this.a.draw$ui_graphics_release(bq.Canvas(canvas), null);
        }

        @Override // android.graphics.Picture
        public void endRecording() {
        }

        @dza
        public final gx6 getGraphicsLayer() {
            return this.a;
        }

        @Override // android.graphics.Picture
        public int getHeight() {
            return xu7.m5247getHeightimpl(this.a.m2098getSizeYbymL2g());
        }

        @Override // android.graphics.Picture
        public int getWidth() {
            return xu7.m5248getWidthimpl(this.a.m2098getSizeYbymL2g());
        }

        @Override // android.graphics.Picture
        public boolean requiresHardwareAcceleration() {
            return true;
        }
    }

    private ki8() {
    }

    @Override // defpackage.gi8
    @k1b
    public Object toBitmap(@dza gx6 gx6Var, @dza uy2<? super Bitmap> uy2Var) {
        return Bitmap.createBitmap(new a(gx6Var));
    }
}
