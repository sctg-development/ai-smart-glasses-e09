package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class mx1 extends f21 {
    public static final int c = 1;
    public static final String d = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1";
    public static final byte[] e = d.getBytes(md8.b);

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return obj instanceof mx1;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return 1101716364;
    }

    @Override // defpackage.f21
    public Bitmap transform(@kya y11 y11Var, @kya Bitmap bitmap, int i, int i2) {
        return nng.circleCrop(y11Var, bitmap, i, i2);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(e);
    }
}
