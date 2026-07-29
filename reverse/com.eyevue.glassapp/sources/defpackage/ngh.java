package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroupOverlay;

/* JADX INFO: loaded from: classes4.dex */
@smd(18)
public class ngh implements pgh {
    public final ViewGroupOverlay a;

    public ngh(@kya ViewGroup viewGroup) {
        this.a = viewGroup.getOverlay();
    }

    @Override // defpackage.dih
    public void add(@kya Drawable drawable) {
        this.a.add(drawable);
    }

    @Override // defpackage.dih
    public void remove(@kya Drawable drawable) {
        this.a.remove(drawable);
    }

    @Override // defpackage.pgh
    public void add(@kya View view) {
        this.a.add(view);
    }

    @Override // defpackage.pgh
    public void remove(@kya View view) {
        this.a.remove(view);
    }
}
