package defpackage;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class iei extends vbi<Void> {
    public final /* synthetic */ String a;
    public final /* synthetic */ ActionCodeSettings b;
    public final /* synthetic */ FirebaseAuth c;

    public iei(FirebaseAuth firebaseAuth, String str, ActionCodeSettings actionCodeSettings) {
        this.a = str;
        this.b = actionCodeSettings;
        Objects.requireNonNull(firebaseAuth);
        this.c = firebaseAuth;
    }

    @Override // defpackage.vbi
    public final Task<Void> zza(@l1b String str) {
        if (TextUtils.isEmpty(str)) {
            Log.i("FirebaseAuth", "Email link sign in for " + this.a + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for email link sign in for " + this.a);
        }
        FirebaseAuth firebaseAuth = this.c;
        return firebaseAuth.e.zzb(firebaseAuth.a, this.a, this.b, this.c.k, str);
    }
}
