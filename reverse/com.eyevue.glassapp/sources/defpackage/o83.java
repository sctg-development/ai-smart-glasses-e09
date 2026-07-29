package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class o83 extends e21 {
    public static final int c = 1;
    public static final String d = "jp.wasabeef.glide.transformations.CropCircleTransformation.1";

    @Override // defpackage.e21
    public Bitmap b(@kya Context context, @kya y11 pool, @kya Bitmap toTransform, int outWidth, int outHeight) {
        return nng.circleCrop(pool, toTransform, outWidth, outHeight);
    }

    @Override // defpackage.e21, defpackage.md8
    public boolean equals(Object o) {
        return o instanceof o83;
    }

    @Override // defpackage.e21, defpackage.md8
    public int hashCode() {
        return 1288474723;
    }

    public String toString() {
        return "CropCircleTransformation()";
    }

    @Override // defpackage.e21, defpackage.md8
    public void updateDiskCacheKey(@kya MessageDigest messageDigest) {
        messageDigest.update(d.getBytes(md8.b));
    }
}
