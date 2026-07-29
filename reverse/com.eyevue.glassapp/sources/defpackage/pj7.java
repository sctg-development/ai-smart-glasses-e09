package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class pj7 {
    @kya
    public <Z> ajh<ImageView, Z> buildTarget(@kya ImageView imageView, @kya Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new s11(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new si4(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
