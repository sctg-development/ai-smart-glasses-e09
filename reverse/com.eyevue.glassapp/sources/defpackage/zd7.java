package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Icon;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
@nrf({"ClassVerificationFailure"})
public final class zd7 {
    @smd(26)
    @dza
    public static final Icon toAdaptiveIcon(@dza Bitmap bitmap) {
        return Icon.createWithAdaptiveBitmap(bitmap);
    }

    @smd(26)
    @dza
    public static final Icon toIcon(@dza Bitmap bitmap) {
        return Icon.createWithBitmap(bitmap);
    }

    @smd(26)
    @dza
    public static final Icon toIcon(@dza Uri uri) {
        return Icon.createWithContentUri(uri);
    }

    @smd(26)
    @dza
    public static final Icon toIcon(@dza byte[] bArr) {
        return Icon.createWithData(bArr, 0, bArr.length);
    }
}
