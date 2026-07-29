package defpackage;

import android.content.Context;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.AuthResult;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class jbi implements OnSuccessListener<AuthResult> {
    public final /* synthetic */ TaskCompletionSource a;
    public final /* synthetic */ Context b;

    public jbi(zai zaiVar, TaskCompletionSource taskCompletionSource, Context context) {
        this.a = taskCompletionSource;
        this.b = context;
        Objects.requireNonNull(zaiVar);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final /* synthetic */ void onSuccess(AuthResult authResult) {
        this.a.setResult(authResult);
        zai.a(this.b);
    }
}
