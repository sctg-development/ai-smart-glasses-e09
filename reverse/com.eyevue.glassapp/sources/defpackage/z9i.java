package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class z9i implements Continuation<xs6, Task<Void>> {
    public final /* synthetic */ FirebaseUser a;

    public z9i(FirebaseUser firebaseUser) {
        Objects.requireNonNull(firebaseUser);
        this.a = firebaseUser;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<Void> then(Task<xs6> task) throws Exception {
        return FirebaseAuth.getInstance(this.a.zza()).zza((ActionCodeSettings) null, (String) Preconditions.checkNotNull(task.getResult().getToken()));
    }
}
