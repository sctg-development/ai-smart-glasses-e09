package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: loaded from: classes5.dex */
public final class nl5 extends n83<String> {
    public static final String e = "FirebaseAppCheckTokenProvider";

    @k07("this")
    @l1b
    public rx8<String> a;

    @k07("this")
    @l1b
    public nz7 b;

    @k07("this")
    public boolean c;
    public final t10 d = new t10() { // from class: kl5
        @Override // defpackage.t10
        public final void onAppCheckTokenChanged(u10 u10Var) {
            this.a.lambda$new$0(u10Var);
        }
    };

    @nrf({"ProviderAssignment"})
    public nl5(aw3<nz7> aw3Var) {
        aw3Var.whenAvailable(new aw3.a() { // from class: ll5
            @Override // aw3.a
            public final void handle(zzc zzcVar) {
                this.a.lambda$new$1(zzcVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$getToken$2(Task task) throws Exception {
        return task.isSuccessful() ? Tasks.forResult(((u10) task.getResult()).getToken()) : Tasks.forException(task.getException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(zzc zzcVar) {
        synchronized (this) {
            try {
                nz7 nz7Var = (nz7) zzcVar.get();
                this.b = nz7Var;
                if (nz7Var != null) {
                    nz7Var.addAppCheckTokenListener(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onTokenChanged, reason: merged with bridge method [inline-methods] */
    public synchronized void lambda$new$0(@kya u10 u10Var) {
        try {
            if (u10Var.getError() != null) {
                x59.warn(e, "Error getting App Check token; using placeholder token instead. Error: " + u10Var.getError(), new Object[0]);
            }
            rx8<String> rx8Var = this.a;
            if (rx8Var != null) {
                rx8Var.onValue(u10Var.getToken());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.n83
    public synchronized Task<String> getToken() {
        nz7 nz7Var = this.b;
        if (nz7Var == null) {
            return Tasks.forException(new gl5("AppCheck is not available"));
        }
        Task<u10> token = nz7Var.getToken(this.c);
        this.c = false;
        return token.continueWithTask(q05.c, new Continuation() { // from class: ml5
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return nl5.lambda$getToken$2(task);
            }
        });
    }

    @Override // defpackage.n83
    public synchronized void invalidateToken() {
        this.c = true;
    }

    @Override // defpackage.n83
    public synchronized void removeChangeListener() {
        this.a = null;
        nz7 nz7Var = this.b;
        if (nz7Var != null) {
            nz7Var.removeAppCheckTokenListener(this.d);
        }
    }

    @Override // defpackage.n83
    public synchronized void setChangeListener(@kya rx8<String> rx8Var) {
        this.a = rx8Var;
    }
}
