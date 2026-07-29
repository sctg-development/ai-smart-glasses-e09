package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class hj4 {
    private hj4() {
    }

    public static void intrinsicBounds(@kya Drawable drawable) {
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }
}
