package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final class no5 extends zl1 {
    public static final String c = "FirestoreCallCredentials";
    public static final bda.i<String> d;
    public static final bda.i<String> e;
    public final n83<c7h> a;
    public final n83<String> b;

    static {
        bda.e<String> eVar = bda.f;
        d = bda.i.of(mb7.n, eVar);
        e = bda.i.of("x-firebase-appcheck", eVar);
    }

    public no5(n83<c7h> n83Var, n83<String> n83Var2) {
        this.a = n83Var;
        this.b = n83Var2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$applyRequestMetadata$0(Task task, zl1.a aVar, Task task2, Task task3) {
        bda bdaVar = new bda();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            x59.debug(c, "Successfully fetched auth token.", new Object[0]);
            if (str != null) {
                bdaVar.put(d, "Bearer " + str);
            }
        } else {
            Exception exception = task.getException();
            if (exception instanceof gl5) {
                x59.debug(c, "Firebase Auth API not available, not using authentication.", new Object[0]);
            } else {
                if (!(exception instanceof xn5)) {
                    x59.warn(c, "Failed to get auth token: %s.", exception);
                    aVar.fail(fhf.m.withCause(exception));
                    return;
                }
                x59.debug(c, "No user signed in, not using authentication.", new Object[0]);
            }
        }
        if (task2.isSuccessful()) {
            String str2 = (String) task2.getResult();
            if (str2 != null && !str2.isEmpty()) {
                x59.debug(c, "Successfully fetched AppCheck token.", new Object[0]);
                bdaVar.put(e, str2);
            }
        } else {
            Exception exception2 = task2.getException();
            if (!(exception2 instanceof gl5)) {
                x59.warn(c, "Failed to get AppCheck token: %s.", exception2);
                aVar.fail(fhf.m.withCause(exception2));
                return;
            }
            x59.debug(c, "Firebase AppCheck API not available.", new Object[0]);
        }
        aVar.apply(bdaVar);
    }

    @Override // defpackage.zl1
    public void applyRequestMetadata(zl1.b bVar, Executor executor, final zl1.a aVar) {
        final Task<String> token = this.a.getToken();
        final Task<String> token2 = this.b.getToken();
        Tasks.whenAll((Task<?>[]) new Task[]{token, token2}).addOnCompleteListener(q05.c, new OnCompleteListener() { // from class: mo5
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                no5.lambda$applyRequestMetadata$0(token, aVar, token2, task);
            }
        });
    }

    @Override // defpackage.zl1
    public void thisUsesUnstableApi() {
    }
}
