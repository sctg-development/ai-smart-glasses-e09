package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
public class ir6 implements lff {
    public final j9h a;
    public final TaskCompletionSource<rs7> b;

    public ir6(j9h j9hVar, TaskCompletionSource<rs7> taskCompletionSource) {
        this.a = j9hVar;
        this.b = taskCompletionSource;
    }

    @Override // defpackage.lff
    public boolean onException(Exception exc) {
        this.b.trySetException(exc);
        return true;
    }

    @Override // defpackage.lff
    public boolean onStateReached(j9c j9cVar) {
        if (!j9cVar.isRegistered() || this.a.isAuthTokenExpired(j9cVar)) {
            return false;
        }
        this.b.setResult(rs7.builder().setToken(j9cVar.getAuthToken()).setTokenExpirationTimestamp(j9cVar.getExpiresInSecs()).setTokenCreationTimestamp(j9cVar.getTokenCreationEpochInSecs()).build());
        return true;
    }
}
