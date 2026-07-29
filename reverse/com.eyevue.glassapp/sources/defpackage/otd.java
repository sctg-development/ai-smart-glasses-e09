package defpackage;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public final class otd extends f21 {
    public static final String d = "com.bumptech.glide.load.resource.bitmap.RoundedCorners";
    public static final byte[] e = d.getBytes(md8.b);
    public final int c;

    public otd(int i) {
        zpc.checkArgument(i > 0, "roundingRadius must be greater than 0.");
        this.c = i;
    }

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return (obj instanceof otd) && this.c == ((otd) obj).c;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return z8h.hashCode(-569625254, z8h.hashCode(this.c));
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.roundedCorners(y11Var, bitmap, this.c);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(e);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.c).array());
    }
}
