package defpackage;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface hx7 extends fz7 {
    @cw3
    @KeepForSdk
    void addIdTokenListener(@kya ne7 ne7Var);

    @Override // defpackage.fz7
    @kya
    @KeepForSdk
    Task<xs6> getAccessToken(boolean z);

    @Override // defpackage.fz7
    @l1b
    String getUid();

    @KeepForSdk
    void removeIdTokenListener(@kya ne7 ne7Var);
}
