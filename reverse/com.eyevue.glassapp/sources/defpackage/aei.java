package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.c;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class aei implements OnCompleteListener<xdi> {
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;
    public final /* synthetic */ FirebaseAuth c;

    public aei(FirebaseAuth firebaseAuth, c cVar, String str) {
        this.a = cVar;
        this.b = str;
        Objects.requireNonNull(firebaseAuth);
        this.c = firebaseAuth;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task<xdi> task) {
        if (!task.isSuccessful()) {
            Exception exception = task.getException();
            Log.e("FirebaseAuth", "Error while validating application identity: " + (exception != null ? exception.getMessage() : ""));
            if (exception != null && gbi.zza(exception)) {
                FirebaseAuth.zza((pm5) exception, this.a, this.b);
                return;
            }
            Log.e("FirebaseAuth", "Proceeding without any application identifier.");
        }
        this.c.zza(this.a, task.getResult());
    }
}
