package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes4.dex */
public final class o11 {
    private o11() {
    }

    @kya
    public static Bitmap extract(@kya dga dgaVar) {
        ndi ndiVarA = dgaVar.a();
        if (ndiVarA.zzb().getStorageType() == 1) {
            return ((adi) ndiVarA).zza();
        }
        throw new IllegalArgumentException("Extracting Bitmap from an MlImage created by objects other than Bitmap is not supported");
    }
}
