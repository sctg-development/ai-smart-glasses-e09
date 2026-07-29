package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.a;

/* JADX INFO: loaded from: classes4.dex */
public final class ok8 implements jnd<BitmapDrawable>, uo7 {
    public final Resources a;
    public final jnd<Bitmap> b;

    private ok8(@kya Resources resources, @kya jnd<Bitmap> jndVar) {
        this.a = (Resources) zpc.checkNotNull(resources);
        this.b = (jnd) zpc.checkNotNull(jndVar);
    }

    @Deprecated
    public static ok8 obtain(Context context, Bitmap bitmap) {
        return (ok8) obtain(context.getResources(), c21.obtain(bitmap, a.get(context).getBitmapPool()));
    }

    @Override // defpackage.jnd
    @kya
    public Class<BitmapDrawable> getResourceClass() {
        return BitmapDrawable.class;
    }

    @Override // defpackage.jnd
    public int getSize() {
        return this.b.getSize();
    }

    @Override // defpackage.uo7
    public void initialize() {
        jnd<Bitmap> jndVar = this.b;
        if (jndVar instanceof uo7) {
            ((uo7) jndVar).initialize();
        }
    }

    @Override // defpackage.jnd
    public void recycle() {
        this.b.recycle();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jnd
    @kya
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Deprecated
    public static ok8 obtain(Resources resources, y11 y11Var, Bitmap bitmap) {
        return (ok8) obtain(resources, c21.obtain(bitmap, y11Var));
    }

    @l1b
    public static jnd<BitmapDrawable> obtain(@kya Resources resources, @l1b jnd<Bitmap> jndVar) {
        if (jndVar == null) {
            return null;
        }
        return new ok8(resources, jndVar);
    }
}
