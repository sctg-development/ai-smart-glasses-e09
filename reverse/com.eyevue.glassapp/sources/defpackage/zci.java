package defpackage;

import android.util.Base64;
import android.util.Log;
import com.google.android.gms.internal.p002firebaseauthapi.zzahr;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.play.core.integrity.IntegrityManager;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import com.google.android.play.core.integrity.IntegrityTokenResponse;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class zci implements Continuation<zzahr, Task<IntegrityTokenResponse>> {
    public final /* synthetic */ String a;
    public final /* synthetic */ IntegrityManager b;
    public final /* synthetic */ gbi c;

    public zci(gbi gbiVar, String str, IntegrityManager integrityManager) {
        this.a = str;
        this.b = integrityManager;
        Objects.requireNonNull(gbiVar);
        this.c = gbiVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    @l1b
    public final /* synthetic */ Task<IntegrityTokenResponse> then(Task<zzahr> task) throws Exception {
        if (task.isSuccessful()) {
            this.c.a = task.getResult().zza();
            return this.b.requestIntegrityToken(IntegrityTokenRequest.builder().setCloudProjectNumber(Long.parseLong(task.getResult().zza())).setNonce(new String(Base64.encode(MessageDigest.getInstance("SHA-256").digest(this.a.getBytes("UTF-8")), 11))).build());
        }
        Log.e(gbi.b, "Problem retrieving Play Integrity producer project:  " + task.getException().getMessage());
        return Tasks.forException(task.getException());
    }
}
