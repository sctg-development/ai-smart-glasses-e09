package defpackage;

import android.media.Image;

/* JADX INFO: loaded from: classes4.dex */
@smd(19)
public final class sdi implements ndi {
    public final Image a;
    public final ti7 b;

    public sdi(Image image) {
        this.a = image;
        hbi hbiVar = new hbi();
        hbiVar.b(3);
        int format = image.getFormat();
        hbiVar.a(format == 42 ? 1 : format == 41 ? 2 : format != 35 ? format != 256 ? 0 : 9 : 7);
        this.b = hbiVar.c();
    }

    public final Image zza() {
        return this.a;
    }

    @Override // defpackage.ndi
    public final ti7 zzb() {
        return this.b;
    }

    @Override // defpackage.ndi
    public final void zzc() {
        this.a.close();
    }
}
