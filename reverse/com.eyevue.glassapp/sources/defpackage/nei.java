package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class nei implements xai {
    public final /* synthetic */ FirebaseUser a;
    public final /* synthetic */ FirebaseAuth b;

    public nei(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        this.a = firebaseUser;
        Objects.requireNonNull(firebaseAuth);
        this.b = firebaseAuth;
    }

    @Override // defpackage.xai
    public final void zza() {
        if (this.b.f == null || !this.b.f.getUid().equalsIgnoreCase(this.a.getUid())) {
            return;
        }
        this.b.zzg();
    }

    @Override // defpackage.vai
    public final void zza(Status status) {
        if (status.getStatusCode() == 17011 || status.getStatusCode() == 17021 || status.getStatusCode() == 17005) {
            this.b.signOut();
        }
    }
}
