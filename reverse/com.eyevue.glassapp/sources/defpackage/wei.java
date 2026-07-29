package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.internal.p002firebaseauthapi.zzahv;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class wei implements vai, bei {
    public final /* synthetic */ FirebaseAuth a;

    public wei(FirebaseAuth firebaseAuth) {
        Objects.requireNonNull(firebaseAuth);
        this.a = firebaseAuth;
    }

    @Override // defpackage.bei
    public final void zza(zzahv zzahvVar, FirebaseUser firebaseUser) {
        this.a.d(firebaseUser, zzahvVar, true, true);
    }

    @Override // defpackage.vai
    public final void zza(Status status) {
        int statusCode = status.getStatusCode();
        if (statusCode == 17011 || statusCode == 17021 || statusCode == 17005) {
            this.a.signOut();
        }
    }
}
