package defpackage;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.StatusExceptionMapper;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class qm5 implements StatusExceptionMapper {
    @Override // com.google.android.gms.common.api.internal.StatusExceptionMapper
    @kya
    public final Exception getException(@kya Status status) {
        return status.getStatusCode() == 8 ? new pm5(status.zza()) : new gl5(status.zza());
    }
}
