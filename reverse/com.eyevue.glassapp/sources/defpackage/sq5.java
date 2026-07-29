package defpackage;

import android.graphics.Bitmap;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes6.dex */
public class sq5 extends f21 {
    public static final String c = "com.watchfun.transphoto.manager.phototrans.FitXYTransformation";
    public static final byte[] d = c.getBytes(md8.b);

    @Override // defpackage.md8
    public boolean equals(Object obj) {
        return obj instanceof sq5;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return 1389685975;
    }

    @Override // defpackage.f21
    public Bitmap transform(y11 y11Var, Bitmap bitmap, int i, int i2) {
        return Bitmap.createScaledBitmap(bitmap, i, i2, false);
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(d);
    }
}
