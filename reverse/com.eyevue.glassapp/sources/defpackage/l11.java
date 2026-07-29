package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: loaded from: classes4.dex */
public class l11 implements sod<Bitmap, BitmapDrawable> {
    public final Resources a;

    public l11(@kya Context context) {
        this(context.getResources());
    }

    @Override // defpackage.sod
    @l1b
    public jnd<BitmapDrawable> transcode(@kya jnd<Bitmap> jndVar, @kya oqb oqbVar) {
        return ok8.obtain(this.a, jndVar);
    }

    @Deprecated
    public l11(@kya Resources resources, y11 y11Var) {
        this(resources);
    }

    public l11(@kya Resources resources) {
        this.a = (Resources) zpc.checkNotNull(resources);
    }
}
