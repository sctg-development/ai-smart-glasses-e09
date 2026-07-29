package pl.droidsonroids.gif;

import defpackage.eu6;
import defpackage.it5;
import defpackage.l1b;
import defpackage.nu7;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    public final GifInfoHandle a;

    public d(f fVar, @l1b eu6 eu6Var) throws IOException {
        eu6Var = eu6Var == null ? new eu6() : eu6Var;
        GifInfoHandle gifInfoHandleC = fVar.c();
        this.a = gifInfoHandleC;
        gifInfoHandleC.I(eu6Var.a, eu6Var.b);
        gifInfoHandleC.s();
    }

    public final void finalize() throws Throwable {
        try {
            recycle();
        } finally {
            super.finalize();
        }
    }

    public int getCurrentFrameIndex() {
        return this.a.d();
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

    public int getNumberOfFrames() {
        return this.a.m();
    }

    public int getWidth() {
        return this.a.p();
    }

    public void glTexImage2D(int i, int i2) {
        this.a.q(i, i2);
    }

    public void glTexSubImage2D(int i, int i2) {
        this.a.r(i, i2);
    }

    public void recycle() {
        GifInfoHandle gifInfoHandle = this.a;
        if (gifInfoHandle != null) {
            gifInfoHandle.y();
        }
    }

    public void seekToFrame(@nu7(from = 0) int i) {
        this.a.F(i);
    }

    public void setSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        this.a.J(f);
    }

    public void startDecoderThread() {
        this.a.K();
    }

    public void stopDecoderThread() {
        this.a.L();
    }
}
