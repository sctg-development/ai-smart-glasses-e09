package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public final class nya extends vi4<Drawable> {
    private nya(Drawable drawable) {
        super(drawable);
    }

    @l1b
    public static jnd<Drawable> a(@l1b Drawable drawable) {
        if (drawable != null) {
            return new nya(drawable);
        }
        return null;
    }

    @Override // defpackage.jnd
    @kya
    public Class<Drawable> getResourceClass() {
        return this.a.getClass();
    }

    @Override // defpackage.jnd
    public int getSize() {
        return Math.max(1, this.a.getIntrinsicWidth() * this.a.getIntrinsicHeight() * 4);
    }

    @Override // defpackage.jnd
    public void recycle() {
    }
}
