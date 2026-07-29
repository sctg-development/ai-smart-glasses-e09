package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface u11 {
    lx8<Bitmap> decodeBitmap(byte[] bArr);

    lx8<Bitmap> loadBitmap(Uri uri);

    @l1b
    default lx8<Bitmap> loadBitmapFromMetadata(q1a q1aVar) {
        byte[] bArr = q1aVar.k;
        if (bArr != null) {
            return decodeBitmap(bArr);
        }
        Uri uri = q1aVar.m;
        if (uri != null) {
            return loadBitmap(uri);
        }
        return null;
    }

    boolean supportsMimeType(String str);
}
