package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: loaded from: classes5.dex */
public class fs6 implements lff {
    public final TaskCompletionSource<String> a;

    public fs6(TaskCompletionSource<String> taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // defpackage.lff
    public boolean onException(Exception exc) {
        return false;
    }

    @Override // defpackage.lff
    public boolean onStateReached(j9c j9cVar) {
        if (!j9cVar.isUnregistered() && !j9cVar.isRegistered() && !j9cVar.isErrored()) {
            return false;
        }
        this.a.trySetResult(j9cVar.getFirebaseInstallationId());
        return true;
    }
}
