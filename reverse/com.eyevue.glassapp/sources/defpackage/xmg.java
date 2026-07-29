package defpackage;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.f;

/* JADX INFO: loaded from: classes5.dex */
public class xmg<TResult> {
    public ba0 a;
    public ugd b;
    public fn6<mmg, Task<TResult>> c;
    public int d;
    public b75 e;
    public TaskCompletionSource<TResult> f = new TaskCompletionSource<>();

    public xmg(ba0 ba0Var, ugd ugdVar, rmg rmgVar, fn6<mmg, Task<TResult>> fn6Var) {
        this.a = ba0Var;
        this.b = ugdVar;
        this.c = fn6Var;
        this.d = rmgVar.getMaxAttempts();
        this.e = new b75(ba0Var, ba0.d.RETRY_TRANSACTION);
    }

    private void handleTransactionError(Task task) {
        if (this.d <= 0 || !isRetryableTransactionError(task.getException())) {
            this.f.setException(task.getException());
        } else {
            runWithBackoff();
        }
    }

    private static boolean isRetryableTransactionError(Exception exc) {
        if (!(exc instanceof f)) {
            return false;
        }
        f fVar = (f) exc;
        f.a code = fVar.getCode();
        return code == f.a.ABORTED || code == f.a.ALREADY_EXISTS || code == f.a.FAILED_PRECONDITION || !ph3.isPermanentError(fVar.getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runWithBackoff$0(Task task, Task task2) {
        if (task2.isSuccessful()) {
            this.f.setResult((TResult) task.getResult());
        } else {
            handleTransactionError(task2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runWithBackoff$1(mmg mmgVar, final Task task) {
        if (task.isSuccessful()) {
            mmgVar.commit().addOnCompleteListener(this.a.getExecutor(), new OnCompleteListener() { // from class: umg
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task2) {
                    this.a.lambda$runWithBackoff$0(task, task2);
                }
            });
        } else {
            handleTransactionError(task);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runWithBackoff$2() {
        final mmg mmgVarCreateTransaction = this.b.createTransaction();
        this.c.apply(mmgVarCreateTransaction).addOnCompleteListener(this.a.getExecutor(), new OnCompleteListener() { // from class: vmg
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.lambda$runWithBackoff$1(mmgVarCreateTransaction, task);
            }
        });
    }

    private void runWithBackoff() {
        this.d--;
        this.e.backoffAndRun(new Runnable() { // from class: wmg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$runWithBackoff$2();
            }
        });
    }

    public Task<TResult> run() {
        runWithBackoff();
        return this.f.getTask();
    }
}
