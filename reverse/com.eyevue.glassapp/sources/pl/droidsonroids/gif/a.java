package pl.droidsonroids.gif;

import android.graphics.Bitmap;
import defpackage.eu6;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nu7;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class a {
    public final GifInfoHandle a;

    public a(@kya f fVar) throws IOException {
        this(fVar, null);
    }

    private void checkBuffer(Bitmap bitmap) {
        if (bitmap.isRecycled()) {
            throw new IllegalArgumentException("Bitmap is recycled");
        }
        if (bitmap.getWidth() < this.a.p() || bitmap.getHeight() < this.a.i()) {
            throw new IllegalArgumentException("Bitmap ia too small, size must be greater than or equal to GIF size");
        }
        if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
            return;
        }
        throw new IllegalArgumentException("Only Config.ARGB_8888 is supported. Current bitmap config: " + bitmap.getConfig());
    }

    public long getAllocationByteCount() {
        return this.a.b();
    }

    public String getComment() {
        return this.a.c();
    }

    public int getDuration() {
        return this.a.g();
    }

    public int getFrameDuration(@nu7(from = 0) int i) {
        return this.a.h(i);
    }

    public int getHeight() {
        return this.a.i();
    }

    public int getLoopCount() {
        return this.a.j();
    }

    public int getNumberOfFrames() {
        return this.a.m();
    }

    public long getSourceLength() {
        return this.a.o();
    }

    public int getWidth() {
        return this.a.p();
    }

    public boolean isAnimated() {
        return this.a.m() > 1 && getDuration() > 0;
    }

    public void recycle() {
        this.a.y();
    }

    public void seekToFrame(@nu7(from = 0, to = 2147483647L) int i, @kya Bitmap bitmap) {
        checkBuffer(bitmap);
        this.a.E(i, bitmap);
    }

    public void seekToTime(@nu7(from = 0, to = 2147483647L) int i, @kya Bitmap bitmap) {
        checkBuffer(bitmap);
        this.a.G(i, bitmap);
    }

    public a(@kya f fVar, @l1b eu6 eu6Var) throws IOException {
        GifInfoHandle gifInfoHandleC = fVar.c();
        this.a = gifInfoHandleC;
        if (eu6Var != null) {
            gifInfoHandleC.I(eu6Var.a, eu6Var.b);
        }
    }
}
