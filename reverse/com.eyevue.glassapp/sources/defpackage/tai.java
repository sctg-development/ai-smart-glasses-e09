package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class tai implements Runnable {
    public final String a;
    public final /* synthetic */ nai b;

    public tai(nai naiVar, String str) {
        Objects.requireNonNull(naiVar);
        this.b = naiVar;
        this.a = Preconditions.checkNotEmpty(str);
    }

    @Override // java.lang.Runnable
    public final void run() {
        FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(jl5.getInstance(this.a));
        if (firebaseAuth.getCurrentUser() != null) {
            Task<xs6> accessToken = firebaseAuth.getAccessToken(true);
            nai.h.v("Token refreshing started", new Object[0]);
            accessToken.addOnFailureListener(new rai(this));
        }
    }
}
