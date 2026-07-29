package defpackage;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class zsd extends f21 {
    public static final String d = "com.bumptech.glide.load.resource.bitmap.Rotate";
    public static final byte[] e = d.getBytes(md8.b);
    public final int c;

    public zsd(int i) {
        this.c = i;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return (obj instanceof zsd) && this.c == ((zsd) obj).c;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return z8h.hashCode(-950519196, z8h.hashCode(this.c));
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.rotateImage(bitmap, this.c);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.c).array());
    }
}
