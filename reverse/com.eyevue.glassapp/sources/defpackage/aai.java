package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.MultiFactorSession;
import com.google.firebase.auth.internal.zzam;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class aai implements Continuation<xs6, Task<MultiFactorSession>> {
    public final /* synthetic */ cai a;

    public aai(cai caiVar) {
        Objects.requireNonNull(caiVar);
        this.a = caiVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<MultiFactorSession> then(Task<xs6> task) throws Exception {
        return !task.isSuccessful() ? Tasks.forException((Exception) Preconditions.checkNotNull(task.getException())) : Tasks.forResult(zzam.zza(task.getResult().getToken(), this.a.a));
    }
}
