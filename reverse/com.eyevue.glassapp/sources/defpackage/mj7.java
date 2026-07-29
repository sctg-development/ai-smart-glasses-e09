package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes3.dex */
@s01({@r01(attribute = "android:tint", method = "setImageTintList", type = ImageView.class), @r01(attribute = "android:tintMode", method = "setImageTintMode", type = ImageView.class)})
@fpd({fpd.a.LIBRARY})
public class mj7 {
    @l01({"android:src"})
    public static void setImageDrawable(ImageView imageView, Drawable drawable) {
        imageView.setImageDrawable(drawable);
    }

    @l01({"android:src"})
    public static void setImageUri(ImageView imageView, String str) {
        if (str == null) {
            imageView.setImageURI(null);
        } else {
            imageView.setImageURI(Uri.parse(str));
        }
    }

    @l01({"android:src"})
    public static void setImageUri(ImageView imageView, Uri uri) {
        imageView.setImageURI(uri);
    }
}
