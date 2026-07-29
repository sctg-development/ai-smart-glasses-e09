package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class vei implements Continuation<xs6, Task<Void>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ FirebaseAuth b;

    public vei(FirebaseAuth firebaseAuth, String str) {
        this.a = str;
        Objects.requireNonNull(firebaseAuth);
        this.b = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<Void> then(@kya Task<xs6> task) throws Exception {
        return !task.isSuccessful() ? Tasks.forException((Exception) Preconditions.checkNotNull(task.getException())) : this.b.e.zza(this.a, (String) Preconditions.checkNotNull(task.getResult().getToken()), "apple.com", this.b.k);
    }
}
