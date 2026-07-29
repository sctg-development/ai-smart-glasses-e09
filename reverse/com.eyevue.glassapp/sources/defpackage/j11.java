package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes.dex */
public final class j11 {
    @dza
    public static final BitmapDrawable toDrawable(@dza Bitmap bitmap, @dza Resources resources) {
        return new BitmapDrawable(resources, bitmap);
    }
}
