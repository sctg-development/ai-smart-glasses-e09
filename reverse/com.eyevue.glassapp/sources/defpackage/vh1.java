package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class vh1 {
    private vh1() {
    }

    @kya
    public static ByteBuffer extract(@kya dga dgaVar) {
        ndi ndiVarA = dgaVar.a();
        if (ndiVarA.zzb().getStorageType() == 2) {
            return ((jdi) ndiVarA).zza().asReadOnlyBuffer();
        }
        throw new IllegalArgumentException("Extract ByteBuffer from an MlImage created by objects other than Bytebuffer is not supported");
    }
}
