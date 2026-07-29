package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class c21 implements jnd<Bitmap>, uo7 {
    public final Bitmap a;
    public final y11 b;

    public c21(@kya Bitmap bitmap, @kya y11 y11Var) {
        this.a = (Bitmap) zpc.checkNotNull(bitmap, "Bitmap must not be null");
        this.b = (y11) zpc.checkNotNull(y11Var, "BitmapPool must not be null");
    }

    @l1b
    public static c21 obtain(@l1b Bitmap bitmap, @kya y11 y11Var) {
        if (bitmap == null) {
            return null;
        }
        return new c21(bitmap, y11Var);
    }

    @Override // defpackage.jnd
    @kya
    public Class<Bitmap> getResourceClass() {
        return Bitmap.class;
    }

    @Override // defpackage.jnd
    public int getSize() {
        return z8h.getBitmapByteSize(this.a);
    }

    @Override // defpackage.uo7
    public void initialize() {
        this.a.prepareToDraw();
    }

    @Override // defpackage.jnd
    public void recycle() {
        this.b.put(this.a);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.jnd
    @kya
    public Bitmap get() {
        return this.a;
    }
}
