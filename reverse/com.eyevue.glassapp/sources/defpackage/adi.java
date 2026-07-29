package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class adi implements ndi {
    public final Bitmap a;
    public final ti7 b;

    public adi(Bitmap bitmap) {
        this.a = bitmap;
        hbi hbiVar = new hbi();
        int i = xci.a[bitmap.getConfig().ordinal()];
        hbiVar.a(i != 1 ? i != 2 ? 0 : 1 : 8);
        hbiVar.b(1);
        this.b = hbiVar.c();
    }

    public final Bitmap zza() {
        return this.a;
    }

    @Override // defpackage.ndi
    public final ti7 zzb() {
        return this.b;
    }

    @Override // defpackage.ndi
    public final void zzc() {
        this.a.recycle();
    }
}
