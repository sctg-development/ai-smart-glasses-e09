package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes5.dex */
public final class tl5 extends n83<c7h> {
    public static final String f = "FirebaseAuthCredentialsProvider";
    public final ne7 a = new ne7() { // from class: ql5
        @Override // defpackage.ne7
        public final void onIdTokenChanged(gz7 gz7Var) {
            this.a.lambda$new$0(gz7Var);
        }
    };

    @k07("this")
    @l1b
    public hx7 b;

    @k07("this")
    @l1b
    public rx8<c7h> c;

    @k07("this")
    public int d;

    @k07("this")
    public boolean e;

    @nrf({"ProviderAssignment"})
    public tl5(aw3<hx7> aw3Var) {
        aw3Var.whenAvailable(new aw3.a() { // from class: rl5
            @Override // aw3.a
            public final void handle(zzc zzcVar) {
                this.a.lambda$new$1(zzcVar);
            }
        });
    }

    private synchronized c7h getUser() {
        String uid;
        try {
            hx7 hx7Var = this.b;
            uid = hx7Var == null ? null : hx7Var.getUid();
        } catch (Throwable th) {
            throw th;
        }
        return uid != null ? new c7h(uid) : c7h.b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$getToken$2(int i, Task task) throws Exception {
        synchronized (this) {
            try {
                if (i != this.d) {
                    x59.debug(f, "getToken aborted due to token change", new Object[0]);
                    return getToken();
                }
                if (task.isSuccessful()) {
                    return Tasks.forResult(((xs6) task.getResult()).getToken());
                }
                return Tasks.forException(task.getException());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(gz7 gz7Var) {
        onIdTokenChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(zzc zzcVar) {
        synchronized (this) {
            this.b = (hx7) zzcVar.get();
            onIdTokenChanged();
            this.b.addIdTokenListener(this.a);
        }
    }

    private synchronized void onIdTokenChanged() {
        this.d++;
        rx8<c7h> rx8Var = this.c;
        if (rx8Var != null) {
            rx8Var.onValue(getUser());
        }
    }

    @Override // defpackage.n83
    public synchronized Task<String> getToken() {
        hx7 hx7Var = this.b;
        if (hx7Var == null) {
            return Tasks.forException(new gl5("auth is not available"));
        }
        Task<xs6> accessToken = hx7Var.getAccessToken(this.e);
        this.e = false;
        final int i = this.d;
        return accessToken.continueWithTask(q05.c, new Continuation() { // from class: sl5
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$getToken$2(i, task);
            }
        });
    }

    @Override // defpackage.n83
    public synchronized void invalidateToken() {
        this.e = true;
    }

    @Override // defpackage.n83
    public synchronized void removeChangeListener() {
        this.c = null;
        hx7 hx7Var = this.b;
        if (hx7Var != null) {
            hx7Var.removeIdTokenListener(this.a);
        }
    }

    @Override // defpackage.n83
    public synchronized void setChangeListener(@kya rx8<c7h> rx8Var) {
        this.c = rx8Var;
        rx8Var.onValue(getUser());
    }
}
