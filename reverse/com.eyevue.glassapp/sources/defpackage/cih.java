package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOverlay;

/* JADX INFO: loaded from: classes3.dex */
@smd(18)
public class cih implements eih {
    public final ViewOverlay a;

    public cih(@kya View view) {
        this.a = view.getOverlay();
    }

    @Override // defpackage.eih
    public void add(@kya Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.eih
    public void remove(@kya Drawable drawable) {
        this.a.remove(drawable);
    }
}
