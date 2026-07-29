package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class v1h implements rnd<Bitmap, Bitmap> {

    public static final class a implements jnd<Bitmap> {
        public final Bitmap a;

        public a(@kya Bitmap bitmap) {
            this.a = bitmap;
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

        @Override // defpackage.jnd
        public void recycle() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.jnd
        @kya
        public Bitmap get() {
            return this.a;
        }
    }

    @Override // defpackage.rnd
    public jnd<Bitmap> decode(@kya Bitmap bitmap, int i, int i2, @kya oqb oqbVar) {
        return new a(bitmap);
    }

    @Override // defpackage.rnd
    public boolean handles(@kya Bitmap bitmap, @kya oqb oqbVar) {
        return true;
    }
}
