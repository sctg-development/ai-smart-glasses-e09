package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes3.dex */
public interface nga<T> {
    @vv1
    @kya
    T load(@l1b Bitmap bitmap);

    @vv1
    @kya
    T load(@l1b Drawable drawable);

    @vv1
    @kya
    T load(@l1b Uri uri);

    @vv1
    @kya
    T load(@l1b File file);

    @vv1
    @kya
    T load(@i7d @l1b @ui4 Integer num);

    @vv1
    @kya
    T load(@l1b Object obj);

    @vv1
    @kya
    T load(@l1b String str);

    @vv1
    @Deprecated
    T load(@l1b URL url);

    @vv1
    @kya
    T load(@l1b byte[] bArr);
}
