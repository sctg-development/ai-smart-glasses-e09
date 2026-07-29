package defpackage;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class mmg {
    public static final Executor g = createDefaultExecutor();
    public final ph3 a;
    public boolean d;
    public f e;
    public final HashMap<fb4, v7f> b = new HashMap<>();
    public final ArrayList<wqa> c = new ArrayList<>();
    public Set<fb4> f = new HashSet();

    public mmg(ph3 ph3Var) {
        this.a = ph3Var;
    }

    private static Executor createDefaultExecutor() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 1, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    private void ensureCommitNotCalled() {
        n80.hardAssert(!this.d, "A transaction object cannot be used after its update callback has been invoked.", new Object[0]);
    }

    public static Executor getDefaultExecutor() {
        return g;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Task lambda$commit$1(Task task) throws Exception {
        return task.isSuccessful() ? Tasks.forResult(null) : Tasks.forException(task.getException());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$lookup$0(Task task) throws Exception {
        if (task.isSuccessful()) {
            Iterator it = ((List) task.getResult()).iterator();
            while (it.hasNext()) {
                recordVersion((doa) it.next());
            }
        }
        return task;
    }

    private tpc precondition(fb4 fb4Var) {
        v7f v7fVar = this.b.get(fb4Var);
        if (this.f.contains(fb4Var) || v7fVar == null) {
            return tpc.c;
        }
        return v7fVar.equals(v7f.b) ? tpc.exists(false) : tpc.updateTime(v7fVar);
    }

    private tpc preconditionForUpdate(fb4 fb4Var) throws f {
        v7f v7fVar = this.b.get(fb4Var);
        if (this.f.contains(fb4Var) || v7fVar == null) {
            return tpc.exists(true);
        }
        if (v7fVar.equals(v7f.b)) {
            throw new f("Can't update a document that doesn't exist.", f.a.INVALID_ARGUMENT);
        }
        return tpc.updateTime(v7fVar);
    }

    private void recordVersion(doa doaVar) throws f {
        v7f version;
        if (doaVar.isFoundDocument()) {
            version = doaVar.getVersion();
        } else {
            if (!doaVar.isNoDocument()) {
                throw n80.fail("Unexpected document type in transaction: " + doaVar, new Object[0]);
            }
            version = v7f.b;
        }
        if (!this.b.containsKey(doaVar.getKey())) {
            this.b.put(doaVar.getKey(), version);
        } else if (!this.b.get(doaVar.getKey()).equals(doaVar.getVersion())) {
            throw new f("Document version changed between two reads.", f.a.ABORTED);
        }
    }

    private void write(List<wqa> list) {
        ensureCommitNotCalled();
        this.c.addAll(list);
    }

    public Task<Void> commit() {
        ensureCommitNotCalled();
        f fVar = this.e;
        if (fVar != null) {
            return Tasks.forException(fVar);
        }
        HashSet<fb4> hashSet = new HashSet(this.b.keySet());
        Iterator<wqa> it = this.c.iterator();
        while (it.hasNext()) {
            hashSet.remove(it.next().getKey());
        }
        for (fb4 fb4Var : hashSet) {
            this.c.add(new wch(fb4Var, precondition(fb4Var)));
        }
        this.d = true;
        return this.a.commit(this.c).continueWithTask(q05.c, new Continuation() { // from class: lmg
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return mmg.lambda$commit$1(task);
            }
        });
    }

    public void delete(fb4 fb4Var) {
        write(Collections.singletonList(new dy3(fb4Var, precondition(fb4Var))));
        this.f.add(fb4Var);
    }

    public Task<List<doa>> lookup(List<fb4> list) {
        ensureCommitNotCalled();
        return this.c.size() != 0 ? Tasks.forException(new f("Firestore transactions require all reads to be executed before all writes.", f.a.INVALID_ARGUMENT)) : this.a.lookup(list).continueWithTask(q05.c, new Continuation() { // from class: jmg
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.a.lambda$lookup$0(task);
            }
        });
    }

    public void set(fb4 fb4Var, e7h.d dVar) {
        write(Collections.singletonList(dVar.toMutation(fb4Var, precondition(fb4Var))));
        this.f.add(fb4Var);
    }

    public void update(fb4 fb4Var, e7h.e eVar) {
        try {
            write(Collections.singletonList(eVar.toMutation(fb4Var, preconditionForUpdate(fb4Var))));
        } catch (f e) {
            this.e = e;
        }
        this.f.add(fb4Var);
    }
}
