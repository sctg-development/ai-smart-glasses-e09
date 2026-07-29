package defpackage;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class uw6 extends f21 {
    public static final String g = "com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners";
    public static final byte[] h = g.getBytes(md8.b);
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public uw6(float f, float f2, float f3, float f4) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        if (!(obj instanceof uw6)) {
            return false;
        }
        uw6 uw6Var = (uw6) obj;
        return this.c == uw6Var.c && this.d == uw6Var.d && this.e == uw6Var.e && this.f == uw6Var.f;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return z8h.hashCode(this.f, z8h.hashCode(this.e, z8h.hashCode(this.d, z8h.hashCode(-2013597734, z8h.hashCode(this.c)))));
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.roundedCorners(y11Var, bitmap, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(h);
        messageDigest.update(ByteBuffer.allocate(16).putFloat(this.c).putFloat(this.d).putFloat(this.e).putFloat(this.f).array());
    }
}
