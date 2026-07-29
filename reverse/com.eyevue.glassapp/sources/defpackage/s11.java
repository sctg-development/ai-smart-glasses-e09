package defpackage;

import android.graphics.Bitmap;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class s11 extends oj7<Bitmap> {
    public s11(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.oj7
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(Bitmap bitmap) {
        ((ImageView) this.a).setImageBitmap(bitmap);
    }

    @Deprecated
    public s11(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
