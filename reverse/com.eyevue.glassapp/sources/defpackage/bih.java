package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes4.dex */
@smd(18)
public class bih implements dih {
    public final ViewOverlay a;

    public bih(@kya View view) {
        this.a = view.getOverlay();
    }

    @Override // defpackage.dih
    public void add(@kya Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.dih
    public void remove(@kya Drawable drawable) {
        this.a.remove(drawable);
    }
}
