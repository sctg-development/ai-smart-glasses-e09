package defpackage;

import android.media.Image;

/* JADX INFO: loaded from: classes4.dex */
@smd(19)
public class g1a {
    private g1a() {
    }

    @kya
    public static Image extract(@kya dga dgaVar) {
        ndi ndiVarA = dgaVar.a();
        if (ndiVarA.zzb().getStorageType() == 3) {
            return ((sdi) ndiVarA).zza();
        }
        throw new IllegalArgumentException("Extract Media Image from an MlImage created by objects other than Media Image is not supported");
    }
}
