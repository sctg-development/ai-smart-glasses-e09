package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public class z11 implements y11 {
    @Override // defpackage.y11
    public void clearMemory() {
    }

    @Override // defpackage.y11
    @kya
    public Bitmap get(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.y11
    @kya
    public Bitmap getDirty(int i, int i2, Bitmap.Config config) {
        return get(i, i2, config);
    }

    @Override // defpackage.y11
    public long getMaxSize() {
        return 0L;
    }

    @Override // defpackage.y11
    public void put(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.y11
    public void setSizeMultiplier(float f) {
    }

    @Override // defpackage.y11
    public void trimMemory(int i) {
    }
}
