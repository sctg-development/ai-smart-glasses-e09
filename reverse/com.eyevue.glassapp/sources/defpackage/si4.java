package defpackage;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public class si4 extends oj7<Drawable> {
    public si4(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.oj7
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(@l1b Drawable drawable) {
        ((ImageView) this.a).setImageDrawable(drawable);
    }

    @Deprecated
    public si4(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
