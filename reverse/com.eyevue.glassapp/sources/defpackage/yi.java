package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.a;
import com.google.firebase.firestore.b;
import com.google.firebase.firestore.n;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class yi {

    @kya
    public final n a;

    @kya
    public final List<a> b;

    public yi(@kya n nVar, @kya List<a> list) {
        this.a = nVar;
        this.b = list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$get$0(sp5 sp5Var) {
        return sp5Var.runAggregateQuery(this.a.a, this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$get$1(TaskCompletionSource taskCompletionSource, Task task) throws Exception {
        if (task.isSuccessful()) {
            taskCompletionSource.setResult(new b(this, (Map) task.getResult()));
            return null;
        }
        taskCompletionSource.setException(task.getException());
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yi)) {
            return false;
        }
        yi yiVar = (yi) obj;
        return this.a.equals(yiVar.a) && this.b.equals(yiVar.b);
    }

    @kya
    public Task<b> get(@kya zi ziVar) {
        dqc.checkNotNull(ziVar, "AggregateSource must not be null");
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((Task) this.a.b.o(new fn6() { // from class: wi
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return this.a.lambda$get$0((sp5) obj);
            }
        })).continueWith(q05.c, new Continuation() { // from class: xi
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$get$1(taskCompletionSource, task);
            }
        });
        return taskCompletionSource.getTask();
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public List<a> getAggregateFields() {
        return this.b;
    }

    @kya
    public n getQuery() {
        return this.a;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
