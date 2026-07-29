package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class bai implements Continuation<xs6, Task<Void>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ ActionCodeSettings b;
    public final /* synthetic */ FirebaseUser c;

    public bai(FirebaseUser firebaseUser, String str, ActionCodeSettings actionCodeSettings) {
        this.a = str;
        this.b = actionCodeSettings;
        Objects.requireNonNull(firebaseUser);
        this.c = firebaseUser;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final /* synthetic */ Task<Void> then(Task<xs6> task) throws Exception {
        return FirebaseAuth.getInstance(this.c.zza()).zza((String) Preconditions.checkNotNull(task.getResult().getToken()), this.a, this.b);
    }
}
