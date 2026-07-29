package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class d21 extends fag<Bitmap> {
    public d21(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.fag
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public Drawable d(Bitmap bitmap) {
        return new BitmapDrawable(((ImageView) this.a).getResources(), bitmap);
    }

    @Deprecated
    public d21(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
