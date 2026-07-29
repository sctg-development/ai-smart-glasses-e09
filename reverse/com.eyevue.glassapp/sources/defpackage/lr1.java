package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class lr1 extends f21 {
    public static final String c = "com.bumptech.glide.load.resource.bitmap.CenterCrop";
    public static final byte[] d = c.getBytes(md8.b);

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return obj instanceof lr1;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return -599754482;
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.centerCrop(y11Var, bitmap, i, i2);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(d);
    }
}
