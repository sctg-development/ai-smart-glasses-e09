package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.internal.zzaf;
import com.google.firebase.auth.internal.zzal;
import com.google.firebase.auth.internal.zzx;
import com.google.firebase.auth.internal.zzz;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class eai implements Continuation<AuthResult, Task<AuthResult>> {
    public final /* synthetic */ zzal a;

    public eai(zzal zzalVar) {
        Objects.requireNonNull(zzalVar);
        this.a = zzalVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<AuthResult> then(@kya Task<AuthResult> task) throws Exception {
        if (this.a.d == null) {
            return task;
        }
        if (task.isSuccessful()) {
            AuthResult result = task.getResult();
            return Tasks.forResult(new zzz((zzaf) result.getUser(), (zzx) result.getAdditionalUserInfo(), this.a.d));
        }
        Exception exception = task.getException();
        if (exception instanceof dm5) {
            ((dm5) exception).zza(this.a.d);
        }
        return Tasks.forException(exception);
    }
}
