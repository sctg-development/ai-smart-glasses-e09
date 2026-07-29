package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes3.dex */
@smd(18)
public class ogh implements qgh {
    public final ViewGroupOverlay a;

    public ogh(@kya ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // defpackage.eih
    public void add(@kya Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.eih
    public void remove(@kya Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // defpackage.qgh
    public void add(@kya View view) {
        this.a.add(view);
    }

    @Override // defpackage.qgh
    public void remove(@kya View view) {
        this.a.remove(view);
    }
}
