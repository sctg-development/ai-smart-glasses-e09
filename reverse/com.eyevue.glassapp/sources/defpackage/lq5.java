package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class lq5 extends f21 {
    public static final String c = "com.bumptech.glide.load.resource.bitmap.FitCenter";
    public static final byte[] d = c.getBytes(md8.b);

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return obj instanceof lq5;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return 1572326941;
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.fitCenter(y11Var, bitmap, i, i2);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(d);
    }
}
