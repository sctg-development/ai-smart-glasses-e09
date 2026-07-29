package defpackage;

import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fag<T> extends oj7<T> {
    public fag(ImageView imageView) {
        super(imageView);
    }

    @Override // defpackage.oj7
    public void c(@l1b T t) {
        ViewGroup.LayoutParams layoutParams = ((ImageView) this.a).getLayoutParams();
        Drawable drawableD = d(t);
        if (layoutParams != null && layoutParams.width > 0 && layoutParams.height > 0) {
            drawableD = new dr5(drawableD, layoutParams.width, layoutParams.height);
        }
        ((ImageView) this.a).setImageDrawable(drawableD);
    }

    public abstract Drawable d(T t);

    @Deprecated
    public fag(ImageView imageView, boolean z) {
        super(imageView, z);
    }
}
