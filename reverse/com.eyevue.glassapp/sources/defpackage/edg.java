package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class edg extends cpd {
    public final WeakReference<Context> b;

    public edg(@kya Context context, @kya Resources resources) {
        super(resources);
        this.b = new WeakReference<>(context);
    }

    @Override // defpackage.cpd, android.content.res.Resources
    public Drawable getDrawable(int i) throws Resources.NotFoundException {
        Drawable drawableA = a(i);
        Context context = this.b.get();
        if (drawableA != null && context != null) {
            dod.get().f(context, i, drawableA);
        }
        return drawableA;
    }
}
