package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public class itd extends jtd {
    public itd(Resources resources, Bitmap bitmap) {
        super(resources, bitmap);
    }

    @Override // defpackage.jtd
    public void a(int i, int i2, int i3, Rect rect, Rect rect2) {
        Gravity.apply(i, i2, i3, rect, rect2, 0);
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@kya Outline outline) {
        b();
        outline.setRoundRect(this.h, getCornerRadius());
    }

    @Override // defpackage.jtd
    public boolean hasMipMap() {
        Bitmap bitmap = this.a;
        return bitmap != null && bitmap.hasMipMap();
    }

    @Override // defpackage.jtd
    public void setMipMap(boolean z) {
        Bitmap bitmap = this.a;
        if (bitmap != null) {
            bitmap.setHasMipMap(z);
            invalidateSelf();
        }
    }
}
